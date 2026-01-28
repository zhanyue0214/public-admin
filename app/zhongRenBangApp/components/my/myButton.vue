<template>
	<view class="myButton">
		<view class="myButton-single myButton-single-type1" @click="toClick(1)">
			<view class="myButton-single-icon-left iconfont icon-jiedan">
			</view>
			<view class="myButton-single-text">
				我的接单
			</view>
			<view class="myButton-single-icon-right iconfont icon-xiala">
			</view>
		</view>
		<view v-if="userMes.vipStatus == '1'" class="myButton-single myButton-single-type2" @click="toClick(2)">
			<view class="myButton-single-icon-left iconfont icon-fabu">
			</view>
			<view class="myButton-single-text">
				我的发布
			</view>
			<view class="myButton-single-icon-right iconfont icon-xiala">
			</view>
			<view class="myButton-single-num" v-if="isNotNull(numberOfPendingAudits) && numberOfPendingAudits!= '0'">
				{{numberOfPendingAudits}}
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { isNotNull, showToast } from '@/api/public';
	import { userMesType } from '@/entities/user';

	const props = withDefaults(defineProps<{
		userMes : userMesType
		numberOfPendingAudits ?: string | number
	}>(), {
		userMes: () => ({
			userName: null,
			vipStatus: null
		}),
		numberOfPendingAudits: null
	})

	function toClick(type : number) {
		if (type == 1) {
			uni.navigateTo({
				url: "/pages/taskReceive/taskReceive"
			})
		} else {
			if (props.userMes.vipStatus) {
				uni.navigateTo({
					url: "/pages/taskRelease/taskRelease"
				})
			} else {
				showToast("您暂无该功能")
			}
		}
	}
</script>

<style lang="less">
	.myButton {
		display: grid;
		grid-template-columns: repeat(2, 1fr);

		.myButton-single {
			padding: var(--padding);
			border-radius: var(--borderRadius);
			display: flex;
			align-items: center;
			justify-content: space-between;
			font-size: var(--fontSize3);
			border: 2rpx solid var(--color1);
			position: relative;

			.myButton-single-icon-left {
				font-size: var(--fontSize4);
				font-weight: bold;
			}

			.myButton-single-text {
				font-weight: bold;
			}
		}

		.myButton-single:first-child {
			margin-right: var(--padding);
		}

		.myButton-single-num {
			--numSize: 50rpx;
			position: absolute;
			right: calc(var(--numSize) * -0.3);
			top: calc(var(--numSize) * -0.3);
			z-index: 3;
			background-color: var(--color3);
			color: var(--colorText1);
			font-size: calc(var(--numSize) * 0.4);
			height: var(--numSize);
			width: var(--numSize);
			display: flex;
			align-items: center;
			justify-content: center;
			border-radius: var(--numSize);
		}

		.myButton-single-type1 {
			background-color: var(--color1);
			color: var(--colorText1);
		}

		.myButton-single-type2 {
			color: var(--color1);
		}

	}
</style>