<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="用户表id" prop="userTbId">
				<el-input v-model="queryParams.userTbId" placeholder="请输入用户表id" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="支持设备" prop="equipment">
				<el-select v-model="queryParams.equipment" placeholder="请选择支持设备" clearable style="width: 190px">
					<el-option v-for="dict in app_task_equipment" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="名称" prop="projectName">
				<el-input v-model="queryParams.projectName" placeholder="请输入名称" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="接单限时" prop="limitedTime">
				<el-select v-model="queryParams.limitedTime" placeholder="请选择接单限时" clearable style="width: 190px">
					<el-option v-for="dict in app_task_time" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="用户审核时间" prop="reviewTime">
				<el-select v-model="queryParams.reviewTime" placeholder="请选择用户审核时间" clearable style="width: 190px">
					<el-option v-for="dict in app_task_time" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="做单次数" prop="frequencyType">
				<el-select v-model="queryParams.frequencyType" placeholder="请选择做单次数" clearable style="width: 190px">
					<el-option v-for="dict in frequencyMes.list" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="后台审核时间" prop="backendReviewTime">
				<el-date-picker clearable v-model="queryParams.backendReviewTime" type="date" value-format="YYYY-MM-DD"
					placeholder="请选择后台审核时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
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
					v-hasPermi="['app:userTask:add']">新增</el-button>
			</el-col> -->
			<!-- <el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:userTask:edit']">修改</el-button>
			</el-col> -->
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:userTask:remove']">删除</el-button>
			</el-col>
			<!-- <el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:userTask:export']">导出</el-button>
			</el-col> -->
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="userTaskList" @selection-change="handleSelectionChange">
			<!-- <el-table-column type="selection" width="55" align="center" /> -->
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" width="180" align="center" prop="id" />
			<el-table-column label="用户表id" width="180" align="center" prop="userTbId" />
			<el-table-column label="任务图标" align="center" prop="img" width="100">
				<template #default="scope">
					<image-preview :src="scope.row.img" :width="50" :height="50" />
				</template>
			</el-table-column>
			<el-table-column label="类型" width="180" align="center" prop="type" />
			<el-table-column label="支持设备" width="100" align="center" prop="equipment">
				<template #default="scope">
					<dict-tag :options="app_task_equipment" :value="scope.row.equipment" />
				</template>
			</el-table-column>
			<el-table-column label="名称" width="180" align="center" prop="projectName" />
			<el-table-column label="标题" width="180" align="center" prop="projectTitle" />
			<el-table-column label="说明" width="180" align="center" prop="projectDescription" />
			<el-table-column label="接单限时" width="150" align="center" prop="limitedTime">
				<template #default="scope">
					<dict-tag :options="app_task_time" :value="scope.row.limitedTime" />
				</template>
			</el-table-column>
			<el-table-column label="用户审核时间" width="150" align="center" prop="reviewTime">
				<template #default="scope">
					<dict-tag :options="app_task_time" :value="scope.row.reviewTime" />
				</template>
			</el-table-column>
			<el-table-column label="做单次数" align="center" prop="frequencyType">
				<template #default="scope">
					{{frequencyMes.map[scope.row.frequencyType]}}
				</template>
			</el-table-column>
			<el-table-column label="重复次数" align="center" prop="numberOfRepetitions">
				<template #default="scope">
					<dict-tag :options="app_task_number_of_repetitions" :value="scope.row.numberOfRepetitions" />
				</template>
			</el-table-column>
			<el-table-column label="后台审核时间" align="center" prop="backendReviewTime" width="180">
				<template #default="scope">
					<span>{{ parseTime(scope.row.backendReviewTime, '{y}-{m}-{d}') }}</span>
				</template>
			</el-table-column>
			<el-table-column label="任务佣金" align="center" prop="commission" />
			<el-table-column label="任务数" align="center" prop="numberOfTask" />
			<el-table-column label="排序" align="center" prop="sort" />
			<el-table-column label="状态" align="center" prop="status" width="100" fixed="right">
				<template #default="scope">
					{{statusMes.map[scope.row.status]}}
				</template>
			</el-table-column>
			<el-table-column label="更新时间" align="center" prop="updateTime" width="180">
				<template #default="scope">
					<span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
				</template>
			</el-table-column>
			<el-table-column label="操作" width="250" fixed="right" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button v-if="scope.row.status == '0'" link type="success" icon="Finished"
						@click="handleUpdate(scope.row,true)" v-hasPermi="['app:userTask:edit']">审核</el-button>
					<el-button v-else link type="primary" icon="Edit" @click="handleUpdate(scope.row,false)"
						v-hasPermi="['app:userTask:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:userTask:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改高佣任务对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="userTaskRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="用户表id" prop="userTbId">
					<el-input v-model="form.userTbId" placeholder="请输入用户表id" :disabled="reviewStatus" />
				</el-form-item>
				<el-form-item label="支持设备" prop="equipment">
					<el-radio-group v-model="form.equipment" :disabled="reviewStatus">
						<el-radio v-for="dict in app_task_equipment" :key="dict.value"
							:label="dict.value">{{dict.label}}</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="名称" prop="projectName">
					<el-input v-model="form.projectName" placeholder="请输入名称" :disabled="reviewStatus" />
				</el-form-item>
				<el-form-item label="标题" prop="projectTitle">
					<el-input v-model="form.projectTitle" placeholder="请输入标题" :disabled="reviewStatus" />
				</el-form-item>
				<el-form-item label="说明" prop="projectDescription">
					<el-input v-model="form.projectDescription" placeholder="请输入说明" :disabled="reviewStatus" />
				</el-form-item>
				<el-form-item label="接单限时" prop="limitedTime">
					<el-select v-model="form.limitedTime" placeholder="请选择接单限时" :disabled="reviewStatus">
						<el-option v-for="dict in app_task_time" :key="dict.value" :label="dict.label"
							:value="parseInt(dict.value)"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="用户审核时间" prop="reviewTime">
					<el-select v-model="form.reviewTime" placeholder="请选择用户审核时间" :disabled="reviewStatus">
						<el-option v-for="dict in app_task_time" :key="dict.value" :label="dict.label"
							:value="parseInt(dict.value)"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="做单次数" prop="frequencyType">
					<el-select v-model="form.frequencyType" placeholder="请选择做单次数" :disabled="reviewStatus">
						<el-option v-for="dict in frequencyMes.list" :key="dict.value" :label="dict.label"
							:value="dict.value"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="重复次数" prop="numberOfRepetitions">
					<el-select v-model="form.numberOfRepetitions" placeholder="请选择重复次数" :disabled="reviewStatus">
						<el-option v-for="dict in app_task_number_of_repetitions" :key="dict.value" :label="dict.label"
							:value="parseInt(dict.value)"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="后台审核时间" prop="backendReviewTime">
					<el-date-picker clearable v-model="form.backendReviewTime" type="date" value-format="YYYY-MM-DD"
						placeholder="请选择后台审核时间" :disabled="reviewStatus">
					</el-date-picker>
				</el-form-item>
				<el-form-item label="任务佣金" prop="commission">
					<el-input v-model="form.commission" placeholder="请输入任务佣金" :disabled="reviewStatus" />
				</el-form-item>
				<el-form-item label="任务数" prop="numberOfTask">
					<el-input-number v-model="form.numberOfTask" :min="0" :max="999999999" controls-position="right" />
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input-number v-model="form.sort" :min="0" :max="999999999" controls-position="right" />
				</el-form-item>
				<el-form-item v-if="!reviewStatus" label="状态" prop="status">
					<el-select v-model="form.status" placeholder="请选择状态" :disabled="reviewStatus">
						<el-option v-for="dict in statusMes.list" :key="dict.value" :label="dict.label"
							:value="dict.value"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="驳回理由" prop="reasonForRejection">
					<el-input v-model="form.reasonForRejection" autosize type="textarea" maxlength="250"
						placeholder="请输入驳回理由" :disabled="!reviewStatus" />
				</el-form-item>
			</el-form>
			<template #footer>
				<div class="dialog-footer">
					<template v-if="reviewStatus">
						<!-- 审核 -->
						<el-button type="success" @click="toReview(true)">通 过</el-button>
						<el-button type="danger" @click="toReview(false)">驳 回</el-button>
					</template>
					<el-button v-else type="primary" @click="submitForm">确 定</el-button>
					<el-button @click="cancel">取 消</el-button>
				</div>
			</template>
		</el-dialog>

	</div>
