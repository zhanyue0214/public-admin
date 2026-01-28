<template>
	<div class="app-container">
		<el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
			<el-form-item label="appId" prop="appId">
				<el-input v-model="queryParams.appId" placeholder="请输入appId" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="名称" prop="name">
				<el-input v-model="queryParams.name" placeholder="请输入名称" clearable @keyup.enter="handleQuery" />
			</el-form-item>
			<el-form-item label="状态" prop="status">
				<el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 190px">
					<el-option v-for="dict in app_open_close" :key="dict.value" :label="dict.label"
						:value="dict.value" />
				</el-select>
			</el-form-item>
			<el-form-item label="小程序模板" prop="modelType">
				<el-select v-model="queryParams.modelType" placeholder="请选择模板" clearable style="width: 190px">
					<el-option v-for="dict in appletModelMes.list" :key="dict.value" :label="dict.label"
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
					v-hasPermi="['app:applet:add']">新增</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate"
					v-hasPermi="['app:applet:edit']">修改</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete"
					v-hasPermi="['app:applet:remove']">删除</el-button>
			</el-col>
			<el-col :span="1.5">
				<el-button type="warning" plain icon="Download" @click="handleExport"
					v-hasPermi="['app:applet:export']">导出</el-button>
			</el-col>
			<right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
		</el-row>

		<el-table v-loading="loading" :data="appletList" @selection-change="handleSelectionChange">
			<el-table-column type="selection" width="55" align="center" />
			<el-table-column label="创建时间" align="center" prop="createTime" width="180" />
			<!-- <el-table-column label="id" align="center" prop="id" /> -->
			<el-table-column label="appId" align="center" prop="appId" width="180" />
			<el-table-column label="名称" align="center" prop="name" width="150" />
			<el-table-column label="模板类型" align="center" prop="modelType" width="100">
				<template #default="scope">
					<div>
						{{appletModelMes.map[scope.row.modelType]}}
					</div>
				</template>
			</el-table-column>
			<el-table-column label="加密方式" align="center" prop="encryption" width="100">
				<template #default="scope">
					<div>
						{{encryptionMes.map[scope.row.encryption]}}
					</div>
				</template>
			</el-table-column>
			<el-table-column label="图文广告" align="center" prop="ad1Status" width="100">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.ad1Status" active-value="1"
						inactive-value="0" @change="toUpdateStatus(scope.row,1)" />
				</template>
			</el-table-column>
			<el-table-column label="信息流广告" align="center" prop="ad2Status" width="100">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.ad2Status" active-value="1"
						inactive-value="0" @change="toUpdateStatus(scope.row,2)" />
				</template>
			</el-table-column>
			<el-table-column label="全屏广告" align="center" prop="ad3Status" width="100">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.ad3Status" active-value="1"
						inactive-value="0" @change="toUpdateStatus(scope.row,3)" />
				</template>
			</el-table-column>
			<el-table-column label="激励广告" align="center" prop="ad4Status" width="100">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.ad4Status" active-value="1"
						inactive-value="0" @change="toUpdateStatus(scope.row,4)" />
				</template>
			</el-table-column>
			<el-table-column label="任务广告" align="center" prop="ad5Status" width="100">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.ad5Status" active-value="1"
						inactive-value="0" @change="toUpdateStatus(scope.row,5)" />
				</template>
			</el-table-column>
			<el-table-column label="插屏广告" align="center" prop="ad6Status" width="100">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.ad6Status" active-value="1"
						inactive-value="0" @change="toUpdateStatus(scope.row,6)" />
				</template>
			</el-table-column>
			<el-table-column label="备注" align="center" prop="remark" width="200">
				<template #default="scope">
					<div v-if="scope.row.remark == '1'">

					</div>
				</template>
			</el-table-column>
			<el-table-column label="状态" align="center" prop="status" fixed="right" width="100">
				<template #default="scope">
					<el-switch class="myFormItem-switch" v-model="scope.row.status" active-value="1" inactive-value="0"
						@change="toUpdateStatus(scope.row)" />
				</template>
			</el-table-column>
			<el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="180">
				<template #default="scope">
					<el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
						v-hasPermi="['app:applet:edit']">修改</el-button>
					<el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
						v-hasPermi="['app:applet:remove']">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<pagination v-show="total>0" :total="total" v-model:page="queryParams.pageNum"
			v-model:limit="queryParams.pageSize" @pagination="getList" />

		<!-- 添加或修改小程序管理对话框 -->
		<el-dialog :title="title" v-model="open" width="800px" append-to-body>
			<el-form ref="appletRef" :model="form" :rules="rules" label-width="auto">
				<el-form-item label="appId" prop="appId">
					<el-input v-model="form.appId" placeholder="请输入appId" maxlength="250" />
				</el-form-item>
				<el-form-item label="名称" prop="name">
					<el-input v-model="form.name" placeholder="请输入名称" maxlength="250" />
				</el-form-item>
				<el-form-item label="模板内容" prop="modelType">
					<el-select v-model="form.modelType" placeholder="请选择模板" style="width: 190px" filterable>
						<el-option v-for="dict in appletModelMes.list" :key="dict.value" :label="dict.label"
							:value="dict.value" />
					</el-select>
				</el-form-item>
				<el-form-item label="加密方式" prop="encryption">
					<el-radio-group v-model="form.encryption">
						<el-radio v-for="item in encryptionMes.list" :value="item.value">{{item.label}}</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="应用私钥" prop="privateKey">
					<el-input v-model="form.privateKey" placeholder="请输入应用私钥" :rows="2" type="textarea" maxlength="2000"
						show-word-limit />
				</el-form-item>
				<el-form-item label="应用公钥" prop="publicKey">
					<el-input v-model="form.publicKey" placeholder="请输入应用公钥" :rows="2" type="textarea" maxlength="500"
						show-word-limit />
				</el-form-item>
				<template v-if="form.encryption=='1'">
					<!-- 密钥 -->
					<el-form-item label="支付宝公钥" prop="alipayPublicKey">
						<el-input v-model="form.alipayPublicKey" placeholder="请输入支付宝公钥" :rows="2" type="textarea"
							maxlength="500" show-word-limit />
					</el-form-item>
				</template>
				<template v-else-if="form.encryption=='2'">
					<!-- 证书 -->
					<el-form-item label="应用公钥证书" prop="appCertPath">
						<image-upload2 v-model="form.appCertPath" fileName="appCertPath" :open="open"
							@updateImg="updateImg" :fileType="['crt']" />
					</el-form-item>
					<el-form-item label="支付宝公钥证书" prop="alipayCertPath">
						<image-upload2 v-model="form.alipayCertPath" fileName="alipayCertPath" :open="open"
							@updateImg="updateImg" :fileType="['crt']" />
					</el-form-item>
					<el-form-item label="支付宝根证书" prop="alipayRootCertPath">
						<image-upload2 v-model="form.alipayRootCertPath" fileName="alipayRootCertPath" :open="open"
							@updateImg="updateImg" :fileType="['crt']" />
					</el-form-item>
				</template>
				<el-form-item label="aes密钥" prop="aes">
					<el-input v-model="form.aes" placeholder="请输入aes密钥" maxlength="250" />
				</el-form-item>
				<el-divider content-position="left">广告</el-divider>
				<el-form-item label="不重复任务" prop="doNotRepeatTasksStatus">
					<el-switch class="myFormItem-switch" v-model="form.doNotRepeatTasksStatus" active-value="1"
						inactive-value="0" />
				</el-form-item>
				<el-form-item label="图文广告" prop="ad1SpaceCode" class="myFormItem">
					<el-input v-model="form.ad1SpaceCode" placeholder="请输入图文广告spaceCode" />
					<el-switch class="myFormItem-switch" v-model="form.ad1Status" active-value="1" inactive-value="0"
						maxlength="250" />
				</el-form-item>
				<el-form-item label="信息流广告" prop="ad2SpaceCode" class="myFormItem">
					<el-input v-model="form.ad2SpaceCode" placeholder="请输入信息流广告spaceCode" />
					<el-switch class="myFormItem-switch" v-model="form.ad2Status" active-value="1" inactive-value="0"
						maxlength="250" />
				</el-form-item>
				<el-form-item label="全屏广告" prop="ad3SpaceCode" class="myFormItem">
					<el-input v-model="form.ad3SpaceCode" placeholder="请输入全屏广告spaceCode" />
					<el-switch class="myFormItem-switch" v-model="form.ad3Status" active-value="1" inactive-value="0"
						maxlength="250" />
				</el-form-item>
				<el-form-item label="激励广告" prop="ad4SpaceCode" class="myFormItem">
					<el-input v-model="form.ad4SpaceCode" placeholder="请输入激励广告spaceCode" />
					<el-switch class="myFormItem-switch" v-model="form.ad4Status" active-value="1" inactive-value="0"
						maxlength="250" />
				</el-form-item>
				<el-form-item label="任务广告" prop="ad5SpaceCode" class="myFormItem">
					<el-input v-model="form.ad5SpaceCode" placeholder="请输入任务广告spaceCode" />
					<el-switch class="myFormItem-switch" v-model="form.ad5Status" active-value="1" inactive-value="0"
						maxlength="250" />
				</el-form-item>
				<el-form-item label="展示任务类型" prop="ad5SpaceCode" class="myFormItem">
					<el-checkbox-group v-model="form.ad5NotTaskCategoryList">
						<el-checkbox label="浏览任务" value="PageView" />
						<el-checkbox label="资产拉新" value="Acquisition" />
						<el-checkbox label="转化营销" value="Revenue" />
						<el-checkbox label="无任务类型" value="Other" />
						<el-checkbox label="游戏" value="game" />
					</el-checkbox-group>
				</el-form-item>
				<el-form-item label="插屏广告" prop="ad6Status" class="myFormItem">
					<el-input v-model="form.ad6SpaceCode" placeholder="请输入插屏广告spaceCode" />
					<el-switch class="myFormItem-switch" v-model="form.ad6Status" active-value="1" inactive-value="0"
						maxlength="250" />
				</el-form-item>
				<template v-if="form.modelType=='2'">
					<el-divider content-position="left">个性化</el-divider>
					<el-form-item label="个性化内容" prop="backImg">
						<el-switch class="myFormItem-switch" v-model="form.personalizationStatus" active-value="1"
							inactive-value="0" />
					</el-form-item>
					<template v-if="form.personalizationStatus=='1'">
						<el-form-item label="背景图片" prop="backImg">
							<image-upload2 v-model="form.backImg" fileName="backImg" :open="open" @updateImg="updateImg" />
						</el-form-item>
						<el-form-item label="按钮图片" prop="buttonImg">
							<image-upload2 v-model="form.buttonImg" fileName="buttonImg" :open="open"
								@updateImg="updateImg" />
						</el-form-item>
						<el-form-item label="任务背景" prop="taskImg">
							<image-upload2 v-model="form.taskImg" fileName="taskImg" :open="open" @updateImg="updateImg" />
						</el-form-item>
						<el-form-item label="任务按钮图片" prop="taskButtonImg">
							<image-upload2 v-model="form.taskButtonImg" fileName="taskButtonImg" :open="open"
								@updateImg="updateImg" />
						</el-form-item>
					</template>
				</template>
				<el-divider content-position="left">其他</el-divider>
				<el-form-item label="打款小程序" prop="designatedPayment">
					<el-select v-model="form.designatedPayment" placeholder="请选择指定打款小程序，放空则默认" clearable
						style="width: 190px" filterable>
						<el-option v-for="dict in appletMes.list" :key="dict.appId" :label="dict.label"
							:value="dict.id" />
					</el-select>
				</el-form-item>
				<el-form-item label="备注" prop="remark">
					<el-input v-model="form.remark" placeholder="请输入备注" :rows="2" type="textarea" maxlength="250"
						show-word-limit />
				</el-form-item>
				<el-form-item label="状态" prop="status">
					<el-switch class="myFormItem-switch" v-model="form.status" active-value="1" inactive-value="0" />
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

