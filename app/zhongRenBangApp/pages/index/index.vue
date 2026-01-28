<template>
	<view class="">
		<app1 v-if="modelType=='1' || modelType=='3'" ref="appRef" />
		<app2 v-if="modelType=='2'" ref="appRef" />
	</view>
</template>

<script setup lang="ts">
	import app1 from "@/components/pageMode/app1.vue"
	import app2 from "@/components/pageMode/app2.vue"
	import { onLoad, onShow } from "@dcloudio/uni-app"
	import { getModelType, getPageMes } from "@/api/app"
	import { ref } from 'vue';
	import { pageMesType } from "@/entities/app"
	import { isNull } from "@/api/public"
	const appRef = ref()
	const modelType = ref(null)

	onLoad(async () => {
		modelType.value = await getModelType()
		const setIntervalId = setInterval(function () {
			if (isNull(appRef.value)) {
				return
			}
			clearInterval(setIntervalId)
			appRef.value.load()
		}, 50)
	})

	onShow(async () => {
		const setIntervalId = setInterval(function () {
			if (isNull(appRef.value)) {
				return
			}
			clearInterval(setIntervalId)
			appRef.value.show()
		}, 50)
	})
</script>

<style lang="less" scoped>
</style>