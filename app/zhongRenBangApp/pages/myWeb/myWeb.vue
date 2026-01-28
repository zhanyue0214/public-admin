<template>
	<view>
		<web-view :src="webSrc"></web-view>
	</view>
</template>

<script setup lang="ts">
	import { onLoad } from "@dcloudio/uni-app"
	import { ref } from "vue";

	const webSrc = ref(null)
	onLoad((e) => {
		webSrc.value = e.url
	})
</script>

<style>

</style>