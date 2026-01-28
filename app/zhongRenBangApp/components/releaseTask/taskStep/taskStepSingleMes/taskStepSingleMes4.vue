<template>
	<!-- 复制数据 -->
	<view class="taskStepSingleMes-header-mes-main-copyMes">
		<view class="taskStepSingleMes-header-mes-main-copyMes-left">
			{{props.mes.text}}
		</view>
		<view class="taskStepSingleMes-header-mes-main-copyMes-right" @click="copyText">
			复制数据
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { computed } from 'vue';
	import { isNotNull } from '@/api/public';
	import { taskStepAddType } from '@/entities/userTask';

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

	const emit = defineEmits(['copyText'])

	function copyText() {
		emit('copyText')
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");
	@import url("@/static/css/taskStepSingleMes.css");

	.taskStepSingleMes-header-mes-main-copyMes {
		display: flex;
		align-items: center;
		justify-content: space-between;

		.taskStepSingleMes-header-mes-main-copyMes-left {
			background-color: var(--colorBg);
			flex: 1;
			margin-right: var(--padding);
			overflow: hidden;
			text-overflow: ellipsis;
			white-space: nowrap;
			padding: var(--padding1);
		}

		.taskStepSingleMes-header-mes-main-copyMes-right {
			background-color: var(--color1);
			color: var(--colorText1);
			padding: var(--padding1) var(--padding);
		}
	}
</style>