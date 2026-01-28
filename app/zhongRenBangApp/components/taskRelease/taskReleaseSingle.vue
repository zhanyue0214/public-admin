W<template>
	<view class="taskReleaseSingle" @click="toDetail">
		<view class="taskReleaseSingle-main">
			<view class="taskReleaseSingle-main-left">
				<image class="taskReleaseSingle-main-left-img" :src="mes.img" mode="scaleToFill"></image>
			</view>
			<view class="taskReleaseSingle-main-right">
				<view class="taskReleaseSingle-main-right-header">
					<view class="taskReleaseSingle-main-right-header-name">
						{{mes.projectTitle}}
					</view>
					<view class="taskReleaseSingle-main-right-header-price">
						￥{{mes.commission}}
					</view>
				</view>
				<view class="taskReleaseSingle-main-right-type">
					<view class="taskReleaseSingle-main-right-type-left">
						<view v-if="iconMes!=null" class="taskReleaseSingle-main-right-type-left-single">
							{{iconMes.name}}
						</view>
						<view class="taskReleaseSingle-main-right-type-left-single">
							{{mes.projectName}}
						</view>
					</view>
				</view>
				<view class="taskReleaseSingle-main-right-type">
					<view class="taskReleaseSingle-main-right-type-right">
						已完成：{{mes.numberOfTasksCompleted}} 剩余数：{{mes.numberOfTask - mes.currentNumberOfRegistrations}}
						待提交：{{mes.numberOfPendingSubmissions}}
					</view>
				</view>
				<view class="taskReleaseSingle-main-right-time">
					{{mes.submissionReviewTime}}
				</view>
			</view>
		</view>
		<view class="taskReleaseSingle-main">
			<view class="taskReleaseSingle-main-left">

			</view>
			<view class="taskReleaseSingle-main-right" v-if="mes.status=='1'">
				<!-- 悬赏中 -->
				<view class="taskReleaseSingle-main-right-bottom">
					<view class="taskReleaseSingle-main-right-bottom-single" @click.stop="toTaskPause">
						暂停
					</view>
					<view
						class="taskReleaseSingle-main-right-bottom-single taskReleaseSingle-main-right-bottom-singleNumber"
						@click.stop="toReview">
						审核
						<view v-if="isNotNull(numberPendingReview)"
							class="taskReleaseSingle-main-right-bottom-singleNumber-num">
							<view class="taskReleaseSingle-main-right-bottom-singleNumber-num-text">
								{{numberPendingReview}}
							</view>
						</view>
					</view>
				</view>
			</view>
			<view class="taskReleaseSingle-main-right" v-if="mes.status=='2'">
				<!-- 驳回 -->
				<view class="taskReleaseSingle-main-right-text">
					{{mes.reasonForRejection}}
				</view>
				<view class="taskReleaseSingle-main-right-bottom">
					<view class="taskReleaseSingle-main-right-bottom-single" @click.stop="toUpdate">
						修改
					</view>
					<view class="taskReleaseSingle-main-right-bottom-single" @click.stop="toTakeDown">
						下架
					</view>
				</view>
			</view>
			<view class="taskReleaseSingle-main-right" v-if="mes.status=='3'">
				<!-- 下架 -->
				<view class="taskReleaseSingle-main-right-bottom">
					<view class="taskReleaseSingle-main-right-bottom-single" @click.stop="toUpdate">
						修改
					</view>
				</view>
			</view>
			<view class="taskReleaseSingle-main-right" v-if="mes.status=='4'">
				<!-- 暂停 -->
				<view class="taskReleaseSingle-main-right-bottom">
					<view class="taskReleaseSingle-main-right-bottom-single" @click.stop="toUpdate">
						修改
					</view>
					<view class="taskReleaseSingle-main-right-bottom-single" @click.stop="toTaskRecover">
						恢复
					</view>
					<view class="taskReleaseSingle-main-right-bottom-single" @click.stop="toTakeDown">
						下架
					</view>
				</view>
			</view>
		</view>

	</view>
</template>

