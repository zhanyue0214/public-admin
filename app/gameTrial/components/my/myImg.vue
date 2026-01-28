<template>
	<view class="" @click="toUpdate">
		<view v-if="isNull(props.img)" class="myImg"
			:style="'height: '+props.size+';width: '+props.size+';background-color:'+props.colorBg+';border-radius:'+props.size+';'">
			<view class="myImg-icon iconfont icon-wode"
				:style="'font-size: calc('+ props.size +' * 0.5);color:'+props.color+';'">
			</view>
		</view>
		<img v-else class="myImg" :src="props.img"
			:style="'height: '+props.size+';width: '+props.size+';border-radius:'+props.size+';'" />
	</view>
</template>

<script lang="ts" setup>
	import { isNull, showToast } from '@/api/public'
	import { updateAvatar } from '@/api/user'

	const emit = defineEmits(['initUserMes'])

	const props = withDefaults(defineProps<{
		img ?: string,
		size ?: number | string
		colorBg ?: string
		color ?: string
		canUpdate ?: boolean
	}>(), {
		img: null,
		size: "100rpx",
		colorBg: "var(--color6)",
		color: "var(--color1)",
		canUpdate: false
	})



	function toUpdate() {
		if (props.canUpdate) {
			// uni.showModal({
			// 	title: "温馨提示",
			// 	content: "是否修改头像",
			// 	success(e) {
			// 		if (e.confirm) {
			chooseImg()
			// 		}
			// 	}
			// })
		}
	}

	function chooseImg() {
		uni.chooseImage({
			count: 1,
			success(e) {
				updateAvatar(e.tempFilePaths[0]).then(e => {
					emit('initUserMes')
				})
			},
			fail() {
				showToast("选择图片失败")
			}
		})
	}
</script>

<style lang="less">
	.myImg {
		display: flex;
		align-items: center;
		justify-content: center;
	}
</style>