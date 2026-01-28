<template>
	<div class="app-container">
		<el-form v-loading="loading" ref="formRef" :model="form" :rules="rules" label-width="auto">
			<el-divider content-position="left">
				广告佣金管理
				<el-text class="mx-1" type="danger">(按钮关闭则为不发放奖励,开启则为发放指定奖励,单位:元)</el-text>
			</el-divider>
			<!-- <el-form-item label="图文广告" prop="ad1Status">
				<el-switch v-model="form.ad1Status" />
			</el-form-item>
			<el-form-item label="广告佣金" prop="ad1Commission" v-if="form.ad1Status">
				<el-input-number v-model="form.ad1Commission" :min="0" :max="10" :precision="2" :step="0.01"
					placeholder="请输入佣金" controls-position="right" />
				<el-text class="mx-1" type="primary">元</el-text>
			</el-form-item> -->
			<!-- <el-form-item label="信息流广告" prop="ad2Status">
				<el-switch v-model="form.ad2Status" />
			</el-form-item>
			<el-form-item label="广告佣金" prop="ad2Commission" v-if="form.ad2Status">
				<el-input-number v-model="form.ad2Commission" :min="0" :max="10" :precision="2" :step="0.01"
					placeholder="请输入佣金" controls-position="right" />
				<el-text class="mx-1" type="primary">元</el-text>
			</el-form-item>
			<el-form-item label="全屏广告" prop="ad3Status">
				<el-switch v-model="form.ad3Status" />
			</el-form-item>
			<el-form-item label="广告佣金" prop="ad3Commission" v-if="form.ad3Status">
				<el-input-number v-model="form.ad3Commission" :min="0" :max="10" :precision="2" :step="0.01"
					placeholder="请输入佣金" controls-position="right" />
				<el-text class="mx-1" type="primary">元</el-text>
			</el-form-item>
			<el-form-item label="激励广告" prop="ad4Status">
				<el-switch v-model="form.ad4Status" />
			</el-form-item>
			<el-form-item label="广告佣金" prop="ad4Commission" v-if="form.ad4Status">
				<el-input-number v-model="form.ad4Commission" :min="0" :max="10" :precision="2" :step="0.01"
					placeholder="请输入佣金" controls-position="right" />
				<el-text class="mx-1" type="primary">元</el-text>
			</el-form-item> -->
			<!-- <el-form-item label="任务广告" prop="ad5Status">
				<el-switch v-model="form.ad5Status" />
			</el-form-item> -->
			<el-form-item label="广告佣金" prop="ad5Commission">
				<el-input-number v-model="form.ad5Commission" :min="0.01" :max="10" :precision="2" :step="0.01"
					placeholder="请输入任务广告佣金" controls-position="right" />
				<el-text class="mx-1" type="primary">元</el-text>
			</el-form-item>
			<!-- <el-form-item label="插屏广告" prop="ad6Status">
				<el-switch v-model="form.ad6Status" />
			</el-form-item>
			<el-form-item label="广告佣金" prop="ad6Commission" v-if="form.ad6Status">
				<el-input-number v-model="form.ad6Commission" :min="0" :max="10" :precision="2" :step="0.01"
					placeholder="请输入佣金" controls-position="right" />
				<el-text class="mx-1" type="primary">元</el-text>
			</el-form-item> -->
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
		getMes,
		updateMes
	} from "@/api/app/taskRewardConfig";

	const {
		proxy
	} = getCurrentInstance();

	const loading = ref(true);
	const form = ref({
		ad1Status: false,
		ad1Commission: 0,
		ad2Status: false,
		ad2Commission: 0,
		ad3Status: false,
		ad3Commission: 0,
		ad4Status: false,
		ad4Commission: 0,
		ad5Status: false,
		ad5Commission: 0,
		ad6Status: false,
		ad6Commission: 0,
	})
	const rules = ref({
		ad1Commission: [{
			required: true,
			message: "金额不能为空",
			trigger: "blur"
		}],
		ad2Commission: [{
			required: true,
			message: "金额不能为空",
			trigger: "blur"
		}],
		ad3Commission: [{
			required: true,
			message: "金额不能为空",
			trigger: "blur"
		}],
		ad4Commission: [{
			required: true,
			message: "金额不能为空",
			trigger: "blur"
		}],
		ad5Commission: [{
			required: true,
			message: "金额不能为空",
			trigger: "blur"
		}],
		ad6Commission: [{
			required: true,
			message: "金额不能为空",
			trigger: "blur"
		}]
	})

	async function init() {
		loading.value = true
		const res = await getMes()
		loading.value = false
		form.value = res.data
	}

	/** 提交按钮 */
	function submitForm() {
		proxy.$refs["formRef"].validate(valid => {
			if (valid) {
				loading.value = true
				updateMes(form.value).then(response => {
					proxy.$modal.msgSuccess("修改成功");
				});
				loading.value = false
			}
		});
	}

	init();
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