<template>
	<!-- 收集信息 -->
	<view class="taskStepSingleMes-header-mes-main-collectInformation">
		<textarea class="taskStepSingleMes-header-mes-main-collectInformation-text" auto-height placeholder="请按要求输入内容"
			:value="mes.text" @input="textUpdate" :disabled="props.type!='3' && props.type!=3"></textarea>
	</view>
</template>

<script lang="ts" setup>
	import { computed } from 'vue';
	import { isNotNull } from '@/api/public';
	import { taskStepAddType } from '@/entities/userTask';

	const props = withDefaults(defineProps<{
		mes : taskStepAddType
		type : string | number
	}>(), {
		mes: () => {
			return {
				id: null,
				type: null,
				instructions: null
			}
		},
		type: null
	})

	const emit = defineEmits(['textUpdate'])

	function textUpdate(e : any) {
		emit('textUpdate', e.detail.value)
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");
	@import url("@/static/css/taskStepSingleMes.css");

	.taskStepSingleMes-header-mes-main-collectInformation {

		.taskStepSingleMes-header-mes-main-collectInformation-text {
			background-color: var(--colorBg);
			padding: var(--padding1);
		}
	}
</style>