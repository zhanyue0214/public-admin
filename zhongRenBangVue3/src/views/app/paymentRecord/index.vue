<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="appId" prop="appId">
				<el-select v-model="queryParams.appId" placeholder="请选择关联的小程序" clearable style="width: 190px"
					filterable>
					<el-option v-for="dict in appletMes.list" :key="dict.appId" :label="dict.label"
						:value="dict.appId" />
				</el-select>
			</el-form-item>
			<el-form-item label="用户id" prop="userTbId">
				<el-input v-model="queryParams.userTbId" placeholder="请输入用户id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="关联的变更记录表" prop="relBalanceLog">
				<el-input v-model="queryParams.relBalanceLog" placeholder="请输入关联的变更记录表" clearable
					@keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="打款金额" prop="amount">
				<el-input v-model="queryParams.amount" placeholder="请输入打款金额" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in app_success_error" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="二次效验" prop="secondaryVerificationLabel">
				<el-select v-model="queryParams.secondaryVerificationLabel" style="width: 190px">
					<el-option v-for="item in secondaryVerificationLabelList" :key="item.value" :label="item.label"
						:value="item.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="备注" prop="remarkMes">
				<el-input v-model="queryParams.remarkMes" placeholder="请输入备注" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<el-button icon="Refresh" @click="resetQuery">重置</el-button>
			</el-form-item>
		</el-form>

		<el-row :gutter="10" class="mb8">
			<!-- <el-col :span="1.5">
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['app:paymentRecord:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:paymentRecord:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:paymentRecord:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:paymentRecord:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="paymentRecordList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" prop="id" width="180" />
			<el-table-column label="关联的appId" align="center" prop="appId" width="250">
				<template #default="scope">
					<div>{{appletMes.labelMap[scope.row.appId]}}</div>
				</template>
			</el-table-column>
			<el-table-column label="用户表id" align="center" prop="userTbId" width="180" />
			<el-table-column label="二次效验" align="center" prop="type" width="180">
				<template #default="scope">
					<el-select v-model="scope.row.secondaryVerificationLabel" style="width: 80px"
						@change="toUpdateSecondaryVerificationLabel(scope.row)">
						<el-option v-for="item in secondaryVerificationLabelList" :key="item.value" :label="item.label"
							:value="item.value" />
					</el-select>
				</template>
			</el-table-column>
			<el-table-column label="关联的变更记录表" align="center" prop="relBalanceLog" width="180" />
			<el-table-column label="打款金额" align="center" prop="amount" width="100" />
			<!-- <el-table-column label="备注" align="center" prop="remarkMes" /> -->
			<el-table-column label="标识类型" align="center" prop="identityType" width="180" />
			<el-table-column label="参与方的标识 ID" align="center" prop="identity" width="180" />
			<el-table-column label="收款真实姓名" align="center" prop="realName" width="180" />
			<el-table-column label="网关返回码" align="center" prop="responseCode" width="180" />
			<el-table-column label="收款真实姓名" align="center" prop="realName" width="180" />
			<el-table-column label="业务返回码" align="center" prop="responseSubCode" width="180" />
			<el-table-column label="状态" align="center" prop="status" width="100" fixed="right">
				<template #default="scope">
					<dict-tag :options="app_success_error" :value="scope.row.status" />
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="180">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:paymentRecord:edit']">查看详情</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:paymentRecord:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改打款记录对话框 -->
		<el-dialog :title="title" v-model="open" width="800px" append-to-body>
			<el-form ref="paymentRecordRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="appId" >
					{{form.appId}}
				</el-form-item>
				<el-form-item label="用户id" >
					{{form.userTbId}}
				</el-form-item>
				<el-form-item label="关联的变更记录表">
					{{form.relBalanceLog}}
				</el-form-item>
				<el-form-item label="打款金额" >
					{{form.amount}}
				</el-form-item>
				<el-form-item label="标识类型" >
					{{form.identityType}}
				</el-form-item>
				<el-form-item label="参与方的标识 ID" >
					{{form.identity}}
				</el-form-item>
				<el-form-item label="收款真实姓名" >
					{{form.realName}}
				</el-form-item>
				<el-form-item label="网关返回码" >
					{{form.responseCode}}
				</el-form-item>
				<el-form-item label="业务返回码" >
					{{form.responseSubCode}}
				</el-form-item>
				<el-form-item label="业务返回码描述" >
					{{form.responseSubMes}}
				</el-form-item>
				<el-form-item label="业务返回json" >
					<div class="my-text">
						{{form.responseJson}}
					</div>
				</el-form-item>
				<el-form-item label="状态">
					<el-select v-model="form.status" placeholder="请选择状态" clearable style="width: 190px" disabled>
						<el-option v-for="dict in app_success_error" :key="dict.value" :label="dict.label"
							:value="dict.value" />
					</el-select>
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

<script setup name="PaymentRecord">
	import {
		listPaymentRecord,
		getPaymentRecord,
		delPaymentRecord,
		addPaymentRecord,
		updatePaymentRecord,
		updateSecondaryVerificationLabel
	} from "@/api/app/paymentRecord";
	import {
		listAllByRedis
	} from "@/api/app/applet"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_success_error
	} = proxy.useDict('app_success_error');

	const paymentRecordList = ref([]);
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
			status: null,
			remarkMes: null,
		},
		rules: {
			userTbId: [{
				required: true,
				message: "用户id不能为空",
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

	const appletMes = ref({
		list: [],
		nameMap: {},
		labelMap: {}
	})

	const secondaryVerificationLabelList = ref([{
		label: "否",
		value: "0"
	}, {
		label: "是",
		value: "1"
	}])

	onMounted(async () => {
		appletMes.value = await listAllByRedis()
	})

	/** 查询打款记录列表 */
	function getList() {
		loading.value = true;
		listPaymentRecord(queryParams.value).then(response => {
			paymentRecordList.value = response.rows;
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
			userTbId: null,
			relBalanceLog: null,
			amount: null,
			status: null,
			remarkMes: null,
			errMes: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null,
			secondaryVerificationLabel: null
		};
		proxy.resetForm("paymentRecordRef");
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
		form.value = row;
		open.value = true;
		title.value = "查看打款详情";
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["paymentRecordRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updatePaymentRecord(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addPaymentRecord(form.value).then(response => {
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
			return delPaymentRecord(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/paymentRecord/export', {
			...queryParams.value
		}, `paymentRecord_${new Date().getTime()}.xlsx`)
	}

	/** 修改二次效验状态 */
	function toUpdateSecondaryVerificationLabel(row) {
		loading.value = true;
		let status = row.secondaryVerificationLabel
		try {
			updateSecondaryVerificationLabel({
				id: row.id,
				status: status
			}).then(response => {
				proxy.$modal.msgSuccess("操作成功");
			});
		} catch {
			if (status == "1") {
				status = "0"
			} else {
				status = "1"
			}
			row.secondaryVerificationLabel = status
		} finally {
			loading.value = false;
		}
	}

	getList();
</script>

<style>
	.my-text{
		word-break: break-word;
	}
</style>
