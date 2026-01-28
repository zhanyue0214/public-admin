<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="协议key" prop="myKey">
				<el-input v-model="queryParams.myKey" placeholder="请输入协议key" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="页面标题" prop="title">
				<el-input v-model="queryParams.title" placeholder="请输入页面标题" clearable @keyup.enter="handleQuery" />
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
					v-hasPermi="['app:agreement:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:agreement:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:agreement:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:agreement:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="agreementList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="协议key" align="center" prop="myKey" />
			<el-table-column label="名称" align="center" prop="name" />
			<el-table-column label="页面标题" align="center" prop="title" />
			<el-table-column label="页面内容" align="center" prop="mes">
				<template #default="scope">
					<div class="textOverflowEllipsis2 myText">
						{{scope.row.mes}}
					</div>
				</template>
			</el-table-column>
			<el-table-column label="备注" align="center" prop="remark">
				<template #default="scope">
					<div class="textOverflowEllipsis2 myText">
						{{scope.row.remark}}
					</div>
				</template>
			</el-table-column>
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<dict-tag :options="app_open_close" :value="scope.row.status" />
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:agreement:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:agreement:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改协议管理对话框 -->
		<el-dialog :title="title" v-model="open" width="800px" append-to-body>
			<el-form ref="agreementRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="协议key" prop="myKey">
					<el-input v-model="form.myKey" placeholder="请输入协议key" maxlength="250"
						:disabled="isNotNull(form.id)" />
				</el-form-item>
				<el-form-item label="名称" prop="name">
					<el-input v-model="form.name" type="textarea" placeholder="请输入名称" maxlength="250" />
				</el-form-item>
				<el-form-item label="页面标题" prop="title">
					<el-input v-model="form.title" placeholder="请输入页面标题" maxlength="250" />
				</el-form-item>
				<el-form-item label="页面内容" prop="mes">
					<el-input v-model="form.mes" type="textarea" :rows="10" placeholder="请输入内容" />
				</el-form-item>
				<el-form-item label="备注" prop="remark">
					<el-input v-model="form.remark" type="textarea" autosize placeholder="请输入备注" maxlength="250" />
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

<script setup name="Agreement">
	import {
		isNotNull
	} from "@/api/app/public";
	import {
		listAgreement,
		getAgreement,
		delAgreement,
		addAgreement,
		updateAgreement
	} from "@/api/app/agreement";



	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const agreementList = ref([]);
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
			myKey: null,
			name: null,
			title: null,
			mes: null,
			status: null,
		},
		rules: {
			myKey: [{
				required: true,
				message: "协议key不能为空",
				trigger: "blur"
			}],
			name: [{
				required: true,
				message: "名称不能为空",
				trigger: "blur"
			}],
			mes: [{
				required: true,
				message: "内容不能为空",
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

	/** 查询协议管理列表 */
	function getList() {
		loading.value = true;
		listAgreement(queryParams.value).then(response => {
			agreementList.value = response.rows;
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
			myKey: null,
			name: null,
			title: null,
			mes: null,
			remark: null,
			status: "1",
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("agreementRef");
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
		title.value = "添加协议管理";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getAgreement(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改协议管理";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["agreementRef"].validate(valid => {
			if (valid) {
				if (form.value.id != null) {
					updateAgreement(form.value).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addAgreement(form.value).then(response => {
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
		proxy.$modal.confirm('是否确认删除协议管理编号为"' + _ids + '"的数据项？').then(function() {
			return delAgreement(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/agreement/export', {
			...queryParams.value
		}, `agreement_${new Date().getTime()}.xlsx`)
	}

	getList();
</script>
<style>
	/**
	 * 超出2行省略号
	 */
	.myText {
		white-space: pre-line;
	}
</style>