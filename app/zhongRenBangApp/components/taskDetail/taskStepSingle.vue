<template>
	<view class="taskStepSingle">
		<view class="taskStepSingle-index">
			{{index}}
		</view>
		<view class="taskStepSingle-mes">
			<view class="taskStepSingle-mes-instructions">
				{{text}}
			</view>
			<slot name="content"></slot>
		</view>
	</view>
</template>

<script lang="ts" setup>
	const props = withDefaults(defineProps<{
		index : number,
		text : string
	}>(), {

	})
</script>

<style lang="less" scoped>
	.taskStepSingle {
		--color1: var(--color3);
		display: flex;
		align-items: flex-start;

		.taskStepSingle-index {
			--fontSize: 40rpx;
			display: flex;
			align-items: center;
			justify-content: center;
			background-color: var(--color1);
			color: var(--colorText1);
			border-radius: 100rpx;
			font-weight: bold;
			height: var(--fontSize);
			width: var(--fontSize);
			font-size: calc(var(--fontSize) * 0.7);

		}

		.taskStepSingle-mes {
			flex: 1;
			margin-left: var(--padding2);


			.taskStepSingle-mes-instructions {
				max-width: 100%;
				white-space: normal;
				/* 允许文本换行 */
				word-wrap: break-word;
				/* 或者 overflow-wrap: break-word; */
				word-break: break-word;
				/* 在需要时拆分单词 */
			}

		}
	}
</style>