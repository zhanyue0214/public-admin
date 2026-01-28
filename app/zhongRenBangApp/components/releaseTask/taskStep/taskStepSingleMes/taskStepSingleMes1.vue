<template>
	<view class="taskStepSingleMes-header-mes-main-1">
		<!-- 输入网址 -->
		<view @click="openUrl"
			class="taskStepSingleMes-header-mes-main-1-single taskStepSingleMes-header-mes-main-1-single1">
			打开链接
		</view>
		<view @click="copyText"
			class="taskStepSingleMes-header-mes-main-1-single taskStepSingleMes-header-mes-main-1-single2">
			复制链接
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { taskStepAddType } from '@/entities/userTask'

	const props = withDefaults(defineProps<{
		mes : taskStepAddType
	}>(), {
		mes: () => {
			return {
				id: null,
				type: null,
				instructions: null
			}
		}
	})

	const emit = defineEmits(['openUrl', 'copyText'])

	function openUrl() {
		emit('openUrl')
	}

	function copyText() {
		emit('copyText')
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");
	@import url("@/static/css/taskStepSingleMes.css");
</style>