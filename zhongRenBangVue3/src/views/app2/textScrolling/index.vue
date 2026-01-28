<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="文字内容" prop="mes">
				<el-input v-model="queryParams.mes" placeholder="请输入文字内容" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="排序" prop="sort">
				<el-input v-model="queryParams.sort" placeholder="请输入排序" clearable @keyup.enter="handleQuery" />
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
					v-hasPermi="['app2:textScrolling:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app2:textScrolling:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app2:textScrolling:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app2:textScrolling:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="textScrollingList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="图片" align="center" prop="img" width="100">
				<template #default="scope">
					<image-preview :src="scope.row.img" :width="50" :height="50" />
				</template>
			</el-table-column>
			<el-table-column label="文字内容" align="center" prop="mes" />
			<el-table-column label="排序" align="center" prop="sort" />
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<el-switch v-model="scope.row.status" active-value="1" inactive-value="0"
						@change="toUpdateStatus(scope.row)"></el-switch>
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app2:textScrolling:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app2:textScrolling:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改文字滚动对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="textScrollingRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="图片地址" prop="img">
					<image-upload2 v-model="form.img" :open="open" fileName="img"
						@updateImg="updateImg($event, 'img')" />
				</el-form-item>
				<el-form-item label="文字内容" prop="mes">
					<el-input v-model="form.mes" placeholder="请输入文字内容" />
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input-number v-model="form.sort" placeholder="请输入排序" :min="0" :max="9999999999"
						controls-position="right" />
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

<script setup name="TextScrolling">
	import {
		listTextScrolling,
		getTextScrolling,
		delTextScrolling,
		addTextScrolling,
		updateTextScrolling,
		updateStatus
	} from "@/api/app2/textScrolling"
	import {
		initFileForm
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const textScrollingList = ref([]);
	const open = ref(false);
	const loading = ref(true);
	const showSearch = ref(true);
	const ids = ref([]);
	const single = ref(true);
	const multiple = ref(true);
	const total = ref(0);
	const title = ref("");
	const formFile = ref({});

	const data = reactive({
		form: {},
		queryParams: {
			pageNum: 1,
			pageSize: 10,
			mes: null,
			sort: null,
			status: null,
		},
		rules: {
			img: [{
				required: true,
				message: "图片内容不能为空",
				trigger: "blur"
			}],
			mes: [{
				required: true,
				message: "文字内容不能为空",
				trigger: "blur"
			}],
			status: [{
				required: true,
				message: "状态不能为空",
				trigger: "change"
			}],
		}
	});

	watch(() => open, (n, o) => {
		formFile.value = {}
	}, {
		deep: true
	})

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	/** 查询文字滚动列表 */
	function getList() {
		loading.value = true;
		listTextScrolling(queryParams.value).then(response => {
			textScrollingList.value = response.rows;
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
			img: null,
			mes: null,
			sort: 0,
			status: "1",
			version: null,
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("textScrollingRef");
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
		title.value = "添加文字滚动";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getTextScrolling(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改文字滚动";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["textScrollingRef"].validate(valid => {
			if (valid) {
				let formData = initFileForm(form.value, formFile.value);
				if (form.value.id != null) {
					updateTextScrolling(formData).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addTextScrolling(formData).then(response => {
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
		proxy.$modal.confirm('是否确认删除文字滚动编号为"' + _ids + '"的数据项？').then(function() {
			return delTextScrolling(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app2/textScrolling/export', {
			...queryParams.value
		}, `textScrolling_${new Date().getTime()}.xlsx`)
	}

	const updateImg = (e, s) => {
		let key = s + 'File'
		let file = e.file;
		formFile.value[key] = file.raw;
		form.value[s] = file.raw;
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