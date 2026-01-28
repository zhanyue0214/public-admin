<template>
	<myMask ref="myMaskRef" showClose @touchmove.prevent.stop @wheel.prevent.stop>
		<template #content>
			<view class="maskShowToast-main" :style="'min-width: '+props.minWidth+'%;'">
				<view class="maskShowToast-main-title">
					{{props.title}}
				</view>
				<view class="maskShowToast-main-mes">
					<view class="maskShowToast-main-mes-list" v-if="props.list.length > 0">
						<view class="maskShowToast-main-mes-list-single" v-for="item in props.list" :key="item">
							{{item}}
						</view>
					</view>

				</view>
				<slot name="contentBottom"></slot>
			</view>
		</template>
	</myMask>
</template>

<script lang="ts" setup>
	import { ref } from "vue";
	import myMask from "@/components/myMask.vue"
	const props = withDefaults(defineProps<{
		title : string
		list ?: string[]
		minWidth ?: number | string
	}>(), {
		list: () => {
			return []
		},
		minWidth: 50
	})

	const myMaskRef = ref()

	function show() {
		myMaskRef.value.show()
	}

	defineExpose({ show })
</script>

<style lang="less" scoped>
	.maskShowToast-main {
		background-color: #fff;
		margin: var(--padding5) var(--padding);
		border-radius: var(--borderRadius);


		.maskShowToast-main-title {
			padding: var(--padding);
			text-align: center;
			font-weight: bold;
			font-size: var(--fontSize3);
			// border-bottom: 2rpx solid var(--colorText3);
			box-shadow: 0 0 4rpx var(--colorMask);
		}

		.maskShowToast-main-mes {
			padding: var(--padding);
			max-height: 50vh;
			overflow: auto;

			.maskShowToast-main-mes-list {
				.maskShowToast-main-mes-list-single {
					margin-bottom: var(--padding);
				}

				.maskShowToast-main-mes-list-single:last-child {
					margin-bottom: 0;
				}
			}
		}
	}
</style>