<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="名称" prop="name">
				<el-input v-model="queryParams.name" placeholder="请输入名称" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<!-- <el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in app_open_close" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item> -->
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<el-button icon="Refresh" @click="resetQuery">重置</el-button>
			</el-form-item>
		</el-form>

		<el-row :gutter="10" class="mb8">
			<el-col :span="1.5">
				<el-button type="primary" plain icon="Plus" @click="handleAdd"
					v-hasPermi="['h5Jump:h5JumpFormSelect:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['h5Jump:h5JumpFormSelect:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['h5Jump:h5JumpFormSelect:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['h5Jump:h5JumpFormSelect:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="h5JumpFormSelectList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="名称" align="center" prop="name" />
			<el-table-column label="排序" align="center" prop="sort" />
			<!-- <el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<dict-tag :options="app_open_close" :value="scope.row.status" />
				</template>
			</el-table-column> -->
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['h5Jump:h5JumpFormSelect:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['h5Jump:h5JumpFormSelect:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改下拉选项对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="h5JumpFormSelectRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="名称" prop="name">
					<el-input v-model="form.name" placeholder="请输入名称" />
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input-number v-model="form.sort" :min="1" :max="999999999999999" />
				</el-form-item>
				<!-- <el-form-item label="状态" prop="status">
					<el-radio-group v-model="form.status">
						<el-radio v-for="dict in app_open_close" :key="dict.value"
							:label="dict.value">{{dict.label}}</el-radio>
					</el-radio-group>
				</el-form-item> -->
				<el-divider></el-divider>
				<el-form-item label="选项内容">
					<el-button type="primary" @click="addListMes">新增选项</el-button>
				</el-form-item>
				<el-table :data="form.list" stripe style="width: 100%">
					<el-table-column align="center" label="序号">
						<template #default="scope">
							{{scope.$index + 1}}
						</template>
					</el-table-column>
					<el-table-column align="center" label="选项值" prop="name">
						<template #default="scope">
							<el-input v-model="form.list[scope.$index]" placeholder="请输入值" />
						</template>
					</el-table-column>
					<el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
						<template #default="scope">
							<el-button link type="primary" icon="ArrowUp" :disabled="scope.$index==0"
								@click="moveListMes(scope.$index,-1)">上移</el-button>
							<el-button link type="primary" icon="ArrowDown" :disabled="scope.$index==form.list.length-1"
								@click="moveListMes(scope.$index,1)">下移</el-button>
							<el-button link type="primary" icon="Delete"
								@click="deleteListMes(scope.$index)">删除</el-button>
						</template>
					</el-table-column>
				</el-table>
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

<script setup name="H5JumpFormSelect">
	import {
		listH5JumpFormSelect,
		getH5JumpFormSelect,
		delH5JumpFormSelect,
		addH5JumpFormSelect,
		updateH5JumpFormSelect
	} from "@/api/h5Jump/h5JumpFormSelect";
	import {
		initFileForm
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const h5JumpFormSelectList = ref([]);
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
			name: null,
			status: null,
		},
		rules: {
			name: [{
				required: true,
				message: "名称不能为空",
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

	/** 查询下拉选项列表 */
	function getList() {
		loading.value = true;
		listH5JumpFormSelect(queryParams.value).then(response => {
			h5JumpFormSelectList.value = response.rows;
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
			name: null,
			sort: 10,
			list: [],
			status: "1",
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("h5JumpFormSelectRef");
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
		title.value = "添加下拉选项";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getH5JumpFormSelect(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改下拉选项";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["h5JumpFormSelectRef"].validate(valid => {
			if (valid) {
				if (!checkFormList()) {
					return
				}
				if (form.value.id != null) {
					updateH5JumpFormSelect(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addH5JumpFormSelect(form.value).then(response => {
						proxy.$modal.msgSuccess("新增成功");
						open.value = false;
						getList();
					});
				}
			}
		});
	}

	function checkFormList() {
		let list = form.value.list
		if (list.length == 0) {
			proxy.$modal.msgError("选项内容不能为空");
			return false
		}
		for (let i = 0; i < list.length; i++) {
			let singlt = list[i]
			if (singlt == null || singlt == undefined || singlt == "") {
				proxy.$modal.msgError("序号" + (i + 1) + "的值不能为空");
				return false
			}
		}
		return true
	}

	/** 删除按钮操作 */
	function handleDelete(row) {
		const _ids = row.id || ids.value;
		proxy.$modal.confirm('是否确认删除下拉选项编号为"' + _ids + '"的数据项？').then(function() {
			return delH5JumpFormSelect(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('h5Jump/h5JumpFormSelect/export', {
			...queryParams.value
		}, `h5JumpFormSelect_${new Date().getTime()}.xlsx`)
	}

	function addListMes() {
		let list = form.value.list
		list.push(null)
		form.value.list = list
	}

	function deleteListMes(index) {
		let list = form.value.list
		list.splice(index, 1)
		form.value.list = list
	}

	function moveListMes(index, updeteIndex) {
		let list = form.value.list
		let nowMes = list[index]
		list[index] = list[index + updeteIndex]
		list[index + updeteIndex] = nowMes
		form.value.list = list
	}

	getList();
</script>