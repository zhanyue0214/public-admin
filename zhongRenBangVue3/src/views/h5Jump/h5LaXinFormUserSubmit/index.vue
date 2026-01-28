<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="拉新url" prop="laXinId">
				<el-select v-model="queryParams.laXinId" placeholder="请选择拉新url" style="width: 190px">
					<el-option v-for="dict in laXinIdNameList" :key="dict.id" :label="dict.name + '('+dict.id+')'"
						:value="dict.id" />
				</el-select>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
				<!-- <el-button icon="Refresh" @click="resetQuery">重置</el-button> -->
			</el-form-item>
		</el-form>
		<template v-if="queryParams.laXinId!=null">
			<el-row :gutter="10" class="mb8">
				<!-- <el-col :span="1.5">
					<el-button type="primary" plain icon="Plus" @click="handleAdd"
						v-hasPermi="['h5Jump:h5LaXinFormUserSubmit:add']">新增</el-button>
				</el-col>
				<el-col :span="1.5">
					<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
						v-hasPermi="['h5Jump:h5LaXinFormUserSubmit:edit']">修改</el-button>
				</el-col> -->
				<el-col :span="1.5">
					<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
						v-hasPermi="['h5Jump:h5LaXinFormUserSubmit:remove']">删除</el-button>
				</el-col>
				<!-- <el-col :span="1.5">
					<el-button type="warning" plain icon="Download" @click="handleExport"
						v-hasPermi="['h5Jump:h5LaXinFormUserSubmit:export']">导出</el-button>
				</el-col> -->
				<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
			</el-row>

			<el-table v-loading="loading" :data="h5LaXinFormUserSubmitList" @selection-change="handleSelectionChange">
				<el-table-column type="selection" width="55" align="center" fixed />
				<el-table-column label="提交时间" align="center" prop="createTime" width="180" fixed />
				<el-table-column label="id" align="center" prop="id" width="180" />
				<el-table-column label="备注" align="center" prop="remark" width="180" />
				<el-table-column v-for="item in tableTileList" :label="item.name" align="center" :prop="item.id"
					width="250" />
				<el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180"
					fixed="right">
					<template #default="scope">
						<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
							v-hasPermi="['h5Jump:h5LaXinFormUserSubmit:edit']">查看</el-button>
						<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
							v-hasPermi="['h5Jump:h5LaXinFormUserSubmit:remove']">删除</el-button>
					</template>
				</el-table-column>
			</el-table>

			<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
				v-model:limit="queryParams.pageSize" @pagination="getList" />

			<!-- 添加或修改提交数据对话框 -->
			<el-dialog title="提交内容" v-model="open" width="800px" append-to-body>
				<el-form ref="h5LaXinFormUserSubmitRef" :model="form" :rules="rules" label-width="auto">
					<el-form-item label="提交时间">
						{{form.createTime}}
					</el-form-item>
					<el-form-item :label="item.label" v-for="item in form.mes">
						{{item.value}}
					</el-form-item>
				</el-form>
				<template #footer>
					<div class="dialog-footer">
						<!-- <el-button type="primary" @click="submitForm">确 定</el-button> -->
						<el-button @click="cancel">关 闭</el-button>
					</div>
				</template>
			</el-dialog>

		</template>

	</div>
</template>

<script setup name="H5LaXinFormUserSubmit">
	import {
		ref
	} from "vue";
	import {
		listH5LaXinFormUserSubmit,
		getH5LaXinFormUserSubmit,
		delH5LaXinFormUserSubmit,
		addH5LaXinFormUserSubmit,
		updateH5LaXinFormUserSubmit,
		getLaXinIdNameList,
		getLaXinFormIdNameList
	} from "@/api/h5Jump/h5LaXinFormUserSubmit";
	import {
		onMounted
	} from "vue";

	const {
		proxy
	} = getCurrentInstance();

	const h5LaXinFormUserSubmitList = ref([]);
	const open = ref(false);
	const loading = ref(true);
	const showSearch = ref(true);
	const ids = ref([]);
	const single = ref(true);
	const multiple = ref(true);
	const total = ref(0);
	const title = ref("");
	const laXinIdNameList = ref([])

	const data = reactive({
		form: {},
		queryParams: {
			pageNum: 1,
			pageSize: 10,
			laXinId: null,
			mes: null,
		},
		rules: {
			laXinId: [{
				required: true,
				message: "落地页id不能为空",
				trigger: "blur"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	const tableTileList = ref([])

	watch(() => queryParams.value.laXinId, async (n) => {
		await initLaXinFormIdNameList()
		getList();
	})

	onMounted(() => {
		toGetLaXinIdNameList()
	})

	async function toGetLaXinIdNameList() {
		let res = await getLaXinIdNameList()
		let data = res.data
		laXinIdNameList.value = data
		if (queryParams.value.laXinId == null && data.length > 0) {
			queryParams.value.laXinId = data[0].id
		}
	}

	async function initLaXinFormIdNameList() {
		let res = await getLaXinFormIdNameList(queryParams.value.laXinId)
		tableTileList.value = res.data
	}

	/** 查询提交数据列表 */
	function getList() {
		loading.value = true;
		listH5LaXinFormUserSubmit(queryParams.value).then(response => {
			let data = response.data
			h5LaXinFormUserSubmitList.value = data.records;
			total.value = data.total;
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
			laXinId: null,
			mes: null,
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("h5LaXinFormUserSubmitRef");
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
		title.value = "添加提交数据";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getH5LaXinFormUserSubmit(_id).then(response => {
			let data = response.data
			data.mes = JSON.parse(data.mes)
			console.log(data)
			form.value = data;
			open.value = true;
			title.value = "修改提交数据";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["h5LaXinFormUserSubmitRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateH5LaXinFormUserSubmit(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addH5LaXinFormUserSubmit(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除提交数据编号为"' + _ids + '"的数据项？').then(function() {
			return delH5LaXinFormUserSubmit(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('h5Jump/h5LaXinFormUserSubmit/export', {
			...queryParams.value
		}, `h5LaXinFormUserSubmit_${new Date().getTime()}.xlsx`)
	}
</script>