<script lang="ts" setup>
	import { taskTypeType } from '@/entities/taskType';
	import { taskReleaseType } from '@/entities/taskRelease';
	import { takeDown, taskPause, taskRecover } from '@/api/userTask';
	import { isNotNull, isNull, showToast } from '@/api/public';
	import { computed } from 'vue';


	const emit = defineEmits(['init'])

	const props = withDefaults(defineProps<{
		mes : taskReleaseType
		iconMes ?: taskTypeType
	}>(), {
		iconMes: () => {
			return null
		}
	})

	const numberPendingReview = computed(() => {
		let num = props.mes.numberPendingReview
		if (isNull(num) || num <= 0) {
			return null
		} else if (num > 99) {
			return "99+"
		} else {
			return num
		}
	})

	// 修改
	function toUpdate() {
		uni.navigateTo({
			url: "/pages/releaseTask/releaseTask?id=" + props.mes.id
		})
	}

	// 下架
	function toTakeDown() {
		uni.showModal({
			title: "温馨提示",
			content: "确定下架此任务吗？",
			success(e) {
				if (e.confirm) {
					takeDown(props.mes.id).then(e => {
						if (e) {
							showToast("成功", null, true)
							setTimeout(function () {
								emit('init')
							}, 500)
						}
					})
				}
			}
		})
	}

	// 暂停
	function toTaskPause() {
		uni.showModal({
			title: "温馨提示",
			content: "确定暂停此任务吗？",
			success(e) {
				if (e.confirm) {
					taskPause(props.mes.id).then(e => {
						if (e) {
							showToast("成功", null, true)
							setTimeout(function () {
								emit('init')
							}, 500)
						}
					})
				}
			}
		})
	}

	// 暂停恢复
	function toTaskRecover() {
		uni.showModal({
			title: "温馨提示",
			content: "确定恢复此任务吗？",
			success(e) {
				if (e.confirm) {
					taskRecover(props.mes.id).then(e => {
						if (e) {
							showToast("成功", null, true)
							setTimeout(function () {
								emit('init')
							}, 500)
						}
					})
				}
			}
		})
	}

	// 查看详情
	function toDetail() {
		uni.navigateTo({
			url: "/pages/taskDetail/taskDetail?id=" + props.mes.id
		})
	}

	// 前往审核
	function toReview() {
		uni.navigateTo({
			url: "/pages/taskReview/taskReview?id=" + props.mes.id
		})
	}
</script>

<style lang="less" scoped>
	.taskReleaseSingle {

		.taskReleaseSingle-main:first-child {
			.taskReleaseSingle-main-left {
				height: 100rpx;
			}
		}

		.taskReleaseSingle-main:last-child {
			margin-top: var(--padding1);
		}

		.taskReleaseSingle-main {
			display: flex;
			align-items: flex-start;
			// justify-content: space-between;

			.taskReleaseSingle-main-left {
				display: flex;
				align-items: center;
				justify-content: center;
				width: var(--imgSize1);

				.taskReleaseSingle-main-left-img {
					display: flex;
					align-items: center;
					justify-content: center;
					height: var(--imgSize1);
					width: var(--imgSize1);
					font-size: 60rpx;
					color: #fff;
					border-radius: var(--borderRadius);
				}
			}


			.taskReleaseSingle-main-right {
				margin-left: var(--padding2);
				flex: 1;

				.taskReleaseSingle-main-right-header {
					display: flex;
					align-items: center;
					justify-content: space-between;
					flex: 1;

					.taskReleaseSingle-main-right-header-name {
						max-width: 50vw;
						white-space: nowrap;
						overflow: hidden;
						text-overflow: ellipsis;
					}

					.taskReleaseSingle-main-right-header-price {
						color: var(--color3);
						font-weight: bold;
					}
				}

				.taskReleaseSingle-main-right-type {
					display: flex;
					align-items: center;
					justify-content: space-between;
					color: var(--colorText2);
					font-size: var(--fontSizeM);
					margin: var(--padding1) 0;

					.taskReleaseSingle-main-right-type-left {
						display: flex;
						align-items: center;
						flex-wrap: wrap;

						.taskReleaseSingle-main-right-type-left-single {
							background-color: var(--colorText5);
							padding: 4rpx 8rpx;
							margin-left: var(--padding1);
							white-space: nowrap;
							overflow: hidden;
							text-overflow: ellipsis;
							max-width: 130rpx;
						}

						.taskReleaseSingle-main-right-type-left-single:first-child {
							margin-left: 0;
						}
					}

					.taskReleaseSingle-main-right-type-right {}

				}

				.taskReleaseSingle-main-right-time {
					color: var(--colorText2);
					font-size: var(--fontSizeM);
				}

				.taskReleaseSingle-main-right-text {
					color: var(--color3);
					word-break: break-all;
				}

				.taskReleaseSingle-main-right-bottom {
					display: flex;
					align-items: center;

					.taskReleaseSingle-main-right-bottom-single {
						color: var(--color3);
						background-color: var(--color4);
						border: 1rpx solid var(--color3);
						padding: 4rpx 8rpx;
						border-radius: var(--borderRadius);
						margin-top: var(--padding1);
						margin-left: var(--padding2);
					}

					.taskReleaseSingle-main-right-bottom-single:first-child {
						margin-left: 0;
					}

					.taskReleaseSingle-main-right-bottom-singleNumber {
						position: relative;
						--numberSize: 40rpx;

						.taskReleaseSingle-main-right-bottom-singleNumber-num {
							position: absolute;
							right: calc(var(--numberSize) * -0.5);
							top: calc(var(--numberSize) * -0.5);
							background-color: var(--color3);
							color: var(--colorText1);
							height: var(--numberSize);
							width: var(--numberSize);
							border-radius: var(--numberSize);
							display: flex;
							align-items: center;
							justify-content: center;
							font-size: var(--numberSize);

							.taskReleaseSingle-main-right-bottom-singleNumber-num-text {
								transform: scale(0.5);
							}
						}
					}

				}

			}



		}

	}
</style>