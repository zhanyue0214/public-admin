<template>
	<view class="chooseTaskChooseSingle" @click="chooseItem">
		<view class="chooseTaskChooseSingle-icon iconfont"
			:class="choose?'icon-xuanzhongduigou chooseTaskChooseSingle-iconChoose':'icon-weixuanzhongkuang'">

		</view>
		<view class="chooseTaskChooseSingle-name">
			{{props.name}}
		</view>
	</view>
</template>

<script lang="ts" setup>
	const props = withDefaults(defineProps<{
		id : string
		name : string
		choose : boolean
	}>(), {
		choose: false
	})
	const emit = defineEmits(['updateId'])

	function chooseItem() {
		emit('updateId', props.id)
	}
</script>

<style lang="less">
	.chooseTaskChooseSingle {
		display: flex;
		align-items: center;
		justify-content: center;

		.chooseTaskChooseSingle-icon {}

		.chooseTaskChooseSingle-iconChoose {
			color: var(--color1);
		}

		.chooseTaskChooseSingle-name {
			margin-left: 6rpx;
		}
	}
</style>