</template>

<script setup name="UserTask">
	import {
		ref
	} from "vue";
	import {
		listUserTask,
		getUserTask,
		delUserTask,
		addUserTask,
		updateUserTask,
		review,
		getStatusList,
		getFrequencyMes
	} from "@/api/app/userTask";
	import {
		onMounted
	} from "vue";

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_task_time,
		app_task_number_of_repetitions,
		app_task_equipment
	} = proxy.useDict('app_task_time', 'app_task_number_of_repetitions',
		'app_task_equipment');

	const userTaskList = ref([]);
	const open = ref(false);
	// 是否审核
	const reviewStatus = ref(false);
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
			equipment: null,
			projectName: null,
			limitedTime: null,
			reviewTime: null,
			frequencyType: null,
			backendReviewTime: null,
			status: null,
		},
		rules: {
			img: [{
				required: true,
				message: "图标不能为空",
				trigger: "change"
			}],
			userTbId: [{
				required: true,
				message: "用户表id不能为空",
				trigger: "blur"
			}],
			type: [{
				required: true,
				message: "类型不能为空",
				trigger: "change"
			}],
			equipment: [{
				required: true,
				message: "支持设备不能为空",
				trigger: "change"
			}],
			limitedTime: [{
				required: true,
				message: "接单限时不能为空",
				trigger: "change"
			}],
			reviewTime: [{
				required: true,
				message: "用户审核时间不能为空",
				trigger: "change"
			}],
			frequencyType: [{
				required: true,
				message: "做单次数不能为空",
				trigger: "change"
			}],
			sort: [{
				required: true,
				message: "排序不能为空",
				trigger: "change"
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

	const statusMes = ref({
		list: [],
		map: {}
	})

	const frequencyMes = ref({
		list: [],
		map: {}
	})

	onMounted(() => {
		init()
	})

	async function init() {
		let statusMesRes = await getStatusList()
		statusMes.value = statusMesRes.data
		let getFrequencyMesRes = await getFrequencyMes()
		frequencyMes.value = getFrequencyMesRes.data
	}

	/** 查询高佣任务列表 */
	function getList() {
		loading.value = true;
		listUserTask(queryParams.value).then(response => {
			userTaskList.value = response.rows;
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
			type: null,
			equipment: null,
			projectName: null,
			projectTitle: null,
			projectDescription: null,
			limitedTime: null,
			reviewTime: null,
			frequencyType: null,
			numberOfRepetitions: null,
			backendReviewTime: null,
			commission: null,
			numberOfTask: null,
			sort: null,
			status: null,
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("userTaskRef");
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
		title.value = "添加高佣任务";
	}

	/** 修改按钮操作 */
	function handleUpdate(row, type) {
		reviewStatus.value = type
		reset();
		const _id = row.id || ids.value
		getUserTask(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改高佣任务";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["userTaskRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateUserTask(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addUserTask(form.value).then(response => {
						proxy.$modal.msgSuccess("新增成功");
						open.value = false;
						getList();
					});
				}
			}
		});
	}

	/** 审核 */
	function toReview(status) {
		review({
			taskId: form.value.id,
			status: status,
			reasonForRejection: form.value.reasonForRejection
		}).then(response => {
			proxy.$modal.msgSuccess("修改成功");
			open.value = false;
			getList();
		});
	}

	/** 删除按钮操作 */
	function handleDelete(row) {
		const _ids = row.id || ids.value;
		proxy.$modal.confirm('是否确认删除高佣任务编号为"' + _ids + '"的数据项？').then(function() {
			return delUserTask(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/userTask/export', {
			...queryParams.value
		}, `userTask_${new Date().getTime()}.xlsx`)
	}

	getList();
</script>