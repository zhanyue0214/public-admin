<template>
	<view class="indexMoney">
		<view class="indexMoney-single">
			<view class="indexMoney-single-title">
				当前余额
			</view>
			<view class="indexMoney-single-mes" @click="toMy">
				￥{{userMes.balance}}
			</view>
		</view>
		<view class="indexMoney-single">
			<view class="indexMoney-single-title">
				累计提现
			</view>
			<view class="indexMoney-single-mes" @click="toMy">
				￥{{userMes.accumulatedWithdrawal}}
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { userMesType } from "@/entities/user"

	const props = withDefaults(defineProps<{
		userMes : userMesType
	}>(), {
		userMes: () => ({
			balance: "0.00",
			accumulatedWithdrawal: "0.00"
		})
	})

	function toMy() {
		const pages = getCurrentPages();
		const currentPage = pages[pages.length - 1];
		const currentRoute = currentPage.route;
		if (currentRoute != "pages/my/my") {
			uni.switchTab({
				url: "/pages/my/my"
			})
		}
	}
</script>

<style lang="less" scoped>
	// @import url("@/static/css/index.css");

	.indexMoney {
		height: var(--heightMoney);
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: var(--padding1);
		border-radius: var(--borderRadius);
		background-color: var(--color6);

		.indexMoney-single {
			display: flex;
			flex-direction: column;
			align-items: flex-end;

			.indexMoney-single-title {
				font-size: var(--fontSizeM);
				margin-bottom: var(--padding1);
			}

			.indexMoney-single-mes {
				color: var(--color1);
				font-weight: 700;
				font-size: var(--fontSize3);
			}
		}
	}
</style>