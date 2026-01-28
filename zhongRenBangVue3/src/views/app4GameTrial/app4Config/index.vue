<template>
	<div class="app-container">
		<el-form v-loading="loading" ref="formRef" :model="form" :rules="rules" label-width="auto">
			<el-divider content-position="left">安卓(android)</el-divider>
			<el-form-item label="渠道id" prop="androidAppid">
				<el-input v-model="form.androidAppid" placeholder="请输入appid" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="appsecret" prop="androidAppsecret">
				<el-input v-model="form.androidAppsecret" placeholder="请输入appsecret" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="服务端Key" prop="androidServiceKey">
				<el-input v-model="form.androidServiceKey" placeholder="请输入服务端Key" maxlength="200" show-word-limit />
			</el-form-item>
			<el-divider content-position="left">苹果(ios)</el-divider>
			<el-form-item label="渠道id" prop="iosAppid">
				<el-input v-model="form.iosAppid" placeholder="请输入appid" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="appsecret" prop="iosAppsecret">
				<el-input v-model="form.iosAppsecret" placeholder="请输入appsecret" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="服务端Key" prop="iosServiceKey">
				<el-input v-model="form.iosServiceKey" placeholder="请输入服务端Key" maxlength="200" show-word-limit />
			</el-form-item>
			<!-- <el-form-item label="任务按钮文字" prop="buttonText">
				<el-input v-model="form.buttonText" placeholder="请输入任务按钮文字" maxlength="10" show-word-limit />
			</el-form-item>
			<el-form-item label="任务佣金" prop="commission">
				<el-input-number v-model="form.commission" :min="0.01" :max="100" :precision="2" :step="0.01"
					placeholder="请输入佣金" controls-position="right" />
				<el-text class="mx-1" type="primary">元</el-text>
			</el-form-item> -->
			<el-divider content-position="left">接口地址</el-divider>
			<el-form-item label="获取广告列表" prop="tryApiListUrl">
				<el-input v-model="form.tryApiListUrl" placeholder="请输入获取广告列表" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="我参与的广告列表" prop="myActionAdListUrl">
				<el-input v-model="form.myActionAdListUrl" placeholder="请输入我参与的广告列表" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="广告详情" prop="tryApiAdInfoUrl">
				<el-input v-model="form.tryApiAdInfoUrl" placeholder="请输入广告详情" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="获取用户点击" prop="tryApiAdClickUrl">
				<el-input v-model="form.tryApiAdClickUrl" placeholder="请输入用户点击-下载APP" maxlength="200" show-word-limit />
			</el-form-item>
			<el-divider content-position="left">其他</el-divider>
			<el-form-item label="客服微信号" prop="serviceWeChat">
				<el-input v-model="form.serviceWeChat" placeholder="请输入客服微信号" maxlength="200" show-word-limit />
			</el-form-item>
			<el-form-item label="实名审核" prop="realNameVerification">
				<el-switch active-value="1" inactive-value="0" v-model="form.realNameVerification" />
			</el-form-item>
			<el-form-item label="提现说明" prop="withdrawalInstructions">
				<el-input v-model="form.withdrawalInstructions" autosize type="textarea" placeholder="请输入提现说明"
					maxlength="2000" />
			</el-form-item>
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
	} from "@/api/app4GameTrial/app4Config";

	const {
		proxy
	} = getCurrentInstance();

	const loading = ref(true);
	const form = ref({
		appid: null,
		appsecret: null,
		serviceKey: null,
		tryApiListUrl: null
	})
	const rules = ref({
		appid: [{
			required: true,
			message: "渠道id不能为空",
			trigger: "blur"
		}],
		appsecret: [{
			required: true,
			message: "appsecret不能为空",
			trigger: "blur"
		}],
		serviceKey: [{
			required: true,
			message: "服务端Key不能为空",
			trigger: "blur"
		}],
		tryApiListUrl: [{
			required: true,
			message: "获取广告列表地址不能为空",
			trigger: "blur"
		}],
		commission: [{
			required: true,
			message: "任务佣金不能为空",
			trigger: "blur"
		}],
	})

	async function init() {
		loading.value = true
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