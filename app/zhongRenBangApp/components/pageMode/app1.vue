<template>
	<view class="">
		<indexHeader :list="pageMes.carouselChartList" />
		<view class="content">
			<view class="content-single">
				<indexMoney :userMes="userMes" />
			</view>
			<myAd />
			<view class="content-single content-single-task">
				<indexTask />
			</view>
		</view>
		<myFeeds />
	</view>
</template>

<script setup lang="ts">
	import { onLoad, onShow } from "@dcloudio/uni-app"
	import indexHeader from "@/components/index/indexHeader.vue"
	import indexMoney from "@/components/index/indexMoney.vue"
	import indexTask from "@/components/index/indexTask.vue"
	import myAd from "@/components/ad/myAd.vue"
	import myFeeds from "@/components/ad/myFeeds.vue"
	import { createInterstitialAd, createRewardedAd } from "@/api/ad"
	import { getPageMes } from "@/api/app"
	import { getUserMesAndFlushBalance } from "@/api/user"
	import {
		useUserStore
	} from '@/stores/user'
	import {
		useOtherStore
	} from '@/stores/other'
	import {
		onMounted,
		ref
	} from 'vue';
	import { pageMesType } from "@/entities/app"
	import { userMesType } from "@/entities/user"

	let interstitialAd = null;
	const userStore = useUserStore()
	const indexTaskRef = ref()
	let userMes = ref<userMesType>({})
	let pageMes = ref<pageMesType>({
		money: {
			balance: "0",
			cumulativeReturn: "0"
		},
		config: {
			modelType: null,
			adMes: {

			}
		},
		carouselChartList: []
	})


	async function load() {
		pageMes.value = await getPageMes()
	}

	async function show() {
		userMes.value = await getUserMesAndFlushBalance()
		let pageMes = await getPageMes()
		const otherStore = useOtherStore();
		if (otherStore.indexShowAdMes.show) {
			let ad3SpaceCode = pageMes.config.adMes.ad3SpaceCode
			if (otherStore.indexShowAdMes.count == 0) {
				// 首次进入,展示多个广告
				// console.log("首次进入")
				createInterstitialAd(ad3SpaceCode, showAd2)
			} else {
				// 非首次进入，展示单个广告
				// console.log("非首次进入")
				// 全屏广告
				createInterstitialAd(ad3SpaceCode)
			}
			otherStore.indexShowAdMesHidden()
		}
	}

	// 插屏广告
	const showAd2 = () => {
		createInterstitialAd(pageMes.value.config.adMes.ad6SpaceCode, showAd3)
	}

	// 激励广告
	const showAd3 = () => {
		createRewardedAd(pageMes.value.config.adMes.ad4SpaceCode)
	}

	defineExpose({ load, show })
</script>

<style lang="less" scoped>
	@import url("@/static/css/index.css");

	.content {
		.content-single {
			margin-bottom: var(--padding6);
		}

		.content-single:last-child {
			margin-bottom: 0;
		}

		.content-single-task {
			margin-top: var(--padding6);
			// min-height: 100rpx;
		}
	}
</style>