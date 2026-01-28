<template>
	<view class="taskStep releaseTask-single-padding">
		<picker mode="selector" :range="mes.labelList" @change="pickerChange">
			<view class="releaseTask-single-header">
				<view class="releaseTask-single-header-title">
					添加步骤
				</view>
				<view class="iconfont icon-jia">

				</view>
			</view>
		</picker>
		<taskStepAddMes ref="addMesRef" @updateMes="updateMes" />
	</view>
</template>

<script lang="ts" setup>
	import taskStepAddMes from "@/components/releaseTask/taskStepAdd/taskStepAddMes.vue"
	import { onMounted, ref } from 'vue';
	import { getTaskStepMes } from '@/api/task';
	import { showToast } from "@/api/public";
	import { mapListLabelListType } from "@/entities/app";
	import { taskStepAddType, taskStepUpdateType } from "@/entities/userTask";

	const emit = defineEmits(['updateMes'])
	const addMesRef = ref()

	let mes = ref<mapListLabelListType>({
		list: [],
		labelList: [],
		map: {}
	})

	onMounted(() => {
		mes.value = getTaskStepMes()
	})

	function pickerChange(e : any) {
		let single = mes.value.list[e.detail.value]
		addMesRef.value.show(single.value);
	}

	function updateMes(e : taskStepUpdateType) {
		emit('updateMes', e)
	}

	function edit(e : taskStepAddType, indexNum : number) {
		addMesRef.value.edit({
			index: indexNum,
			form: { ...e }
		} as taskStepUpdateType)
	}

	defineExpose({ edit })
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");

	.releaseTask-single-header-title {
		display: flex;

		.releaseTask-single-header-title-remark {
			margin-left: var(--padding5);
			color: var(--colorText3);
		}
	}
</style>