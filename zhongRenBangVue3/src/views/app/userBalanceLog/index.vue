<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<!-- <el-form-item label="appId" prop="appId">
				<el-select v-model="queryParams.appId" placeholder="请选择关联的小程序" clearable style="width: 190px"
					filterable>
					<el-option v-for="dict in appletMes.list" :key="dict.appId" :label="dict.label"
						:value="dict.appId" />
				</el-select>
			</el-form-item> -->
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
			<!-- <el-form-item label="二次效验" prop="secondaryVerificationLabel">
				<el-select v-model="queryParams.secondaryVerificationLabel" style="width: 190px">
					<el-option v-for="item in secondaryVerificationLabelList" :key="item.value" :label="item.label"
						:value="item.value" />
				</el-select>
			</el-form-item> -->
			<el-form-item label="创建日期" prop="createTimeList">
				<el-date-picker v-model="queryParams.createTimeList" type="daterange" range-separator="~"
					value-format="YYYY-MM-DD" start-placeholder="开始日期" end-placeholder="结束日期" :size="size" />
			</el-form-item>
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<el-button icon="Refresh" @click="resetQuery">重置</el-button>
			</el-form-item>
		</el-form>

		<el-row :gutter="10" class="mb8">
			<!-- <el-col :span="1.5">
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['app:userBalanceLog:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:userBalanceLog:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="userBalanceLogList.length == 0"
					@click="handleDeleteAll" v-hasPermi="['app:userBalanceLog:remove']">全部删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:userBalanceLog:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:userBalanceLog:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userBalanceLogList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" width="180" prop="id" />
			<!-- <el-table-column label="小程序" align="center" width="250" prop="appId">
				<template #default="scope">
					<div>{{appletMes.labelMap[scope.row.appId]}}</div>
				</template>
			</el-table-column> -->
			<el-table-column label="用户表id" align="center" prop="userTbId" width="180" />
			<!-- <el-table-column label="二次效验" align="center" prop="type" width="180">
				<template #default="scope">
					<el-select v-model="scope.row.secondaryVerificationLabel" style="width: 80px"
						@change="toUpdateSecondaryVerificationLabel(scope.row)">
						<el-option v-for="item in secondaryVerificationLabelList" :key="item.value" :label="item.label"
							:value="item.value" />
					</el-select>
				</template>
			</el-table-column> -->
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
					<el-button link type="primary" icon="WarnTriangleFilled" @click="toBlock(scope.row)"
						v-hasPermi="['app:userBalanceLog:remove']">拉黑</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改用户余额变更对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userBalanceLogRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="appId" prop="appId">
					<el-input v-model="form.appId" placeholder="请输入appId" disabled />
				</el-form-item>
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
						:disabled="!reviewStatus" maxlength="500" />
				</el-form-item>
			</el-form>
			<template #footer>
				<div class="dialog-footer">
					<template v-if="reviewStatus">
						<el-button type="primary" @click="toReviewPass">通 过</el-button>
						<el-button type="danger" @click="toReviewReject">驳 回</el-button>
					</template>
					<el-button @click="cancel">关 闭</el-button>
				</div>
			</template>
		</el-dialog>
	</div>
</template>

<script setup name="UserBalanceLog">
	import {
		listUserBalanceLog,
		getUserBalanceLog,
		delUserBalanceLog,
		delUserBalanceLogAll,
		addUserBalanceLog,
		updateUserBalanceLog,
		reviewPass,
		reviewReject,
		getUserBalanceLogStatusMes,
		updateSecondaryVerificationLabel,
		block
	} from "@/api/app/userBalanceLog";
	import {
		listAllByRedis
	} from "@/api/app/applet"
	import {
		getUserAmountTypeMes
	} from "@/api/app/user"
	import {
		ref
	} from "vue";
	import {
		isNull
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_need_status
	} = proxy.useDict('app_need_status');

	const secondaryVerificationLabelList = ref([{
		label: "否",
		value: "0"
	}, {
		label: "是",
		value: "1"
	}])

	const userBalanceLogList = ref([]);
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
			type: null,
			status: null,
			createTimeList: null,
			secondaryVerificationLabel: null
		},
		rules: {
			userTbId: [{
				required: true,
				message: "用户id不能为空",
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
				message: "变更后余额不能为空",
				trigger: "blur"
			}],
			type: [{
				required: true,
				message: "变更类型不能为空",
				trigger: "change"
			}],
		}
	});

	const appletMes = ref({
		list: [],
		nameMap: {},
		labelMap: {}
	})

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

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	onMounted(async () => {
		let res1 = await getUserBalanceLogStatusMes()
		userBalanceLogStatusMes.value = res1.data
		let res2 = await getUserAmountTypeMes()
		userAmountTypeMes.value = res2.data
		appletMes.value = await listAllByRedis()
	})

	/** 查询用户余额变更列表 */
	function getList() {
		loading.value = true;
		listUserBalanceLog(queryParams.value).then(response => {
			userBalanceLogList.value = response.rows;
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
			reasonForRejection: null,
			type: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("userBalanceLogRef");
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
		reviewStatus.value = row.status == '0'
		reset();
		const _id = row.id || ids.value
		getUserBalanceLog(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改用户余额变更";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["userBalanceLogRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateUserBalanceLog(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addUserBalanceLog(form.value).then(response => {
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
			return delUserBalanceLog(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 拉黑按钮操作 */
	function toBlock(row) {
		const _ids = row.userTbId;
		proxy.$modal.confirm('是否确认拉黑该用户？').then(function() {
			return block(_ids);
		}).then(() => {
			proxy.$modal.msgSuccess("拉黑成功");
		}).catch(() => {});
	}

	/** 删除按钮操作 */
	function handleDeleteAll(row) {
		proxy.$modal.confirm('是否确认删除所有用户余额数据项？').then(function() {
			// let createTimeList = queryParams.value.createTimeList
			// console.log(createTimeList)
			return delUserBalanceLogAll(queryParams.value);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}



	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/userBalanceLog/export', {
			...queryParams.value
		}, `userBalanceLog_${new Date().getTime()}.xlsx`)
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