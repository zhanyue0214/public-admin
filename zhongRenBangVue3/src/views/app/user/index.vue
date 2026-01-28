<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="appId" prop="appId">
				<el-input v-model="queryParams.appId" placeholder="请输入appId" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="userId" prop="userId">
				<el-input v-model="queryParams.userId" placeholder="请输入userId" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="openid" prop="openid">
				<el-input v-model="queryParams.openid" placeholder="请输入openid" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="手机号" prop="phone">
				<el-input v-model="queryParams.phone" placeholder="请输入手机号" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="昵称" prop="userName">
				<el-input v-model="queryParams.userName" placeholder="请输入昵称" clearable @keyup.enter="handleQuery" />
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
			<!-- <el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:user:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:user:remove']">删除</el-button>
			</el-col>
			<!-- <el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:user:export']">导出</el-button>
			</el-col> -->
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" prop="id" width="180" />
			<el-table-column label="appId" align="center" prop="appId" width="180" />
			<el-table-column label="openid" align="center" prop="openid" width="250" />
			<el-table-column label="手机号" align="center" prop="phone" width="180"  />
			<el-table-column label="用户id" align="center" prop="userId" width="180"  />
			<el-table-column label="昵称" align="center" prop="userName" width="250"  />
			<el-table-column label="头像" align="center" prop="img" width="100">
				<template #default="scope">
					<image-preview :src="scope.row.img" :width="50" :height="50" />
				</template>
			</el-table-column>
			<el-table-column label="余额" align="center" prop="balance" />
			<el-table-column label="累计提现" align="center" prop="accumulatedWithdrawal" />
			<el-table-column label="高佣任务完成数" align="center" prop="highCommissionTask" />
			<el-table-column label="会员状态" align="center" prop="vipStatus">
				<template #default="scope">
					<el-switch v-model="scope.row.vipStatus" active-value="1" inactive-value="0"
						@change="toUpdateStatus(scope.row,2)"></el-switch>
				</template>
			</el-table-column>
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<el-switch v-model="scope.row.status" active-value="1" inactive-value="0"
						@change="toUpdateStatus(scope.row,1)"></el-switch>
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:user:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:user:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改用户对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="appId" prop="appId">
					<el-input v-model="form.appId" placeholder="请输入appId" disabled />
				</el-form-item>
				<el-form-item label="用户id" prop="userId">
					<el-input v-model="form.userId" placeholder="请输入用户id" disabled />
				</el-form-item>
				<el-form-item label="手机号" prop="phone">
					<el-input v-model="form.phone" placeholder="请输入用户手机号" />
				</el-form-item>
				<el-form-item label="昵称" prop="userName">
					<el-input v-model="form.userName" placeholder="请输入昵称" />
				</el-form-item>
				<el-form-item label="会员状态" prop="vipStatus">
					<el-switch v-model="form.vipStatus" active-value="1" inactive-value="0"></el-switch>
				</el-form-item>
				<el-form-item label="状态" prop="status">
					<el-switch v-model="form.status" active-value="1" inactive-value="0"></el-switch>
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
		updateUser,
		updateStatus
	} from "@/api/app/user";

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
			appId: null,
			userId: null,
			openid: null,
			phone: null,
			userName: null,
			status: null,
		},
		rules: {
			userName: [{
				required: true,
				message: "昵称不能为空",
				trigger: "blur"
			}],
			status: [{
				required: true,
				message: "状态不能为空",
				trigger: "change"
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
			appId: null,
			userId: null,
			userName: null,
			vipStatus: null,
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
		proxy.download('app/user/export', {
			...queryParams.value
		}, `user_${new Date().getTime()}.xlsx`)
	}

	function updateImg(e, s) {
		let file = e.file;
		switch (s) {
			case 'img':
				this.$set(this.formFile, 'imgFile', file.raw);
				this.$set(this.form, "img", file.raw);
				break;
		}
	}

	function toUpdateStatus(row, type) {
		loading.value = true;
		let status;
		switch (type) {
			case 1:
				// 状态
				status = row.status
				break;
			case 2:
				// 会员状态
				status = row.vipStatus
				break;
			default:
				proxy.$modal.msgError("类型异常，请刷新后重试");
				return
		}
		try {
			updateStatus({
				id: row.id,
				status: status,
				type: type
			}).then(response => {
				proxy.$modal.msgSuccess("操作成功");
			});
		} catch {
			if (status == "1") {
				status = "0"
			} else {
				status = "1"
			}
			switch (type) {
				case 1:
					// 状态
					row.status = status
					break;
				case 2:
					// 会员状态
					row.vipStatus = status
					break;
				default:
					proxy.$modal.msgError("类型异常，请刷新后重试");
					return
			}
		} finally {
			loading.value = false;
		}

	}

	getList();
</script>