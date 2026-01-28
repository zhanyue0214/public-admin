<template>
	<view class="myMask" v-if="showStatus" @touchmove.prevent.stop @wheel.prevent.stop>
		<slot name="content"></slot>
		<view v-if="props.showClose" class="myMask-close iconfont icon-guanbi" @click="close">
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { ref } from 'vue';

	const emit = defineEmits(['clickMark'])

	const props = withDefaults(defineProps<{
		showClose ?: boolean
	}>(), {
		showClose: false
	})

	let showStatus = ref(false)

	function show() {
		showStatus.value = true
	}

	function close() {
		showStatus.value = false
	}

	function clickMark() {
		emit('clickMark')
	}

	defineExpose({ show, close })
</script>

<style lang="less">
	.myMask {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background-color: var(--colorMask);
		height: 100vh;
		width: 100vw;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-direction: column;
		z-index: 15;

		.myMask-close {
			color: var(--colorText1);
			font-size: 60rpx;
		}
	}
</style>