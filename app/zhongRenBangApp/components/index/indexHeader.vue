<template>
	<view class="indexHeader" v-if="list!= null && list!=undefined && list.length > 0">
		<swiper class="indexHeader-swiper" indicator-active-color="#fff" :indicator-dots="true" :autoplay="true"
			:interval="3000" :duration="1000">
			<swiper-item v-for="item in list" :key="item.id">
				<view class="swiper-item">
					<image class="swiper-item-image" :src="item.img" mode="scaleToFill" @click="clickImg(item)"></image>
				</view>
			</swiper-item>
		</swiper>
		<!-- <view class="indexHeader-bottom">
			底部文字
		</view> -->
	</view>
</template>

<script lang="ts" setup>
	import { carouselChartListType } from "@/entities/app"
	import { toJump } from "@/api/public"
	const props = withDefaults(defineProps<{
		list : carouselChartListType[]
	}>(), {

	})

	function clickImg(e : carouselChartListType) {
		toJump(e)
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/index.css");

	.indexHeader {
		--heightHeader: 400rpx;
		height: var(--heightHeader);
		// position: relative;
		// border-radius: var(--borderRadius);
		overflow: hidden;

		.indexHeader-swiper {
			height: var(--heightHeader);

			.swiper-item {
				height: var(--heightHeader);

				.swiper-item-image {
					height: 100%;
					width: 100%;
				}
			}
		}


		// .indexHeader-bottom {
		// 	background-color: #00000080;
		// 	color: #fff;
		// 	position: absolute;
		// 	bottom: 0;
		// 	left: 0;
		// 	right: 0;
		// 	padding: var(--padding1);
		// 	font-size: var(--fontSize);
		// }
	}
</style>