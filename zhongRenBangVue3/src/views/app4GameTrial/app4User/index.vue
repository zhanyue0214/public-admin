<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="手机号" prop="phone">
				<el-input v-model="queryParams.phone" placeholder="请输入手机号" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="昵称" prop="userName">
				<el-input v-model="queryParams.userName" placeholder="请输入昵称" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="真实姓名" prop="realName">
				<el-input v-model="queryParams.realName" placeholder="请输入真实姓名" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in app_open_close" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<el-button icon="Refresh" @click="resetQuery">重置</el-button>
			</el-form-item>
		</el-form>

		<el-row :gutter="10" class="mb8">
			<el-col :span="1.5">
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['app4GameTrial:app4User:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app4GameTrial:app4User:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app4GameTrial:app4User:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app4GameTrial:app4User:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="手机号" align="center" prop="phone" />
			<el-table-column label="密码" align="center" prop="pwd" />
			<el-table-column label="头像" align="center" prop="img" width="100">
				<template #default="scope">
					<image-preview :src="scope.row.img" :width="50" :height="50" />
				</template>
			</el-table-column>
			<el-table-column label="昵称" align="center" prop="userName" />
			<el-table-column label="余额" align="center" prop="balance" />
			<el-table-column label="真实姓名" align="center" prop="realName" />
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<dict-tag :options="app_open_close" :value="scope.row.status" />
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app4GameTrial:app4User:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app4GameTrial:app4User:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改用户对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="手机号" prop="phone">
					<el-input v-model="form.phone" placeholder="请输入手机号" />
				</el-form-item>
				<el-form-item label="密码" prop="pwd">
					<el-input v-model="form.pwd" placeholder="请输入密码" />
				</el-form-item>
				<el-form-item label="头像" prop="img">
					<image-upload v-model="form.img" />
				</el-form-item>
				<el-form-item label="昵称" prop="userName">
					<el-input v-model="form.userName" placeholder="请输入昵称" />
				</el-form-item>
				<el-form-item label="余额" prop="balance">
					<el-input v-model="form.balance" placeholder="请输入余额" />
				</el-form-item>
				<el-form-item label="真实姓名" prop="realName">
					<el-input v-model="form.realName" placeholder="请输入真实姓名" />
				</el-form-item>
				<el-form-item label="状态" prop="status">
					<el-radio-group v-model="form.status">
						<el-radio v-for="dict in app_open_close" :key="dict.value"
							:label="dict.value">{{dict.label}}</el-radio>
					</el-radio-group>
				</el-form-item>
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

<script setup name="User">
	import {
		listUser,
		getUser,
		delUser,
		addUser,
		updateUser
	} from "@/api/app4GameTrial/app4User";

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const userList = ref([]);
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
			phone: null,
			pwd: null,
			userName: null,
			balance: null,
			realName: null,
			status: null,
		},
		rules: {
			phone: [{
				required: true,
				message: "手机号不能为空",
				trigger: "blur"
			}],
			pwd: [{
				required: true,
				message: "密码不能为空",
				trigger: "blur"
			}],
			userName: [{
				required: true,
				message: "昵称不能为空",
				trigger: "blur"
			}],
			balance: [{
				required: true,
				message: "余额不能为空",
				trigger: "blur"
			}],
			status: [{
				required: true,
				message: "状态不能为空",
				trigger: "change"
			}],
			version: [{
				required: true,
				message: "版本号不能为空",
				trigger: "blur"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	/** 查询用户列表 */
	function getList() {
		loading.value = true;
		listUser(queryParams.value).then(response => {
			userList.value = response.rows;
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
			id: null,
			phone: null,
			pwd: null,
			img: null,
			userName: null,
			balance: null,
			realName: null,
			status: null,
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("userRef");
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
		title.value = "添加用户";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getUser(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改用户";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["userRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateUser(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addUser(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除用户编号为"' + _ids + '"的数据项？').then(function() {
			return delUser(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app4GameTrial/user/export', {
			...queryParams.value
		}, `user_${new Date().getTime()}.xlsx`)
	}

	getList();
</script>