<script setup name="applet">
	import {
		onMounted,
		ref
	} from "vue";
	import {
		listApplet,
		getApplet,
		delApplet,
		addApplet,
		updateApplet,
		updateStatus,
		getAppletModelMes,
		listAllByRedis
	} from "@/api/app/applet";
	import {
		initFileForm
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const {
		app_open_close
	} = proxy.useDict('app_open_close');

	const encryptionMes = ref({
		list: [{
			label: "密钥",
			value: "1"
		}, {
			label: "证书",
			value: "2"
		}],
		map: {
			"1": "密钥",
			"2": "证书"
		}
	})

	const appletList = ref([]);
	const open = ref(false);
	const loading = ref(true);
	const showSearch = ref(true);
	const ids = ref([]);
	const single = ref(true);
	const multiple = ref(true);
	const total = ref(0);
	const title = ref("");
	const formFile = ref({
		appCertPathFile: null,
		alipayCertPathFile: null,
		alipayRootCertPathFile: null,
	});

	const appletMes = ref({
		list: [],
		nameMap: {},
		labelMap: {}
	})

	const data = reactive({
		form: {},
		queryParams: {
			pageNum: 1,
			pageSize: 10,
			appId: null,
			name: null,
			modelType: null,
			ad1Status: null,
			ad2Status: null,
			ad3Status: null,
			ad4Status: null,
			ad5Status: null,
			ad6Status: null,
			status: null,
		},
		rules: {
			appId: [{
				required: true,
				message: "appId不能为空",
				trigger: "blur"
			}],
			modelType: [{
				required: true,
				message: "小程序模板不能为空",
				trigger: "blur"
			}],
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
			alipayPublicKey: [{
				required: true,
				message: "支付宝公钥不能为空",
				trigger: "change"
			}],
			privateKey: [{
				required: true,
				message: "应用私钥不能为空",
				trigger: "change"
			}],
			encryption: [{
				required: true,
				message: "加密方式不能为空",
				trigger: "change"
			}],
			alipayRootCertPath: [{
				required: true,
				message: "支付宝根证书不能为空",
				trigger: "change"
			}],
			alipayCertPath: [{
				required: true,
				message: "支付宝公钥不能为空",
				trigger: "change"
			}],
			appCertPath: [{
				required: true,
				message: "应用公钥不能为空",
				trigger: "change"
			}],
		}
	});

	const {
		queryParams,
		form,
		rules
	} = toRefs(data);

	const appletModelMes = ref({
		list: [],
		nameMap: {},
	})

	watch(() => open, (n, o) => {
		console.log(1)
		formFile.value = {}
	}, {
		deep: true
	})

	onMounted(() => {
		init();
		initAppletMes()
	})

	async function initAppletMes() {
		appletMes.value = await listAllByRedis()
	}

	async function init() {
		let getAppletModelMesRes = await getAppletModelMes()
		appletModelMes.value = getAppletModelMesRes.data
		getList();
	}

	/** 查询小程序管理列表 */
	function getList() {
		loading.value = true;
		listApplet(queryParams.value).then(response => {
			appletList.value = response.rows;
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
			name: null,
			encryption: "1",
			alipayPublicKey: null,
			privateKey: null,
			publicKey: null,
			appCertPath: null,
			alipayCertPath: null,
			alipayRootCertPath: null,
			aes: null,
			ad1SpaceCode: null,
			ad1Status: "0",
			ad2SpaceCode: null,
			ad2Status: "0",
			ad3SpaceCode: null,
			ad3Status: "0",
			ad4SpaceCode: null,
			ad4Status: "0",
			ad5SpaceCode: null,
			ad5Status: "0",
			ad5NotTaskCategoryList: [],
			ad6SpaceCode: null,
			ad6Status: "0",
			doNotRepeatTasksStatus: "0",
			personalizationStatus: "0",
			backImg: null,
			buttonImg: null,
			designatedPayment: null,
			remark: null,
			status: "0",
			delFlag: null,
			createBy: null,
			createTime: null,
			updateBy: null,
			updateTime: null,
		};
		proxy.resetForm("appletRef");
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
		title.value = "添加小程序管理";
	}

	/** 修改按钮操作 */
	function handleUpdate(row) {
		reset();
		const _id = row.id || ids.value
		getApplet(_id).then(response => {
			form.value = response.data;
			open.value = true;
			title.value = "修改小程序管理";
		});
	}

	/** 提交按钮 */
	function submitForm() {
		console.log(form.value)
		proxy.$refs["appletRef"].validate(valid => {
			if (valid) {
				let formData = initFileForm(form.value, formFile.value);
				if (form.value.id != null) {
					updateApplet(formData).then(response => {
						proxy.$modal.msgSuccess("修改成功");
						open.value = false;
						getList();
						initAppletMes()
					});
				} else {
					addApplet(formData).then(response => {
						proxy.$modal.msgSuccess("新增成功");
						open.value = false;
						getList();
						initAppletMes()
					});
				}
			}
		});
	}

	/** 删除按钮操作 */
	function handleDelete(row) {
		const _ids = row.id || ids.value;
		proxy.$modal.confirm('是否确认删除appId为"' + _ids + '"的数据项？').then(function() {
			return delApplet(_ids);
		}).then(() => {
			getList();
			proxy.$modal.msgSuccess("删除成功");
		}).catch(() => {});
	}

	/** 导出按钮操作 */
	function handleExport() {
		proxy.download('app/applet/export', {
			...queryParams.value
		}, `applet_${new Date().getTime()}.xlsx`)
	}

	async function toUpdateStatus(row, type) {
		loading.value = true;
		let status;
		switch (type) {
			case 1:
				status = row.ad1Status;
				break;
			case 2:
				status = row.ad2Status;
				break;
			case 3:
				status = row.ad3Status;
				break;
			case 4:
				status = row.ad4Status;
				break;
			case 5:
				status = row.ad5Status;
				break;
			case 6:
				status = row.ad6Status;
				break;
			case 0:
			default:
				status = row.status;
				type = "0";
				break;
		}
		try {
			await updateStatus({
				id: row.id,
				status: status,
				type: type
			})
			proxy.$modal.msgSuccess("操作成功");
		} catch {
			if (status == "1") {
				status = "0"
			} else {
				status = "1"
			}
			switch (type) {
				case 1:
					row.ad1Status = status;
					break;
				case 2:
					row.ad2Status = status;
					break;
				case 3:
					row.ad3Status = status;
					break;
				case 4:
					row.ad4Status = status;
					break;
				case 5:
					row.ad5Status = status;
					break;
				case 6:
					row.ad6Status = status;
					break;
				case 0:
				default:
					row.status = status;
					break;
			}

		} finally {
			loading.value = false;
		}
	}


	function updateImg(e) {
		let type = e.type
		let file = e.file;
		form.value[type] = "1";
		formFile.value[type + 'File'] = file.raw;
	}
</script>

<style>
	.myFormItem {
		/* margin-bottom: 0; */
	}

	.myFormItem .el-form-item__content {
		flex-wrap: nowrap;
	}

	.myFormItem .myFormItem-switch {
		margin-left: 10px;
	}
</style>