<template>
	<!-- 图文广告:https://opendocs.alipay.com/admedia/0f408i?pathHash=06a94bf0 -->
	<view class="myAd" v-if="isNotNull(adKey)">
		<ad :unit-id="adKey" :onLoad="adOnLoad" :onError="adOnError" />
	</view>
</template>

<script lang="ts" setup>
	import { onMounted, ref } from 'vue';
	import { isNotNull } from '@/api/public';
	import { getAdMes } from "@/api/app"

	let adKey = ref(null)

	onMounted(async () => {
		// #ifdef MP-ALIPAY
		let adMes = await getAdMes()
		adKey.value = adMes.ad1SpaceCode
		// #endif
	})

	const adOnLoad = (e : any) => {
		console.log(e)
	}

	const adOnError = (e : any) => {
		console.log(e)
	}
</script>

<style lang="less" scoped>
	.myAd{
		width: 100%;
	}
</style>