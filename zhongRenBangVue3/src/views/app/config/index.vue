<template>
	<div class="app-container">
		<el-form v-loading="loading" ref="formRef" :model="form" :rules="rules" label-width="auto">
			<el-form-item label=" ">
				<el-text class="mx-1" type="info">为了防止误改地址，如果需要改后台地址请先点击输入栏右侧开关;</el-text>
				<el-text class="mx-1" type="danger">注：请以"http"或"https"开头</el-text>
			</el-form-item>
			<el-form-item label="后台地址" prop="backUrl" class="myFormItem">
				<el-input v-model="form.backUrl" placeholder="请输入后台地址（用户端展示图片前缀地址）" maxlength="250" show-word-limit
					:disabled="!backUrlEdit" />
				<el-switch v-model="backUrlEdit" />
			</el-form-item>
			<el-form-item label="客服微信号" prop="serviceWeChat">
				<el-input v-model="form.serviceWeChat" placeholder="请输入客服微信号" maxlength="100" show-word-limit />
			</el-form-item>
			<el-form-item label="提现需审核最小金额" prop="withdrawalReviewAmount">
				<el-input-number v-model="form.withdrawalReviewAmount" :precision="2" :step="0.01" :min="0"
					:max="999999" controls-position="right">
				</el-input-number>
			</el-form-item>
			<el-form-item label="发布任务是否需审核" prop="userTaskReviewStatus">
				<el-switch active-value="1" inactive-value="0" v-model="form.userTaskReviewStatus" />
			</el-form-item>
			<el-divider content-position="left">支付宝打款配置</el-divider>
			<el-form-item label="支付宝打款状态" prop="alipayFundTransUniTransferStatus">
				<el-switch active-value="1" inactive-value="0" v-model="form.alipayFundTransUniTransferStatus" />
			</el-form-item>
			<template v-if="form.alipayFundTransUniTransferStatus == '1'">
				<el-form-item label="支付宝打款小程序" prop="alipayFundTransUniTransferAppletId">
					<el-select v-model="form.alipayFundTransUniTransferAppletId" placeholder="请选择关联的小程序" clearable
						style="width: 190px" filterable>
						<el-option v-for="dict in appletList" :key="dict.value" :label="dict.label"
							:value="dict.value" />
					</el-select>
				</el-form-item>
				<el-form-item label="支付宝打款标题" prop="alipayFundTransUniTransferOrderTitle">
					<el-input v-model="form.alipayFundTransUniTransferOrderTitle" placeholder="请输入支付宝打款标题" maxlength="100"
						show-word-limit />
				</el-form-item>
				<el-form-item label="支付宝打款备注" prop="alipayFundTransUniTransferRemark">
					<el-input v-model="form.alipayFundTransUniTransferRemark" placeholder="请输入支付宝打款备注" maxlength="100"
						show-word-limit />
				</el-form-item>
			</template>
			<div slot="footer" class="dialog-footer">
				<el-button type="primary" @click="submitForm">确 定</el-button>
			</div>
		</el-form>
	</div>
</template>

<script setup name="Config">
	import {
		ref
	} from "vue";
	import {
		getConfig,
		updateConfig
	} from "@/api/app/config";
	import {
		listAllCertificate
	} from "@/api/app/applet"

	const {
		proxy
	} = getCurrentInstance();
	const backUrlEdit = ref(false)

	const loading = ref(true);
	const form = ref({
		backUrl: null,
		serviceWeChat: null,
		withdrawalReviewAmount: 0
	})
	const rules = ref({
		name: [{
			required: true,
			message: "名称不能为空",
			trigger: "blur"
		}],
		alipayFundTransUniTransferAppletId: [{
			required: true,
			message: "支付宝打款小程序不能为空",
			trigger: "change"
		}],
		alipayFundTransUniTransferOrderTitle: [{
			required: true,
			message: "支付宝打款标题不能为空",
			trigger: "blur"
		}],
	})
	const appletList = ref([])

	async function init() {
		loading.value = true
		let appletListRes = await listAllCertificate()
		appletList.value = appletListRes.data
		console.log(appletListRes)
		const res = await getConfig()
		loading.value = false
		form.value = res.data
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["formRef"].validate(valid => {
			if (valid) {
				loading.value = true
				updateConfig(form.value).then(response => {
					proxy.$modal.msgSuccess("修改成功");
				});
				loading.value = false
			}
		});
	}

	init();
</script>