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
			<el-form-item label=" ">
				<el-text class="mx-1" type="info">用户完成第几个任务时，如：5、10、20、30、50等不同任务数时（多个用中文、隔开），为空表示不触发该事件</el-text>
			</el-form-item>
			<el-form-item label="任务完成弹窗" prop="showAdIndex" class="myFormItem">
				<el-input v-model="form.showAdIndex" placeholder="请输入任务完成弹窗" maxlength="250" show-word-limit />
			</el-form-item>
			<el-form-item label="背景图片" prop="backImg" class="myFormItem">
				<image-upload2 v-model="form.backImg" :open="!loading" fileName="backImg" suggestedImageSize="1000*1800（默认拉伸至满屏）"
					@updateImg="updateImg($event, 'backImg')" />
			</el-form-item>
			<el-form-item label="按钮图片" prop="buttonImg" class="myFormItem">
				<image-upload2 v-model="form.buttonImg" :open="!loading" fileName="buttonImg" suggestedImageSize="830*240（高度固定，左右根据图片自动拉伸，建议长方形）"
					@updateImg="updateImg($event, 'buttonImg')" />
			</el-form-item>
			<el-form-item label="弹窗任务背景" prop="taskImg" class="myFormItem">
				<image-upload2 v-model="form.taskImg" :open="!loading" fileName="taskImg" suggestedImageSize="700*800（建议图片左右与上留点空）"
					@updateImg="updateImg($event, 'taskImg')" />
			</el-form-item>
			<el-form-item label="弹窗任务按钮" prop="taskButtonImg" class="myFormItem">
				<image-upload2 v-model="form.taskButtonImg" :open="!loading" fileName="taskButtonImg" suggestedImageSize="1000*200（高度固定，左右根据图片自动拉伸，建议长方形）"
					@updateImg="updateImg($event, 'taskButtonImg')" />
			</el-form-item>
			<el-form-item label="实名审核" prop="realNameVerification">
				<el-switch active-value="1" inactive-value="0" v-model="form.realNameVerification" />
			</el-form-item>
			<el-form-item label="提现说明" prop="withdrawalInstructions">
				<el-input v-model="form.withdrawalInstructions" autosize type="textarea" placeholder="请输入提现说明"
					maxlength="2000" />
			</el-form-item>
			<el-form-item label=" ">
				<el-text class="mx-1" type="info">如需换行直接回车接着写即可</el-text>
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
	} from "@/api/app2/config";
	import {
		listAllCertificate
	} from "@/api/app/applet"
	import {
		initFileForm
	} from "@/api/app/public"

	const {
		proxy
	} = getCurrentInstance();
	const backUrlEdit = ref(false)

	const loading = ref(true);
	const form = ref({
		backUrl: null,
		backImg: null,
		buttonImg: null,
		taskImg: null,
		showAdIndex: null,
		realNameVerification: null
	})
	const formFile = ref({});
	const rules = ref({
		backUrl: [{
			required: true,
			message: "后台地址不能为空",
			trigger: "blur"
		}],
	})

	async function init() {
		loading.value = true
		const res = await getConfig()
		formFile.value = {}
		form.value = res.data
		loading.value = false
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["formRef"].validate(valid => {
			if (valid) {
				let formData = initFileForm(form.value, formFile.value);
				loading.value = true
				updateConfig(formData).then(response => {
					proxy.$modal.msgSuccess("修改成功");
					init()
				});
				loading.value = false
			}
		});
	}

	const updateImg = (e, s) => {
		let key = s + 'File'
		let file = e.file;
		formFile.value[key] = file.raw;
		form.value[s] = file.raw;
	}

	init();
</script>