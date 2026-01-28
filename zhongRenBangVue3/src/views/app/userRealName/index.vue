<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="用户表id" prop="userTbId">
				<el-input v-model="queryParams.userTbId" placeholder="请输入用户表id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="真实姓名" prop="realName">
				<el-input v-model="queryParams.realName" placeholder="请输入真实姓名" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="身份证" prop="idCard">
				<el-input v-model="queryParams.idCard" placeholder="请输入身份证" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="手机号" prop="phone">
				<el-input v-model="queryParams.phone" placeholder="请输入手机号" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="QQ" prop="qq">
				<el-input v-model="queryParams.qq" placeholder="请输入QQ号" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<!-- <el-form-item label="微信号" prop="weChat">
				<el-input v-model="queryParams.weChat" placeholder="请输入微信号" clearable @keyup.enter="handleQuery" />
			</el-form-item> -->
			<el-form-item label="支付宝登录号" prop="alipayLogonId">
				<el-input v-model="queryParams.alipayLogonId" placeholder="请输入支付宝登录号" clearable
					@keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="支付宝姓名" prop="alipayName">
				<el-input v-model="queryParams.alipayName" placeholder="请输入支付宝姓名" clearable
					@keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in reviewStatusMes.list" :key="dict.value" :label="dict.label"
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
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['app:userRealName:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:userRealName:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:userRealName:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:userRealName:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userRealNameList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="用户表id" align="center" prop="userTbId" />
			<el-table-column label="真实姓名" align="center" prop="realName" />
			<el-table-column label="身份证" align="center" prop="idCard" />
			<el-table-column label="手机号" align="center" prop="phone" />
			<el-table-column label="QQ" align="center" prop="qq" />
			<!-- <el-table-column label="微信号" align="center" prop="weChat" /> -->
			<el-table-column label="支付宝登录号" align="center" prop="alipayLogonId" />
			<el-table-column label="支付宝姓名" align="center" prop="alipayName" />
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					{{reviewStatusMes.map[scope.row.status]}}
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button v-if="scope.row.status==0" link type="warning" icon="Edit"
						@click="handleUpdate(scope.row)" v-hasPermi="['app:userRealName:edit']">审核</el-button>
					<el-button v-else link type="primary" icon="Search" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:userRealName:edit']">查看</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:userRealName:remove']">删除</el-button>
					<!-- <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:userRealName:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:userRealName:remove']">删除</el-button> -->
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改用户实名对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userRealNameRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="用户表id" prop="userTbId">
					<el-input v-model="form.userTbId" placeholder="请输入用户表id" disabled />
				</el-form-item>
				<el-form-item label="真实姓名" prop="realName">
					<el-input v-model="form.realName" placeholder="请输入真实姓名" disabled />
				</el-form-item>
				<el-form-item label="身份证" prop="idCard">
					<el-input v-model="form.idCard" placeholder="请输入身份证" disabled />
				</el-form-item>
				<el-form-item label="手机号" prop="phone">
					<el-input v-model="form.phone" placeholder="请输入手机号" disabled />
				</el-form-item>
				<el-form-item label="QQ" prop="qq">
					<el-input v-model="form.qq" placeholder="请输入QQ号" disabled />
				</el-form-item>
				<!-- <el-form-item label="微信号" prop="weChat">
					<el-input v-model="form.weChat" placeholder="请输入微信号" disabled />
				</el-form-item> -->
				<el-form-item label="支付宝登录号" prop="alipayLogonId">
					<el-input v-model="form.alipayLogonId" placeholder="请输入支付宝登录号" disabled />
				</el-form-item>
				<el-form-item label="支付宝姓名" prop="alipayName">
					<el-input v-model="form.alipayName" placeholder="请输入支付宝姓名" disabled />
				</el-form-item>
				<el-form-item label="状态" prop="status" v-if="!reviewStatus">
					<el-radio-group v-model="form.status">
						<el-radio v-for="dict in reviewStatusMes.list" :key="dict.value"
							:label="dict.value">{{dict.label}}</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="驳回理由" prop="type">
					<el-input v-model="form.reasonForRejection" autosize type="textarea" placeholder="请输入驳回理由" clearable
						:disabled="!reviewStatus" maxlength="500" />
				</el-form-item>
			</el-form>
			<template #footer>
				<div class="dialog-footer">
					<template v-if="reviewStatus">
						<el-button type="primary" @click="toReviewPass">通 过</el-button>
						<el-button type="danger" @click="toReviewReject">驳 回</el-button>
					</template>
					<el-button v-else type="primary" @click="submitForm">确 定</el-button>
					<el-button @click="cancel">关 闭</el-button>
				</div>
			</template>
		</el-dialog>
	</div>
