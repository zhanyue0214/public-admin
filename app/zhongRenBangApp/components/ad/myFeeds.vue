<template>
	<!-- 信息流广告 -->
	<view class="myFeeds" v-if="isNotNull(adKey)">
		<!-- 旧版：https://opendocs.alipay.com/admedia/0f41ky -->
		<!-- #ifdef MP-ALIPAY -->
		<feeds :spaceCode="adKey" @RenderSuccess="onRenderSuccess" @RenderFail="onRenderFail">
		</feeds>
		<!-- #endif -->

		<!-- 新版，但是没展示出来：https://opendocs.alipay.com/mini/0hyzqb?pathHash=02d7d5bb -->
		<!-- <ad-feeds v-if="supportAdFeeds" :space-code="adKey" @RenderSuccess="onRenderSuccess" @RenderFail="onRenderFail">
		</ad-feeds> -->
	</view>
</template>

<script lang="ts" setup>
	import { onMounted, ref } from 'vue';
	import { isNotNull } from '@/api/public';
	import { getAdMes } from "@/api/app"

	let adKey = ref(null)
	// let supportAdFeeds = ref(null)

	onMounted(async () => {
		// #ifdef MP-ALIPAY
		let adMes = await getAdMes()
		// supportAdFeeds.value = my.canIUse("ad-feeds")
		adKey.value = adMes.ad2SpaceCode
		// #endif
	})

	const onRenderSuccess = (e : any) => {
		console.log(e)
	}

	const onRenderFail = (e : any) => {
		console.log(e)
	}
</script>

<style lang="less" scoped>
</style>