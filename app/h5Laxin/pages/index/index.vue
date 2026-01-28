<template>
	<view class="">
		<view class="content" :style="'background-image: url('+pageMes.backImg+');'">
			<view class="content-button">
				<view class="content-button-single" @click="clickButton">
					{{isNotNull(buttonText)?buttonText:'立即申请'}}
				</view>
			</view>
		</view>
		<formMask ref="formMaskRef" :pageMes="pageMes" />
	</view>
</template>

<script lang="ts" setup>
	import formMask from "@/components/index/formMask.vue"
	
	import { onLoad } from "@dcloudio/uni-app"
	import { ref } from 'vue';
	import { useRoute } from 'vue-router';
	import { getPageMes } from "@/api/app";
	import { pageMesType } from "@/entities/app";
	import { isNotNull } from "@/api/public";

	const formMaskRef = ref()
	const key = ref(null)
	const pageMes = ref<pageMesType>({})
	const buttonText = ref(null)

	onLoad(() => {
		// 获取页面路由最后一个地址
		const pages = window.location.href
		let page = pages.split("/")
		key.value = page[page.length - 1]
		init()
	})

	async function init() {
		let data = await getPageMes(key.value)
		pageMes.value = data
		uni.setNavigationBarTitle({
			title: data.title
		})
		buttonText.value = data.buttonText
	}

	function clickButton() {
		formMaskRef.value.show()
	}
</script>

<style lang="less" scoped>
	.content {
		z-index: 1;
		background-size: 100% 100%;
		height: 100vh;
		width: 100vw;
		position: relative;

		.content-button {
			position: absolute;
			bottom: 200rpx;
			left: 0;
			right: 0;
			display: flex;
			align-items: center;
			justify-content: center;

			.content-button-single {
				background-color: var(--color1);
				color: var(--colorText1);
				min-width: 80%;
				max-width: 80%;
				padding: var(--padding2) 0;
				text-align: center;
				border-radius: 100rpx;
			}
		}
	}
</style>