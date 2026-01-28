<template>
	<view class="my">
		<view class="my-single my-header">
			<myHeader :userMes="userMes" @initUserMes="initUserMes" />
		</view>
		<view class="my-single ">
			<indexMoney :userMes="userMes" />
		</view>
		<view class="my-single my-money">
			<myWithdraw :userMes="userMes"
				:withdrawalInstructions="isNotNull(pageMes)?pageMes.withdrawalInstructions:null" />
		</view>
		<view class="my-single my-version">
			v{{MY_VERSION}}
		</view>
	</view>
</template>

<script setup lang="ts">
	import myHeader from "@/components/my/myHeader.vue"
	import indexMoney from "@/components/my/indexMoney.vue"
	import myWithdraw from "@/components/my/myWithdraw.vue"
	import { onShow } from "@dcloudio/uni-app"
	import { MY_VERSION } from "@/config"
	import { getUserMesAndFlushBalance } from "@/api/user"
	import { onMounted, ref } from "vue"
	import { userMesType } from "@/entities/user"
	import { isNotNull, isNull, showToast, todayCompleteGameTasksCountAdd } from "@/api/public"
	import { getPageMes } from "@/api/app"
	import { pageMesType } from "@/entities/app"
	import { getTodayCompleteGameTasks } from "@/api/userBalanceLog";

	const userMes = ref<userMesType>({})
	let pageMes = ref<pageMesType>({})

	// 待审核数量
	const numberOfPendingAudits = ref(null)
	const todayCompleteGameTasks = ref(0)

	onMounted(async () => {
		pageMes.value = await getPageMes()
	})

	onShow(async () => {
		initUserMes()
	})

	const initUserMes = async () => {
		try {
			userMes.value = await getUserMesAndFlushBalance()
			if (isNull(userMes.value.id)) {
				showToast("登录失败", null, true)
				uni.switchTab({
					url: "/pages/index/index"
				})
			}
		} catch (e) {
			console.log("登录失败")
		}
	}
</script>

<style lang="less">
	.my {
		--color1: var(--color2);
		padding: var(--padding);

		.my-single {
			margin-bottom: var(--padding2);
		}

		.my-version {
			display: flex;
			justify-content: flex-end;
			font-size: var(--fontSizeM);
			color: var(--colorText4);
		}

		.my-single:last-child {
			margin-bottom: 0;
		}
	}
</style>