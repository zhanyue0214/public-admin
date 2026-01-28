<template>
	<view class="chooseImgSingle" :style="'height: '+props.size+'rpx;width: '+props.size+'rpx;'" @click="chooseImg">
		<view v-if="isNull(img)" class="chooseImgSingle-icon iconfont icon-jia1"
			:style="'font-size: calc('+props.size+'rpx * 0.5);'">

		</view>
		<image v-else class="chooseImgSingle-img" :src="img" mode="scaleToFill"></image>
	</view>
</template>

<script lang="ts" setup>
	import { isNull } from '@/api/public';

	const emit = defineEmits(['chooseImg'])

	const props = withDefaults(defineProps<{
		img ?: string
		size ?: string | number
	}>(), {
		size: 200
	})

	function chooseImg() {
		uni.chooseImage({
			count: 1,
			success(e : any) {
				emit('chooseImg', e.tempFilePaths[0])
			}
		})
	}
</script>

<style lang="less" scoped>
	.chooseImgSingle {
		display: flex;
		align-items: center;
		justify-content: center;
		background-color: #F4FAF6;
		border: 4rpx solid #D1D6D2;

		.chooseImgSingle-icon {
			background-color: aliceblue;
			color: #D1D6D2;
		}
		
		.chooseImgSingle-img{
			height: 100%;
			width: 100%;
		}
		
	}
</style>