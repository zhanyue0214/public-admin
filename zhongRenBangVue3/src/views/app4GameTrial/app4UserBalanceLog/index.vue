<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="用户id" prop="userTbId">
				<el-input v-model="queryParams.userTbId" placeholder="请输入用户表id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="变更类型" prop="type">
				<el-select v-model="queryParams.type" placeholder="请选择变更类型" clearable style="width: 190px">
					<el-option v-for="dict in userAmountTypeMes.list" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in userBalanceLogStatusMes.list" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="是否需要审核" prop="needReviewStatus">
				<el-select v-model="queryParams.needReviewStatus" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in app_need_status" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="创建日期" prop="createTimeList">
				<el-date-picker v-model="queryParams.createTimeList" type="daterange" range-separator="~"
					value-format="YYYY-MM-DD" start-placeholder="开始日期" end-placeholder="结束日期" />
			</el-form-item>
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<el-button icon="Refresh" @click="resetQuery">重置</el-button>
			</el-form-item>
		</el-form>

		<el-row :gutter="10" class="mb8">
			<!-- <el-col :span="1.5">
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['app4GameTrial:app4UserBalanceLog:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app4GameTrial:app4UserBalanceLog:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="app4UserBalanceLogList.length == 0"
					@click="handleDeleteAll" v-hasPermi="['app4GameTrial:app4UserBalanceLog:remove']">全部删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app4GameTrial:app4UserBalanceLog:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app4GameTrial:app4UserBalanceLog:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="app4UserBalanceLogList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" width="180" prop="id" />
			<el-table-column label="用户表id" align="center" prop="userTbId" width="180" />
			<el-table-column label="原本余额" align="center" prop="balanceBefore" width="150" />
			<el-table-column label="变更余额" align="center" prop="balanceChange" width="150" />
			<el-table-column label="变更后余额" align="center" prop="balanceAfter" width="150" />
			<el-table-column label="已完成游戏" align="center" prop="todayGameTaskCount" width="150" />
			<el-table-column label="已提现成功" align="center" prop="withdrawCount" width="150" />
			<el-table-column label="游戏任务" align="center" prop="isGameTask" width="150">
				<template #default="scope">
					{{scope.row.isGameTask=='1'?'是':'否'}}
				</template>
			</el-table-column>
			<el-table-column label="变更类型" align="center" prop="type" width="180">
				<template #default="scope">
					{{userAmountTypeMes.map[scope.row.type]}}
				</template>
			</el-table-column>
			<el-table-column label="任务广告id" align="center" prop="taskId" width="150" />
			<el-table-column label="是否需要审核" align="center" prop="needReviewStatus" width="180">
				<template #default="scope">
					<dict-tag :options="app_need_status" :value="scope.row.needReviewStatus" />
				</template>
			</el-table-column>
			<el-table-column label="审核时间" align="center" prop="reviewTime" width="180" />
			<el-table-column label="驳回理由" align="center" prop="reasonForRejection" width="250" />
			<el-table-column label="状态" align="center" prop="status" fixed="right" width="150">
				<template #default="scope">
					{{userBalanceLogStatusMes.map[scope.row.status]}}
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="200">
				<template #default="scope">
					<el-button v-if="scope.row.status==0" link type="warning" icon="Edit"
						@click="handleUpdate(scope.row)" v-hasPermi="['app:userBalanceLog:edit']">审核</el-button>
					<el-button v-else link type="primary" icon="Search" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:userBalanceLog:edit']">查看</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:userBalanceLog:remove']">删除</el-button>
					<!-- <el-button link type="primary" icon="WarnTriangleFilled" @click="toBlock(scope.row)"
						v-hasPermi="['app:userBalanceLog:remove']">拉黑</el-button> -->
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改用户余额变更对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userBalanceLogRef" :model="form" :rules="rules" label-width="auto">
				<!-- <el-form-item label="appId" prop="appId">
					<el-input v-model="form.appId" placeholder="请输入appId" disabled />
				</el-form-item> -->
				<el-form-item label="用户表id" prop="userTbId">
					<el-input v-model="form.userTbId" placeholder="请输入用户表id" disabled />
				</el-form-item>
				<el-form-item label="原本余额" prop="balanceBefore">
					<el-input v-model="form.balanceBefore" placeholder="请输入原本余额" disabled />
				</el-form-item>
				<el-form-item label="变更余额" prop="balanceChange">
					<el-input v-model="form.balanceChange" placeholder="请输入变更余额" disabled />
				</el-form-item>
				<el-form-item label="变更后余额" prop="balanceAfter">
					<el-input v-model="form.balanceAfter" placeholder="请输入变更后余额" disabled />
				</el-form-item>
				<el-form-item label="申请时间" prop="createTime">
					<el-date-picker v-model="form.createTime" type="datetime" disabled />
				</el-form-item>
				<el-form-item label="变更类型" prop="type">
					<el-select v-model="form.type" placeholder="请选择变更类型" disabled>
						<el-option v-for="dict in userAmountTypeMes.list" :key="dict.value" :label="dict.label"
							:value="dict.value"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="驳回理由" prop="type">
					<el-input v-model="form.reasonForRejection" autosize type="textarea" placeholder="请输入驳回理由" clearable
						:disabled="form.status!='0'" maxlength="500" />
				</el-form-item>
			</el-form>
			<template #footer>
				<div class="dialog-footer">
					<template v-if="form.status=='0'">
						<el-button type="primary" @click="toReviewPass">通 过</el-button>
						<el-button type="danger" @click="toReviewReject">驳 回</el-button>
					</template>
					<el-button @click="cancel">关 闭</el-button>
				</div>
			</template>
		</el-dialog>
	</div>
