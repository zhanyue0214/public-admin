<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="任务id" prop="taskId">
				<el-input v-model="queryParams.taskId" placeholder="请输入任务id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="类型" prop="type">
				<el-select v-model="queryParams.type" placeholder="请选择类型" clearable style="width: 190px">
					<el-option v-for="dict in app_user_task_step_type" :key="dict.value" :label="dict.label"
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
					v-hasPermi="['app:userTaskStep:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:userTaskStep:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:userTaskStep:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:userTaskStep:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userTaskStepList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="任务id" align="center" prop="taskId" />
			<el-table-column label="排序" align="center" prop="sort" />
			<el-table-column label="类型" align="center" prop="type">
				<template #default="scope">
					<dict-tag :options="app_user_task_step_type" :value="scope.row.type" />
				</template>
			</el-table-column>
			<el-table-column label="步骤说明" align="center" prop="instructions" />
			<el-table-column label="文字内容" align="center" prop="text" />
			<el-table-column label="图片" align="center" prop="img" width="100">
				<template #default="scope">
					<image-preview :src="scope.row.img" :width="50" :height="50" />
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:userTaskStep:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:userTaskStep:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改高佣任务步骤对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userTaskStepRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="任务id" prop="taskId">
					<el-input v-model="form.taskId" placeholder="请输入任务id" />
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input v-model="form.sort" placeholder="请输入排序" />
				</el-form-item>
				<el-form-item label="类型" prop="type">
					<el-select v-model="form.type" placeholder="请选择类型">
						<el-option v-for="dict in app_user_task_step_type" :key="dict.value" :label="dict.label"
							:value="parseInt(dict.value)"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="步骤说明" prop="instructions">
					<el-input v-model="form.instructions" type="textarea" placeholder="请输入内容" />
				</el-form-item>
				<el-form-item label="文字内容" prop="text">
					<el-input v-model="form.text" type="textarea" placeholder="请输入内容" />
				</el-form-item>
				<el-form-item label="图片" prop="img">
					<image-upload v-model="form.img" />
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

<script setup name="UserTaskStep">
	import {
		listUserTaskStep,
		getUserTaskStep,
		delUserTaskStep,
		addUserTaskStep,
		updateUserTaskStep
	} from "@/api/app/userTaskStep";

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_user_task_step_type
	} = proxy.useDict('app_user_task_step_type');

	const userTaskStepList = ref([]);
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
			taskId: null,
			type: null,
			instructions: null,
		},
		rules: {
			taskId: [{
				required: true,
				message: "任务id不能为空",
				trigger: "blur"
			}],
			sort: [{
				required: true,
				message: "排序不能为空",
				trigger: "blur"
			}],
			type: [{
				required: true,
				message: "类型不能为空",
				trigger: "change"
			}],
			instructions: [{
				required: true,
				message: "步骤说明不能为空",
				trigger: "blur"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	/** 查询高佣任务步骤列表 */
	function getList() {
		loading.value = true;
		listUserTaskStep(queryParams.value).then(response => {
			userTaskStepList.value = response.rows;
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
			taskId: null,
			sort: null,
			type: null,
			instructions: null,
			text: null,
			img: null,
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("userTaskStepRef");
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
		title.value = "添加高佣任务步骤";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getUserTaskStep(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改高佣任务步骤";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["userTaskStepRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateUserTaskStep(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addUserTaskStep(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除高佣任务步骤编号为"' + _ids + '"的数据项？').then(function() {
			return delUserTaskStep(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/userTaskStep/export', {
			...queryParams.value
		}, `userTaskStep_${new Date().getTime()}.xlsx`)
	}

	getList();
</script>