<template>
	<view class="myRule">
		<rich-text class="myText" :nodes="mes"></rich-text>
		
	</view>
</template>

<script setup lang="ts">
	import { onLoad } from "@dcloudio/uni-app"
	import { isNull, showToast } from "@/api/public";
	import { getAgreementByKey } from "@/api/app";
	import { ref } from "vue";

	const mes = ref(null)

	onLoad((e : any) => {
		let type = e.type
		if (isNull(type)) {
			showToast("参数丢失", null, true)
			setTimeout(function () {
				uni.navigateBack()
			}, 500)
		}
		init(type)
	})

	async function init(type : string) {
		let res = await getAgreementByKey(type)
		uni.setNavigationBarTitle({
			title: res.title
		})
		mes.value = res.mes
	}
</script>

<style lang="less" scoped>
	.myText {
		white-space: pre-line;
	}
</style>