</template>

<script setup name="App4UserBalanceLog">
	import {
		onMounted
	} from "vue";
	import {
		listApp4UserBalanceLog,
		getApp4UserBalanceLog,
		delApp4UserBalanceLog,
		delApp4UserBalanceLogAll,
		addApp4UserBalanceLog,
		updateApp4UserBalanceLog,
		reviewPass,
		reviewReject,
		getUserBalanceLogStatusMes
	} from "@/api/app4GameTrial/app4UserBalanceLog";
	import {
		getUserAmountTypeMes
	} from "@/api/app4GameTrial/app4User"
	import {
		isNull
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close,
		app_need_status
	} = proxy.useDict('app_open_close','app_need_status');

	const app4UserBalanceLogList = ref([]);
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
			type: null,
			status: null,
			createTimeList: null,
			secondaryVerificationLabel: null
		},
		rules: {
			userTbId: [{
				required: true,
				message: "用户表id不能为空",
				trigger: "blur"
			}],
			balanceBefore: [{
				required: true,
				message: "原本余额不能为空",
				trigger: "blur"
			}],
			balanceChange: [{
				required: true,
				message: "变更余额不能为空",
				trigger: "blur"
			}],
			balanceAfter: [{
				required: true,
				message: "变更后金额不能为空",
				trigger: "blur"
			}],
			type: [{
				required: true,
				message: "变更类型不能为空",
				trigger: "change"
			}],
			status: [{
				required: true,
				message: "状态不能为空",
				trigger: "change"
			}],
			needReviewStatus: [{
				required: true,
				message: "是否需要审核不能为空",
				trigger: "change"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);


	// 用户余额变更状态信息
	const userBalanceLogStatusMes = ref({
		list: [],
		map: {}
	})

	// 用户余额变更状态信息
	const userAmountTypeMes = ref({
		list: [],
		map: {}
	})

	onMounted(async () => {
		let res1 = await getUserBalanceLogStatusMes()
		userBalanceLogStatusMes.value = res1.data
		let res2 = await getUserAmountTypeMes()
		userAmountTypeMes.value = res2.data
		getList()
	})

	/** 查询用户余额变更列表 */
	function getList() {
		loading.value = true;
		listApp4UserBalanceLog(queryParams.value).then(response => {
			app4UserBalanceLogList.value = response.rows;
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
			balanceBefore: null,
			balanceChange: null,
			balanceAfter: null,
			type: null,
			taskId: null,
			withdrawalRulesId: null,
			status: null,
			needReviewStatus: null,
			reasonForRejection: null,
			reviewBy: null,
			reviewTime: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("app4UserBalanceLogRef");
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
		title.value = "添加用户余额变更";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getApp4UserBalanceLog(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改用户余额变更";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["app4UserBalanceLogRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateApp4UserBalanceLog(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addApp4UserBalanceLog(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除用户余额变更编号为"' + _ids + '"的数据项？').then(function() {
			return delApp4UserBalanceLog(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 删除按钮操作 */
	function handleDeleteAll(row) {
		proxy.$modal.confirm('是否确认删除所有用户余额数据项？').then(function() {
			// let createTimeList = queryParams.value.createTimeList
			// console.log(createTimeList)
			return delApp4UserBalanceLogAll(queryParams.value);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app4GameTrial/app4UserBalanceLog/export', {
			...queryParams.value
		}, `app4UserBalanceLog_${new Date().getTime()}.xlsx`)
	}

	/** 审核通过 */
	function toReviewPass() {
		proxy.$modal.confirm('是否通过该申请？').then(function() {
			reviewPass({
				id: form.value.id,
			}).then(response => {
				let res = response.data;
				if (res.isSuccess) {
					proxy.$modal.msgSuccess("操作成功");
					open.value = false;
					getList();
				} else {
					proxy.$modal.msgError(res.errMes);
				}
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