</template>

<script setup name="UserRealName">
	import {
		listUserRealName,
		getUserRealName,
		delUserRealName,
		addUserRealName,
		updateUserRealName,
		reviewPass,
		reviewReject
	} from "@/api/app/userRealName";
	import {
		getUserBalanceLogStatusMes
	} from "@/api/app/userBalanceLog";
	import {
		onMounted
	} from "vue";
	import {
		isNull
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const userRealNameList = ref([]);
	const open = ref(false);
	const loading = ref(true);
	const showSearch = ref(true);
	const ids = ref([]);
	const single = ref(true);
	const multiple = ref(true);
	const total = ref(0);
	const title = ref("");
	const reviewStatus = ref(false)

	const data = reactive({
		form: {},
		queryParams: {
			pageNum: 1,
			pageSize: 10,
			userTbId: null,
			realName: null,
			idCard: null,
			phone: null,
			qq: null,
			weChat: null,
			alipayLogonId: null,
			alipayName: null,
			status: null,
		},
		rules: {
			userTbId: [{
				required: true,
				message: "用户表id不能为空",
				trigger: "blur"
			}],
			realName: [{
				required: true,
				message: "真实姓名不能为空",
				trigger: "blur"
			}],
			idCard: [{
				required: true,
				message: "身份证不能为空",
				trigger: "blur"
			}],
			status: [{
				required: true,
				message: "状态不能为空",
				trigger: "change"
			}],
		}
	});

	// 审核状态
	const reviewStatusMes = ref({
		list: [],
		map: {}
	})

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	onMounted(async () => {
		let res1 = await getUserBalanceLogStatusMes()
		reviewStatusMes.value = res1.data
		getList();
	})

	/** 查询用户实名列表 */
	function getList() {
		loading.value = true;
		listUserRealName(queryParams.value).then(response => {
			userRealNameList.value = response.rows;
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
			userTbId: null,
			realName: null,
			idCard: null,
			phone: null,
			3: null,
			weChat: null,
			alipayLogonId: null,
			alipayName: null,
			status: null,
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null,
			reasonForRejection: null
		};
		proxy.resetForm("userRealNameRef");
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
		title.value = "添加用户实名";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reviewStatus.value = row.status == '0'
		reset();
		const _id = row.id || ids.value
		getUserRealName(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改用户实名";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["userRealNameRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateUserRealName(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addUserRealName(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除用户实名编号为"' + _ids + '"的数据项？').then(function() {
			return delUserRealName(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/userRealName/export', {
			...queryParams.value
		}, `userRealName_${new Date().getTime()}.xlsx`)
	}

	/** 审核通过 */
	function toReviewPass() {
		proxy.$modal.confirm('是否通过该申请？').then(function() {
			reviewPass({
				id: form.value.id,
			}).then(response => {
				proxy.$modal.msgSuccess("操作成功");
				open.value = false;
				getList();
			});
		}).catch(() => {});
	}

	/** 审核驳回 */
	function toReviewReject() {
		proxy.$modal.confirm('是否驳回该申请？').then(function() {
			if (isNull(form.value.reasonForRejection)) {
				proxy.$modal.msgError("驳回理由不能为空");
				return
			}
			reviewReject({
				id: form.value.id,
				reasonForRejection: form.value.reasonForRejection
			}).then(response => {
				proxy.$modal.msgSuccess("操作成功");
				open.value = false;
				getList();
			});
		}).catch(() => {});
	}
</script>