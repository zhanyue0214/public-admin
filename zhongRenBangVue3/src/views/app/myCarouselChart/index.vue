<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="关联的appId" prop="appId">
				<el-select v-model="queryParams.appId" placeholder="请选择关联的小程序" clearable style="width: 190px"
					filterable>
					<el-option v-for="dict in appletMes.list" :key="dict.appId" :label="dict.label"
						:value="dict.appId" />
				</el-select>
			</el-form-item>
			<el-form-item label="排序" prop="sort">
				<el-input v-model="queryParams.sort" placeholder="请输入排序" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="跳转类型" prop="jumpType">
				<el-select v-model="queryParams.jumpType" placeholder="请选择跳转类型" clearable style="width: 190px">
					<el-option v-for="dict in jumpTypeMes.list" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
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
					v-hasPermi="['app:myCarouselChart:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:myCarouselChart:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:myCarouselChart:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:myCarouselChart:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="myCarouselChartList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<el-table-column label="id" align="center" prop="id" />
			<el-table-column label="关联的appId" align="center" prop="appId">
				<template #default="scope">
					<div>{{appletMes.labelMap[scope.row.appId]}}</div>
				</template>
			</el-table-column>
			<el-table-column label="图片地址" align="center" prop="img" width="100">
				<template #default="scope">
					<image-preview :src="scope.row.img" :width="50" :height="50" />
				</template>
			</el-table-column>
			<el-table-column label="排序" align="center" prop="sort" />
			<el-table-column label="跳转类型" align="center" prop="jumpType">
				<template #default="scope">
					{{jumpTypeMes.map[scope.row.jumpType]}}
				</template>
			</el-table-column>
			<el-table-column label="状态" align="center" prop="status">
				<template #default="scope">
					<el-switch v-model="scope.row.status" active-value="1" inactive-value="0"
						@change="toUpdateStatus(scope.row)"></el-switch>
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:myCarouselChart:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:myCarouselChart:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改轮播图对话框 -->
		<el-dialog :title="title" v-model="open" width="500px" append-to-body>
			<el-form ref="myCarouselChartRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="关联的appId" prop="appId">
					<el-select v-model="form.appId" placeholder="请选择关联的小程序" clearable filterable>
						<el-option v-for="dict in appletMes.list" :key="dict.appId" :label="dict.label"
							:value="dict.appId" />
					</el-select>
				</el-form-item>
				<el-form-item label="图片地址" prop="img">
					<image-upload2 v-model="form.img" :open="open" fileName="img"
						@updateImg="updateImg($event, 'img')" />
				</el-form-item>
				<el-form-item label="排序" prop="sort">
					<el-input-number v-model="form.sort" placeholder="请输入排序" :min="0" :max="9999999999"
						controls-position="right" />
				</el-form-item>
				<el-form-item label="跳转类型" prop="jumpType">
					<el-select v-model="form.jumpType" placeholder="请选择跳转类型">
						<el-option v-for="dict in jumpTypeMes.list" :key="dict.value" :label="dict.label"
							:value="dict.value"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="h5地址" prop="jumpH5">
					<el-input v-model="form.jumpH5" type="textarea" placeholder="请输入h5地址" />
				</el-form-item>
				<el-form-item label="跳转小程序appId" prop="jumpAppletAppid">
					<el-input v-model="form.jumpAppletAppid" placeholder="请输入跳转小程序appId" />
				</el-form-item>
				<el-form-item label="跳转小程序path" prop="jumpAppletPath">
					<el-input v-model="form.jumpAppletPath" placeholder="请输入跳转小程序path" />
				</el-form-item>
				<el-form-item label="跳转自定义任务" prop="jumpTaskId">
					<el-input v-model="form.jumpTaskId" placeholder="请输入跳转自定义任务" />
				</el-form-item>
				<el-form-item label="状态" prop="status">
					<el-switch v-model="form.status" active-value="1" inactive-value="0" />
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

<script setup name="MyCarouselChart">
	import {
		onMounted,
		ref,
		watch
	} from "vue";
	import {
		listMyCarouselChart,
		getMyCarouselChart,
		delMyCarouselChart,
		addMyCarouselChart,
		updateMyCarouselChart,
		updateStatus
	} from "@/api/app/myCarouselChart";
	import {
		getJumpTypeMes
	} from "@/api/app/config";
	import {
		initFileForm
	} from "@/api/app/public"
	import {
		listAllByRedis
	} from "@/api/app/applet"
	import {
		isNotNull
	} from "@/api/app/public";
	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const myCarouselChartList = ref([]);
	const open = ref(false);
	const loading = ref(true);
	const showSearch = ref(true);
	const ids = ref([]);
	const single = ref(true);
	const multiple = ref(true);
	const total = ref(0);
	const title = ref("");
	const jumpTypeMes = ref({
		list: [],
		map: {}
	})

	const data = reactive({
		form: {},
		queryParams: {
			pageNum: 1,
			pageSize: 10,
			appId: null,
			img: null,
			sort: null,
			jumpType: null,
			status: null,
		},
		rules: {
			// appId: [{
			// 	required: true,
			// 	message: "关联的appId不能为空",
			// 	trigger: "blur"
			// }],
			img: [{
				required: true,
				message: "图片地址不能为空",
				trigger: "blur"
			}],
			sort: [{
				required: true,
				message: "排序不能为空",
				trigger: "blur"
			}],
			jumpType: [{
				required: true,
				message: "跳转类型不能为空",
				trigger: "change"
			}],
			status: [{
				required: true,
				message: "状态不能为空",
				trigger: "change"
			}],
		}
	});

	const formFile = ref({});

	const appletMes = ref({
		list: [],
		nameMap: {},
		labelMap: {}
	})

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

	onMounted(async () => {
		let res = await getJumpTypeMes()
		jumpTypeMes.value = res.data
		console.log(jumpTypeMes.value)
		appletMes.value = await listAllByRedis()
	})

	/** 查询轮播图列表 */
	function getList() {
		loading.value = true;
		listMyCarouselChart(queryParams.value).then(response => {
			myCarouselChartList.value = response.rows;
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
			appId: null,
			img: null,
			sort: 0,
			jumpType: "0",
			jumpH5: null,
			jumpAppletAppid: null,
			jumpAppletPath: null,
			jumpTaskId: null,
			status: "1",
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null
		};
		proxy.resetForm("myCarouselChartRef");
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
		title.value = "添加轮播图";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getMyCarouselChart(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改轮播图";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["myCarouselChartRef"].validate(valid => {
			if (valid) {
				let formData = initFileForm(form.value, formFile.value);
				if (form.value.id != null) {
					updateMyCarouselChart(formData).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
					});
				} else {
					addMyCarouselChart(formData).then(response => {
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
		proxy.$modal.confirm('是否确认删除轮播图编号为"' + _ids + '"的数据项？').then(function() {
			return delMyCarouselChart(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/myCarouselChart/export', {
			...queryParams.value
		}, `myCarouselChart_${new Date().getTime()}.xlsx`)
	}
	const updateImg = (e, s) => {
		let file = e.file;
		switch (s) {
			case 'img':
				formFile.value.imgFile = file.raw;
				form.value.img = file.raw;
				break;
		}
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