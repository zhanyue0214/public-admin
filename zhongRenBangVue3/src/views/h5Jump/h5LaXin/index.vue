<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="独立链接" prop="url">
				<el-input v-model="queryParams.url" placeholder="请输入独立链接" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="页面标题" prop="title">
				<el-input v-model="queryParams.title" placeholder="请输入页面标题" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="按钮文字" prop="buttonText">
				<el-input v-model="queryParams.buttonText" placeholder="请输入按钮文字" clearable @keyup.enter="handleQuery" />
			</el-form-item>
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
					v-hasPermi="['h5Jump:h5LaXin:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['h5Jump:h5LaXin:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['h5Jump:h5LaXin:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['h5Jump:h5LaXin:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="h5LaXinList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="备注" align="center" prop="remark" />
			<el-table-column label="独立链接" align="center" prop="url" />
			<el-table-column label="链接地址" align="center" prop="" width="200">
				<template #default="scope">
					<el-text class="myUrl" type="primary" @click="toCopyUrl(backUrl + scope.row.url)">
						{{backUrl + scope.row.url}}
					</el-text>
				</template>
			</el-table-column>
			<el-table-column label="页面标题" align="center" prop="title" />
			<el-table-column label="背景图" align="center" prop="backImg" width="100">
				<template #default="scope">
					<image-preview :src="scope.row.backImg" :width="50" :height="50" />
				</template>
			</el-table-column>
			<el-table-column label="按钮文字" align="center" prop="buttonText" />
			<el-table-column label="跳转h5地址" align="center" prop="jumpH5" />
			<el-table-column label="排序" align="center" prop="sort" />
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<dict-tag :options="app_open_close" :value="scope.row.status" />
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['h5Jump:h5LaXin:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['h5Jump:h5LaXin:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改H5落地页对话框 -->
		<el-dialog :title="title" v-model="open" width="1000px" append-to-body>
			<el-form ref="h5LaXinRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="独立链接" prop="url">
					<el-input v-model="form.url" placeholder="请输入独立链接" />
				</el-form-item>
				<el-form-item label="备注" prop="remark">
					<el-input v-model="form.remark" placeholder="请输入备注" />
				</el-form-item>
				<el-form-item label="页面标题" prop="title">
					<el-input v-model="form.title" placeholder="请输入页面标题" />
				</el-form-item>
				<el-form-item label="背景图" prop="backImg">
					<image-upload2 v-model="form.backImg" :open="open" fileName="backImg"
						@updateImg="updateImg($event, 'backImg')" />
				</el-form-item>
				<el-form-item label="按钮文字" prop="buttonText">
					<el-input v-model="form.buttonText" placeholder="请输入按钮文字" />
				</el-form-item>
				<el-form-item label="跳转h5地址" prop="jumpH5">
					<el-input v-model="form.jumpH5" type="textarea" placeholder="请输入内容" />
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input-number v-model="form.sort" :min="1" :max="999999999999999" />
				</el-form-item>
				<el-form-item label="状态" prop="status">
					<el-radio-group v-model="form.status">
						<el-radio v-for="dict in app_open_close" :key="dict.value"
							:label="dict.value">{{dict.label}}</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-divider></el-divider>
				<el-form-item label="表单内容">
					<el-button type="primary" @click="addFormInput">新增字段</el-button>
				</el-form-item>
				<el-table :data="form.formInputList" stripe style="width: 100%">
					<el-table-column align="center" label="序号" width="80">
						<template #default="scope">
							{{scope.$index + 1}}
						</template>
					</el-table-column>
					<el-table-column align="center" label="名称" prop="name">
						<template #default="scope">
							<el-input v-model="scope.row.name" placeholder="请输入名称" />
						</template>
					</el-table-column>
					<el-table-column align="center" label="类型" prop="valueType">
						<template #default="scope">
							<el-select v-model="scope.row.valueType" placeholder="请选择类型" filterable>
								<el-option v-for="dict in inputTypeMes.list" :key="dict.value" :label="dict.label"
									:value="dict.value" />
							</el-select>
						</template>
					</el-table-column>
					<el-table-column align="center" label="下拉框关联" prop="selectId">
						<template #default="scope">
							<el-select v-if="scope.row.valueType=='4'" v-model="scope.row.relId" placeholder="请选择类型"
								filterable>
								<el-option v-for="dict in selectList" :key="dict.value" :label="dict.label"
									:value="dict.value" />
							</el-select>
						</template>
					</el-table-column>
					<el-table-column align="center" label="必填" prop="notNull" width="100">
						<template #default="scope">
							<el-switch v-model="scope.row.notNull" active-value="1" inactive-value="0"></el-switch>
						</template>
					</el-table-column>
					<el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
						<template #default="scope">
							<el-button link type="primary" icon="ArrowUp" :disabled="scope.$index==0"
								@click="moveFormInput(scope.$index,-1)">上移</el-button>
							<el-button link type="primary" icon="ArrowDown"
								:disabled="scope.$index==form.formInputList.length-1"
								@click="moveFormInput(scope.$index,1)">下移</el-button>
							<el-button link type="primary" icon="Delete"
								@click="deleteFormInput(scope.$index)">删除</el-button>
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

<script setup name="H5LaXin">
	import {
		onMounted,
		ref
	} from "vue";
	import {
		listH5LaXin,
		getH5LaXin,
		delH5LaXin,
		addH5LaXin,
		updateH5LaXin,
		getInputType,
		getSelectList
	} from "@/api/h5Jump/h5LaXin";
	import {
		initFileForm
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const backUrl = ref("https://qmw-data.com/laxin/")
	const h5LaXinList = ref([]);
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
			url: null,
			title: null,
			buttonText: null,
			jumpH5: null,
			status: null,
		},
		rules: {
			url: [{
				required: true,
				message: "独立链接不能为空",
				trigger: "blur"
			}],
			status: [{
				required: true,
				message: "状态不能为空",
				trigger: "change"
			}],
			backImg: [{
				required: true,
				message: "背景图不能为空",
				trigger: "blur"
			}],
		}
	});
	const formFile = ref({});

	const inputTypeMes = ref({
		list: [],
		map: {},
	})

	const selectList = ref([])

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	watch(() => open, (n, o) => {
		formFile.value = {}
	}, {
		deep: true
	})

	onMounted(() => {
		getList()
		toGetInputType()
		toGetSelectList()
	})

	/** 查询H5落地页列表 */
	function toGetInputType() {
		loading.value = true;
		getInputType().then(response => {
			inputTypeMes.value = response.data
			loading.value = false;
		});
	}

	/** 获取下拉框列表 */
	function toGetSelectList() {
		loading.value = true;
		getSelectList().then(response => {
			selectList.value = response.data
			loading.value = false;
		});
	}

	/** 查询H5落地页列表 */
	function getList() {
		loading.value = true;
		listH5LaXin(queryParams.value).then(response => {
			h5LaXinList.value = response.rows;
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
			url: null,
			backImg: null,
			buttonText: null,
			jumpType: null,
			jumpH5: null,
			sort: null,
			status: "1",
			formInputList: [],
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("h5LaXinRef");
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
		title.value = "添加H5落地页";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getH5LaXin(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改H5落地页";
		});
	}

	function addFormInput() {
		let list = inputTypeMes.value.list
		let formInputList = form.value.formInputList
		formInputList.push({
			valueType: list[0].value
		})
		form.value.formInputList = formInputList
	}

	function deleteFormInput(index) {
		let list = form.value.formInputList
		list.splice(index, 1)
		form.value.formInputList = list
	}

	function moveFormInput(index, updeteIndex) {
		let list = form.value.formInputList
		let nowMes = list[index]
		list[index] = list[index + updeteIndex]
		list[index + updeteIndex] = nowMes
		form.value.formInputList = list
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["h5LaXinRef"].validate(valid => {
			if (valid) {
				if (!checkFormList()) {
					return
				}
				let form2 = {
					...form.value
				}
				form2.formInputListJson = JSON.stringify(form2.formInputList)
				let formData = initFileForm(form2, formFile.value);
				if (form2.id != null) {
					updateH5LaXin(formData).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addH5LaXin(formData).then(response => {
						proxy.$modal.msgSuccess("新增成功");
						open.value = false;
						getList();
					});
				}
			}
		});
	}

	function checkFormList() {
		let list = form.value.formInputList
		if (list.length == 0) {
			proxy.$modal.msgError("表单内容不能为空");
			return false
		}
		for (let i = 0; i < list.length; i++) {
			let single = list[i]
			if (isNull(single.name)) {
				proxy.$modal.msgError("序号" + (i + 1) + "的名称不能为空");
				return false
			}
			if (single.valueType == '4' && isNull(single.relId)) {
				proxy.$modal.msgError("序号" + (i + 1) + "的下拉框关联不能为空");
				return false
			}
		}
		return true
	}

	function isNull(string) {
		return string == null || string == undefined || string == ""
	}



	/** 删除按钮操作 */
	function handleDelete(row) {
		const _ids = row.id || ids.value;
		proxy.$modal.confirm('是否确认删除H5落地页编号为"' + _ids + '"的数据项？').then(function() {
			return delH5LaXin(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('h5Jump/h5LaXin/export', {
			...queryParams.value
		}, `h5LaXin_${new Date().getTime()}.xlsx`)
	}

	function toCopyUrl(e) {
		navigator.clipboard.writeText(e);
		proxy.$modal.msgSuccess("复制成功");
	}

	const updateImg = (e, s) => {
		let key = s + 'File'
		let file = e.file;
		formFile.value[key] = file.raw;
		form.value[s] = file.raw;
	}
</script>

<style>
	.myUrl {
		cursor: pointer;
	}
</style>