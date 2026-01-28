<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="appId" prop="appId">
				<el-input v-model="queryParams.appId" placeholder="请输入appId" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="支付宝用户id" prop="userId">
				<el-input v-model="queryParams.userId" placeholder="请输入支付宝用户id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="openid" prop="openid">
				<el-input v-model="queryParams.openid" placeholder="请输入openid" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<!-- <el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in app_open_close" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item> -->
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<el-button icon="Refresh" @click="resetQuery">重置</el-button>
			</el-form-item>
		</el-form>

		<el-row :gutter="10" class="mb8">
			<el-col :span="1.5">
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['app:userBlacklist:add']">新增</el-button>
			</el-col>
			<!-- <el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:userBlacklist:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:userBlacklist:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:userBlacklist:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userBlacklistList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="支付宝用户id" align="center" prop="userId" />
			<el-table-column label="appId" align="center" prop="appId" />
			<el-table-column label="openid" align="center" prop="openid" />
			<!-- <el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<dict-tag :options="app_open_close" :value="scope.row.status" />
				</template>
			</el-table-column> -->
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<!-- <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:userBlacklist:edit']">修改</el-button> -->
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:userBlacklist:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改用户黑名单对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userBlacklistRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="用户类型" prop="type">
					<el-radio-group v-model="form.type">
						<el-radio value="2">userId</el-radio>
						<el-radio value="1">openId</el-radio>
					</el-radio-group>
				</el-form-item>
				<template v-if="form.type=='2'">
					<el-form-item label="支付宝用户id" prop="userId">
						<el-input v-model="form.userId" placeholder="请输入支付宝用户id" />
					</el-form-item>
				</template>
				<template v-if="form.type=='1'">
					<el-form-item label="appId" prop="appId">
						<el-input v-model="form.appId" placeholder="请输入appId" />
					</el-form-item>
					<el-form-item label="openid" prop="openid">
						<el-input v-model="form.openid" placeholder="请输入openid" />
					</el-form-item>
				</template>
				<!-- <el-form-item label="状态" prop="status">
					<el-radio-group v-model="form.status">
						<el-radio v-for="dict in app_open_close" :key="dict.value"
							:label="dict.value">{{dict.label}}</el-radio>
					</el-radio-group>
				</el-form-item> -->
			</el-form>
			<template #footer>
				<div class="dialog-footer">
					<el-button type="primary" @click="submitForm">确 定</el-button>
					<el-button @click="cancel">取 消</el-button>
				</div>
			</template>
		</el-dialog>
	</div>
</template>

<script setup name="UserBlacklist">
	import {
		listUserBlacklist,
		getUserBlacklist,
		delUserBlacklist,
		addUserBlacklist,
		updateUserBlacklist
	} from "@/api/app/userBlacklist";

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const userBlacklistList = ref([]);
	const open = ref(false);
	const loading = ref(true);
	const showSearch = ref(true);
	const ids = ref([]);
	const single = ref(true);
	const multiple = ref(true);
	const total = ref(0);
	const title = ref("");

	const data = reactive({
		form: {},
		queryParams: {
			pageNum: 1,
			pageSize: 10,
			appId: null,
			userId: null,
			openid: null,
			status: null,
		},
		rules: {
			appId: [{
				required: true,
				message: "appId不能为空",
				trigger: "blur"
			}],
			openid: [{
				required: true,
				message: "openid不能为空",
				trigger: "blur"
			}],
			userId: [{
				required: true,
				message: "userId不能为空",
				trigger: "blur"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	/** 查询用户黑名单列表 */
	function getList() {
		loading.value = true;
		listUserBlacklist(queryParams.value).then(response => {
			userBlacklistList.value = response.rows;
			total.value = response.total;
			loading.value = false;
		});
	}

	// 取消按钮
	function cancel() {
		open.value = false;
		reset();
	}

	// 表单重置
	function reset() {
		form.value = {
			type: "2",
			id: null,
			appId: null,
			userId: null,
			openid: null,
			status: "1",
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("userBlacklistRef");
	}

	/** 搜索按钮操作 */
	function handleQuery() {
		queryParams.value.pageNum = 1;
		getList();
	}

	/** 重置按钮操作 */
	function resetQuery() {
		proxy.resetForm("queryRef");
		handleQuery();
	}

	// 多选框选中数据
	function handleSelectionChange(selection) {
		ids.value = selection.map(item => item.id);
		single.value = selection.length != 1;
		multiple.value = !selection.length;
	}

	/** 新增按钮操作 */
	function handleAdd() {
		reset();
		open.value = true;
		title.value = "添加用户黑名单";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getUserBlacklist(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改用户黑名单";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["userBlacklistRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateUserBlacklist(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addUserBlacklist(form.value).then(response => {
						proxy.$modal.msgSuccess("新增成功");
						open.value = false;
						getList();
					});
				}
			}
		});
	}

	/** 删除按钮操作 */
	function handleDelete(row) {
		const _ids = row.id || ids.value;
		proxy.$modal.confirm('是否确认删除用户黑名单编号为"' + _ids + '"的数据项？').then(function() {
			return delUserBlacklist(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/userBlacklist/export', {
			...queryParams.value
		}, `userBlacklist_${new Date().getTime()}.xlsx`)
	}

	getList();
</script>