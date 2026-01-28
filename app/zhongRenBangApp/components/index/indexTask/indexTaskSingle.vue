<template>
	<view class="indexTaskSingle">
		<image class="indexTaskSingle-img" :src="mes.img" mode="scaleToFill"></image>
		<view class="indexTaskSingle-mex">
			<view class="indexTaskSingle-mex-single indexTaskSingle-mex-title">
				{{mes.title}}
			</view>
			<view class="indexTaskSingle-mex-single indexTaskSingle-mex-subMes">
				<view class="indexTaskSingle-mex-subMes-text">
					{{mes.subTitle}}
				</view>
				<view class="indexTaskSingle-mex-subMes-money">
					<image class="indexTaskSingle-mex-subMes-money-img" src="@/static/img/redEnvelope.png"
						mode="scaleToFill"></image>
					{{mes.money}}元
				</view>
			</view>
		</view>
		<view class="indexTaskSingle-button">
			<!-- #ifdef MP-ALIPAY -->
			<ad-task-component v-if="mes.type == 1" :adBizId="mes.id">
				<view class="indexTaskSingle-button-single" @click="toTaskDetail">
					{{isNull(mes.buttonText)?"立即报名":mes.buttonText}}
				</view>
			</ad-task-component>
			<view v-else class="indexTaskSingle-button-single" @tap="cliekTask">
				{{isNull(mes.buttonText)?"立即报名":mes.buttonText}}
			</view>
			<!-- #endif -->
			<!-- #ifndef MP-ALIPAY -->
			<view class="indexTaskSingle-button-single" @tap="cliekTask">
				{{isNull(mes.buttonText)?"立即报名":mes.buttonText}}
			</view>
			<!-- #endif -->
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { isNotNull, isNull } from "@/api/public"
	import { ref } from "vue";
	import { taskType } from "@/entities/task"
	import { useOtherStore } from '@/stores/other'
	const otherStore = useOtherStore();

	const props = withDefaults(defineProps<{
		mes ?: taskType,
	}>(), {

	})

	const cliekTask = () => {
		toTaskDetail()
		uni.navigateTo({
			url: "/pages/taskDetail/taskDetail?id=" + props.mes.id
		})
	}

	function toTaskDetail() {
		otherStore.indexShowAdCountAdd()
	}
</script>

<style lang="less" scoped>
	.indexTaskSingle {
		background-color: #fff;
		border-radius: var(--borderRadius);
		padding: var(--padding2);
		display: flex;
		align-items: center;
		white-space: nowrap;

		.indexTaskSingle-img {
			height: var(--imgSize1);
			width: var(--imgSize1);
			background-color: aliceblue;
		}

		.indexTaskSingle-mex {
			flex: 1;
			margin: 0 var(--padding2);
			overflow: hidden;

			.indexTaskSingle-mex-single {
				overflow: hidden;
				text-overflow: ellipsis;
			}

			.indexTaskSingle-mex-title {
				font-weight: bold;
			}

			.indexTaskSingle-mex-subMes {
				font-size: var(--fontSizeM);
				color: var(--colorText3);
				display: flex;
				align-items: center;
				margin-top: var(--padding1);

				.indexTaskSingle-mex-subMes-text {
					flex: 1;
					overflow: hidden;
					text-overflow: ellipsis;
				}

				.indexTaskSingle-mex-subMes-money {
					color: red;
					display: flex;
					align-items: center;

					.indexTaskSingle-mex-subMes-money-img {
						height: var(--fontSize3);
						width: var(--fontSize3);
						margin: 0 var(--padding1);
					}
				}
			}
		}

		.indexTaskSingle-button {
			.indexTaskSingle-button-single {
				background-color: var(--color3);
				color: var(--colorText1);
				padding: var(--padding1) var(--padding2);
				border-radius: 100rpx;
				font-size: var(--fontSize);

			}
		}
	}
</style>