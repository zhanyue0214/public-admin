<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="用户表id" prop="userTbId">
				<el-input v-model="queryParams.userTbId" placeholder="请输入用户表id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="任务id" prop="taskId">
				<el-input v-model="queryParams.taskId" placeholder="请输入任务id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择类型" clearable style="width: 190px">
					<el-option v-for="dict in statusMes.list" :key="dict.value" :label="dict.label"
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
					v-hasPermi="['app:userTaskRegistration:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:userTaskRegistration:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:userTaskRegistration:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:userTaskRegistration:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userTaskRegistrationList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="用户表id" align="center" prop="userTbId" />
			<el-table-column label="任务id" align="center" prop="taskId" />
			<el-table-column label="发布者审核时间" align="center" prop="reviewTime" />
			<el-table-column label="任务佣金" align="center" prop="commission" />
			<el-table-column label="报名时间" align="center" prop="createTime" />
			<el-table-column label="用户提交时间" align="center" prop="submitTime" />
			<el-table-column label="驳回理由" align="center" prop="reasonForRejection" />
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					{{statusMes.map[scope.row.status].label}}
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:userTaskRegistration:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:userTaskRegistration:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改高佣任务报名对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userTaskRegistrationRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="用户表id" prop="userTbId">
					<el-input v-model="form.userTbId" placeholder="请输入用户表id" />
				</el-form-item>
				<el-form-item label="任务id" prop="taskId">
					<el-input v-model="form.taskId" placeholder="请输入任务id" />
				</el-form-item>
				<el-form-item label="发布者审核时间" prop="reviewTime">
					<el-input v-model="form.reviewTime" placeholder="请输入发布者审核时间" />
				</el-form-item>
				<el-form-item label="任务佣金" prop="commission">
					<el-input v-model="form.commission" placeholder="请输入任务佣金" />
				</el-form-item>
				<el-form-item label="用户提交时间" prop="submitTime">
					<el-input v-model="form.submitTime" placeholder="请输入用户提交时间" />
				</el-form-item>
				<el-form-item label="驳回理由" prop="reasonForRejection">
					<el-input v-model="form.reasonForRejection" placeholder="请输入驳回理由" />
				</el-form-item>
				<!-- <el-form-item label="审核状态" prop="status">
					<el-select v-model="form.status" placeholder="请选择类型" clearable style="width: 190px">
						<el-option v-for="dict in statusMes.list" :key="dict.value" :label="dict.label"
							:value="dict.value" />
					</el-select>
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

<script setup name="UserTaskRegistration">
	import {
		listUserTaskRegistration,
		getUserTaskRegistration,
		delUserTaskRegistration,
		addUserTaskRegistration,
		updateUserTaskRegistration,
		getStatusList
	} from "@/api/app/userTaskRegistration";

	const {
		proxy
	} = getCurrentInstance();

	const userTaskRegistrationList = ref([]);
	const open = ref(false);
	const loading = ref(true);
	const showSearch = ref(true);
	const ids = ref([]);
	const single = ref(true);
	const multiple = ref(true);
	const total = ref(0);
	const title = ref("");
	const statusMes = ref({
		list: [],
		map: {}
	});

	const data = reactive({
		form: {},
		queryParams: {
			pageNum: 1,
			pageSize: 10,
			userTbId: null,
			taskId: null,
			reviewTime: null,
			commission: null,
			status: null,
		},
		rules: {
			userTbId: [{
				required: true,
				message: "用户表id不能为空",
				trigger: "blur"
			}],
			taskId: [{
				required: true,
				message: "任务id不能为空",
				trigger: "blur"
			}],
			commission: [{
				required: true,
				message: "任务佣金不能为空",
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

	/** 查询高佣任务报名列表 */
	function getList() {
		loading.value = true;
		listUserTaskRegistration(queryParams.value).then(response => {
			userTaskRegistrationList.value = response.rows;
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
			taskId: null,
			reviewTime: null,
			commission: null,
			reasonForRejection: null,
			status: null,
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("userTaskRegistrationRef");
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
		title.value = "添加高佣任务报名";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getUserTaskRegistration(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改高佣任务报名";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["userTaskRegistrationRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateUserTaskRegistration(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addUserTaskRegistration(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除高佣任务报名编号为"' + _ids + '"的数据项？').then(function() {
			return delUserTaskRegistration(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/userTaskRegistration/export', {
			...queryParams.value
		}, `userTaskRegistration_${new Date().getTime()}.xlsx`)
	}

	async function toGetStatusList() {
		let res = await getStatusList()
		let list = res.data
		let map = {}
		for (let i = 0; i < list.length; i++) {
			let single = list[i]
			map[single.value] = single
		}
		statusMes.value.list = list
		statusMes.value.map = map
	}

	toGetStatusList()
	getList();
</script>