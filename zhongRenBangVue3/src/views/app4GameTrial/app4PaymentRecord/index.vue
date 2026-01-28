<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="用户表id" prop="userTbId">
				<el-input v-model="queryParams.userTbId" placeholder="请输入用户表id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<!-- <el-form-item label="关联的变更记录表" prop="relBalanceLog">
				<el-input v-model="queryParams.relBalanceLog" placeholder="请输入关联的变更记录表" clearable
					@keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="打款金额" prop="amount">
				<el-input v-model="queryParams.amount" placeholder="请输入打款金额" clearable @keyup.enter="handleQuery" />
			</el-form-item> -->
			<el-form-item label="参与方的标识 ID" prop="identity">
				<el-input v-model="queryParams.identity" placeholder="请输入参与方的标识 ID" clearable
					@keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="收款真实姓名" prop="realName">
				<el-input v-model="queryParams.realName" placeholder="请输入收款真实姓名" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<!-- <el-form-item label="二次校验" prop="secondaryVerificationLabel">
				<el-input v-model="queryParams.secondaryVerificationLabel" placeholder="请输入二次校验" clearable
					@keyup.enter="handleQuery" />
			</el-form-item> -->
			<!-- <el-form-item label="备注" prop="remarkMes">
				<el-input v-model="queryParams.remarkMes" placeholder="请输入备注" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="网关返回码" prop="responseCode">
				<el-input v-model="queryParams.responseCode" placeholder="请输入网关返回码" clearable
					@keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="业务返回码" prop="responseSubCode">
				<el-input v-model="queryParams.responseSubCode" placeholder="请输入业务返回码" clearable
					@keyup.enter="handleQuery" />
			</el-form-item> -->
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<el-button icon="Refresh" @click="resetQuery">重置</el-button>
			</el-form-item>
		</el-form>

		<el-row :gutter="10" class="mb8">
			<el-col :span="1.5">
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['app4GameTrial:app4PaymentRecord:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app4GameTrial:app4PaymentRecord:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app4GameTrial:app4PaymentRecord:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app4GameTrial:app4PaymentRecord:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="app4PaymentRecordList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="用户表id" align="center" prop="userTbId" />
			<el-table-column label="关联的变更记录表" align="center" prop="relBalanceLog" />
			<el-table-column label="打款金额" align="center" prop="amount" />
			<el-table-column label="标识类型" align="center" prop="identityType" />
			<el-table-column label="参与方的标识 ID" align="center" prop="identity" />
			<el-table-column label="收款真实姓名" align="center" prop="realName" />
			<el-table-column label="状态" align="center" prop="status" />
			<!-- <el-table-column label="二次校验" align="center" prop="secondaryVerificationLabel" /> -->
			<el-table-column label="备注" align="center" prop="remarkMes" />
			<el-table-column label="网关返回码" align="center" prop="responseCode" />
			<el-table-column label="业务返回码" align="center" prop="responseSubCode" />
			<el-table-column label="业务返回码描述" align="center" prop="responseSubMes" />
			<!-- <el-table-column label="业务返回json" align="center" prop="responseJson" /> -->
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<!-- <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app4GameTrial:app4PaymentRecord:edit']">修改</el-button> -->
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app4GameTrial:app4PaymentRecord:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改打款记录对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="app4PaymentRecordRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="用户表id" prop="userTbId">
					<el-input v-model="form.userTbId" placeholder="请输入用户表id" />
				</el-form-item>
				<el-form-item label="关联的变更记录表" prop="relBalanceLog">
					<el-input v-model="form.relBalanceLog" placeholder="请输入关联的变更记录表" />
				</el-form-item>
				<el-form-item label="打款金额" prop="amount">
					<el-input v-model="form.amount" placeholder="请输入打款金额" />
				</el-form-item>
				<el-form-item label="参与方的标识 ID" prop="identity">
					<el-input v-model="form.identity" placeholder="请输入参与方的标识 ID" />
				</el-form-item>
				<el-form-item label="收款真实姓名" prop="realName">
					<el-input v-model="form.realName" placeholder="请输入收款真实姓名" />
				</el-form-item>
				<el-form-item label="二次校验" prop="secondaryVerificationLabel">
					<el-input v-model="form.secondaryVerificationLabel" placeholder="请输入二次校验" />
				</el-form-item>
				<el-form-item label="备注" prop="remarkMes">
					<el-input v-model="form.remarkMes" placeholder="请输入备注" />
				</el-form-item>
				<el-form-item label="网关返回码" prop="responseCode">
					<el-input v-model="form.responseCode" placeholder="请输入网关返回码" />
				</el-form-item>
				<el-form-item label="业务返回码" prop="responseSubCode">
					<el-input v-model="form.responseSubCode" placeholder="请输入业务返回码" />
				</el-form-item>
				<el-form-item label="业务返回码描述" prop="responseSubMes">
					<el-input v-model="form.responseSubMes" type="textarea" placeholder="请输入内容" />
				</el-form-item>
				<el-form-item label="业务返回json" prop="responseJson">
					<el-input v-model="form.responseJson" type="textarea" placeholder="请输入内容" />
				</el-form-item>
				<el-form-item label="删除" prop="delFlag">
					<el-input v-model="form.delFlag" placeholder="请输入删除" />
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

<script setup name="App4PaymentRecord">
	import {
		listApp4PaymentRecord,
		getApp4PaymentRecord,
		delApp4PaymentRecord,
		addApp4PaymentRecord,
		updateApp4PaymentRecord
	} from "@/api/app4GameTrial/app4PaymentRecord";

	const {
		proxy
	} = getCurrentInstance();

	const app4PaymentRecordList = ref([]);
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
			userTbId: null,
			relBalanceLog: null,
			amount: null,
			identityType: null,
			identity: null,
			realName: null,
			status: null,
			secondaryVerificationLabel: null,
			remarkMes: null,
			responseCode: null,
			responseSubCode: null,
			responseSubMes: null,
			responseJson: null,
		},
		rules: {
			userTbId: [{
				required: true,
				message: "用户表id不能为空",
				trigger: "blur"
			}],
			amount: [{
				required: true,
				message: "打款金额不能为空",
				trigger: "blur"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	/** 查询打款记录列表 */
	function getList() {
		loading.value = true;
		listApp4PaymentRecord(queryParams.value).then(response => {
			app4PaymentRecordList.value = response.rows;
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
			relBalanceLog: null,
			amount: null,
			identityType: null,
			identity: null,
			realName: null,
			status: null,
			secondaryVerificationLabel: null,
			remarkMes: null,
			responseCode: null,
			responseSubCode: null,
			responseSubMes: null,
			responseJson: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("app4PaymentRecordRef");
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
		title.value = "添加打款记录";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getApp4PaymentRecord(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改打款记录";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["app4PaymentRecordRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateApp4PaymentRecord(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addApp4PaymentRecord(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除打款记录编号为"' + _ids + '"的数据项？').then(function() {
			return delApp4PaymentRecord(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app4GameTrial/app4PaymentRecord/export', {
			...queryParams.value
		}, `app4PaymentRecord_${new Date().getTime()}.xlsx`)
	}

	getList();
</script>