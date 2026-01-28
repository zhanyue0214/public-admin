<template>
	<view>

	</view>
</template>

<script setup lang="ts">
	import {
		onLoad,
		onShow
	} from "@dcloudio/uni-app"
	import {
		AD_LINK
	} from "@/api/appConst";
	import {
		isNull,
		showToastAndNavigateBack
	} from "@/api/public";

	onLoad((e) => {
		init()
	})

	async function init() {
		let adLink = await uni.getStorageSync(AD_LINK)
		if (isNull(adLink)) {
			return showToastAndNavigateBack("参数丢失")
		}
		setTimeout(function () {
			openWebView(adLink)
		}, 500)
	}

	function openWebView(adLink : string) {
		let wv = plus.webview.create(adLink, "xw", {
			titleNView: {
				backgroundColor: "#0066CC",
				titleColor: '#000000',
				titleText: '闲玩',
				autoBackButton: true,
			}
		});

		wv.addEventListener("loaded", (function () {
			console.log("开始注入js");
			wv.appendJsFile('_www/hybrid/html/xianwan.js')
			console.log("注入js完成");
		}));

		wv.show();
		currentWebview.append(wv); //一定要append到当前的页面里！！！才能跟随当前页面一起做动画，一起关闭
	}
</script>

<style>

</style>