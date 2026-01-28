<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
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
					v-hasPermi="['app:withdrawalRules:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:withdrawalRules:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:withdrawalRules:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:withdrawalRules:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="withdrawalRulesList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="提现金额" align="center" prop="amount" />
			<el-table-column label="要求完成高佣任务数" align="center" prop="myTaskCount" />
			<el-table-column label="排序" align="center" prop="sort" />
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.status" active-value="1" inactive-value="0"
						@change="toUpdateStatus(scope.row)" />
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:withdrawalRules:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:withdrawalRules:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改提现规则对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="withdrawalRulesRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="提现金额（元）" prop="amount">
					<el-input-number v-model="form.amount" :precision="2" :step="0.01" :min="0.01" :max="999"
						controls-position="right">
					</el-input-number>
				</el-form-item>
				<el-form-item label="要求完成高佣任务数" prop="myTaskCount">
					<el-input-number v-model="form.myTaskCount" :min="0" :max="9999999999" controls-position="right" />
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input-number v-model="form.sort" :min="0" :max="9999999999" controls-position="right" />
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

<script setup name="WithdrawalRules">
	import {
		listWithdrawalRules,
		getWithdrawalRules,
		delWithdrawalRules,
		addWithdrawalRules,
		updateWithdrawalRules,
		updateStatus
	} from "@/api/app/withdrawalRules";

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const withdrawalRulesList = ref([]);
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
			status: null,
		},
		rules: {
			amount: [{
				required: true,
				message: "提现金额不能为空",
				trigger: "blur"
			}],
			myTaskCount: [{
				required: true,
				message: "要求完成高佣任务数不能为空",
				trigger: "blur"
			}],
			sort: [{
				required: true,
				message: "排序不能为空",
				trigger: "blur"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	/** 查询提现规则列表 */
	function getList() {
		loading.value = true;
		listWithdrawalRules(queryParams.value).then(response => {
			withdrawalRulesList.value = response.rows;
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
			amount: 0.01,
			myTaskCount: 0,
			sort: 0,
			status: "1",
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("withdrawalRulesRef");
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
		title.value = "添加提现规则";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getWithdrawalRules(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改提现规则";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["withdrawalRulesRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateWithdrawalRules(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addWithdrawalRules(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除提现规则编号为"' + _ids + '"的数据项？').then(function() {
			return delWithdrawalRules(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/withdrawalRules/export', {
			...queryParams.value
		}, `withdrawalRules_${new Date().getTime()}.xlsx`)
	}

	function toUpdateStatus(row) {
		loading.value = true;
		try {
			updateStatus({
				id: row.id,
				status: row.status
			}).then(response => {
				proxy.$modal.msgSuccess("操作成功");
			});
		} catch {
			if (status == "1") {
				status = "0"
			} else {
				status = "1"
			}
			row.status = status
		} finally {
			loading.value = false;
		}
	}

	getList();
</script>