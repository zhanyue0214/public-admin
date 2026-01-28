<template>
	<view class="listNull">
		<view class="pageMain-null" :style="'padding-top: '+props.paddingTop+'rpx;'">
			<view class="pageMain-null-icon iconfont" :class="icon" :style="'font-size: '+props.iconSize+'rpx;'">

			</view>
			<view class="pageMain-null-text">
				{{text}}
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	const props = withDefaults(defineProps<{
		text ?: string
		icon ?: string
		paddingTop ?: number | string
		iconSize ?: number | string
	}>(), {
		text: "暂无数据",
		icon: "icon-ziyuan",
		paddingTop: 150,
		iconSize: 250
	})
</script>

<style lang="less" scoped>
	.listNull {

		.pageMain-null {
			display: flex;
			flex-direction: column;
			align-items: center;
			justify-content: center;
			color: var(--colorText3);

			.pageMain-null-icon {}

			.pageMain-null-text {
				margin-top: var(--padding2);
			}
		}
	}
</style>