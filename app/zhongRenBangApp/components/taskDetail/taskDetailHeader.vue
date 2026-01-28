<template>
	<view class="taskDetailHeader">
		<view class="taskDetailHeader-single taskDetailHeader-single1">

		</view>
		<view class="taskDetailHeader-single taskDetailHeader-single2">

		</view>
		<view class="taskDetailHeader-mes">
			<view class="taskDetailHeader-mes-main">
				<view class="taskDetailHeader-mes-main-img">
					<myImg :size="imgSize" :img="mes.img" />
				</view>
				<view class="taskDetailHeader-mes-main-mes" :style="'padding-top: calc('+imgSize+' / 2);'">
					<view class="taskDetailHeader-mes-main-mes-content"
						:style="'padding-top: calc('+imgSize+' / 2 + var(--padding2))'">
						<view class="taskDetailHeader-mes-main-mes-content-flexBetween">
							<view class="overflowEllipsis">
								{{mes.projectTitle}}
							</view>
							<view class="taskDetailHeader-mes-main-mes-content-flexBetween-single-money">
								￥{{mes.commission}}
							</view>
						</view>
						<view
							class="taskDetailHeader-mes-main-mes-content-flexBetween taskDetailHeader-mes-main-mes-content-remark">
							<view class="overflowEllipsis">
								{{mes.typeString}} | {{mes.projectName}}
							</view>
							<view>
								支持设备：{{mes.equipmentString}}
							</view>
						</view>
						<view class="taskDetailHeader-mes-main-mes-content-bottom">
							<view class="taskDetailHeader-mes-main-mes-content-bottom-single">
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-mes">
									{{mes.numberOfTask - mes.currentNumberOfRegistrations}}
								</view>
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-label">
									剩余数量
								</view>
							</view>
							<view class="taskDetailHeader-mes-main-mes-content-bottom-single">
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-mes">
									{{mes.numberOfTasksCompleted}}
								</view>
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-label">
									完成数量
								</view>
							</view>
							<view class="taskDetailHeader-mes-main-mes-content-bottom-single">
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-mes">
									{{mes.limitedTimeString}}
								</view>
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-label">
									做单时间
								</view>
							</view>
							<view class="taskDetailHeader-mes-main-mes-content-bottom-single">
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-mes">
									{{mes.reviewTimeString}}
								</view>
								<view class="taskDetailHeader-mes-main-mes-content-bottom-single-label">
									审核时间
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { ref } from "vue";
	import myImg from "@/components/my/myImg.vue"
	import { userTaskType } from "@/entities/userTask";

	const props = withDefaults(defineProps<{
		mes : userTaskType
	}>(), {

	})

	const imgSize = ref("150rpx")
</script>

<style lang="less">
	@import url("@/static/css/taskDetail.css");

	.taskDetailHeader {
		position: relative;

		.taskDetailHeader-single {
			height: 250rpx;
		}

		.taskDetailHeader-single1 {
			background-color: var(--color3);
		}

		.taskDetailHeader-single2 {
			background-color: var(--colorBg);
		}

		.taskDetailHeader-mes {
			position: absolute;
			top: var(--padding);
			left: var(--padding);
			right: var(--padding);

			.taskDetailHeader-mes-main {
				position: relative;

				.taskDetailHeader-mes-main-img {
					position: absolute;
					top: 0;
					left: var(--padding);
				}

				.overflowEllipsis {
					flex: 1;
					white-space: nowrap;
					overflow: hidden;
					text-overflow: ellipsis;
					margin-right: var(--padding);
				}

				.taskDetailHeader-mes-main-mes {

					.taskDetailHeader-mes-main-mes-content {
						// padding: var(--padding) var(--padding) 0;
						background-color: antiquewhite;
						background-color: #fff;

						.taskDetailHeader-mes-main-mes-content-flexBetween {
							padding: 0 var(--padding);
							display: flex;
							align-items: center;
							justify-content: space-between;
							margin-top: var(--padding2);

							.taskDetailHeader-mes-main-mes-content-flexBetween-single-money {
								color: var(--color3);
								font-weight: bold;
							}
						}

						.taskDetailHeader-mes-main-mes-content-flexBetween:first-child {
							margin-top: 0;

							.taskDetailHeader-mes-main-mes-content-flexBetween-title {}

						}

						.taskDetailHeader-mes-main-mes-content-remark {
							color: var(--colorText3);
							font-size: var(--fontSizeM);
						}

						.taskDetailHeader-mes-main-mes-content-bottom {
							display: flex;
							align-items: center;
							justify-content: center;
							margin-top: var(--padding2);

							.taskDetailHeader-mes-main-mes-content-bottom-single {
								flex: 1;
								text-align: center;
								border-right: 1rpx solid var(--colorText3);

								.taskDetailHeader-mes-main-mes-content-bottom-single-mes {
									margin-top: var(--padding1);
								}

								.taskDetailHeader-mes-main-mes-content-bottom-single-label {
									color: var(--colorText3);
									margin: var(--padding2) 0;
									font-size: var(--fontSizeM);
								}
							}

							.taskDetailHeader-mes-main-mes-content-bottom-single:last-child {
								border-right: 0;
							}
						}

					}
				}
			}
		}


	}
</style>