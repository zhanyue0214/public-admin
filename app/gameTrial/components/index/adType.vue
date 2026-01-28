<template>
	<view class="adType">
		<scroll-view scroll-x="true" class="adType-main">
			<view class="adType-main-list">
				<view class="adType-list-single" :class="item.value==props.choose?'adType-list-singleChoose':''"
					v-for="item in props.list" :key="item.value" @click="updateChoose(item.value)">
					{{item.label}}
				</view>
			</view>
		</scroll-view>
	</view>
</template>

<script lang="ts" setup>
	import { labelValueType } from '@/entities/app';

	const props = withDefaults(defineProps<{
		list : labelValueType[],
		choose : string | null
	}>(), {
		list: [],
		choose: null
	})
	const emit = defineEmits(['update'])

	function updateChoose(e : string) {
		emit('update', e)
	}
</script>

<style lang="less">
	.adType {
		width: 100%;
		white-space: nowrap;
		box-shadow: 0 0 4rpx var(--colorText2);

		.adType-main {
			width: 100%;

			.adType-main-list {
				display: flex;
				align-items: center;

				.adType-list-single {
					height: var(--heightHeader);
					line-height: var(--heightHeader);
					padding: 0 var(--padding);
				}

				.adType-list-singleChoose {
					color: var(--color1);
				}

			}
		}
	}
</style>