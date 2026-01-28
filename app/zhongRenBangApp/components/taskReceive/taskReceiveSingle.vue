<template>
	<view class="taskReceiveSingle" @click="toDetail">
		<view class="taskReceiveSingle-left">
			<myImg :img="mes.img" />
		</view>
		<view class="taskReceiveSingle-center">
			<view class="taskReceiveSingle-center-title">
				{{mes.projectTitle}}
			</view>
			<view class="taskReceiveSingle-center-mes">
				<view class="taskReceiveSingle-center-mes-single" v-if="isNotNull(iconMes)">
					{{iconMes.name}}
				</view>
				<view class="taskReceiveSingle-center-mes-single">
					{{mes.projectName}}
				</view>
			</view>
			<view class="taskReceiveSingle-center-bottom">
				报名时间：{{mes.createTime}}
			</view>
		</view>
		<view class="taskReceiveSingle-right">
			<view class="taskReceiveSingle-right-price">
				+{{mes.commission}}
			</view>
			<view v-if="mes.status == '0'" class="taskReceiveSingle-right-button">
				<!-- 审核中 -->
				<view class="taskReceiveSingle-right-button-single" @click.stop="toDetail">
					提交
				</view>
				<view class="taskReceiveSingle-right-button-single" @click.stop="toGiveUp">
					放弃
				</view>
			</view>
			<view v-else-if="mes.status == '3'" class="taskReceiveSingle-right-button">
				<!-- 审核中 -->
				<view class="taskReceiveSingle-right-button-single" @click.stop="toResultDetail">
					查看原因
				</view>
			</view>
			<view v-else class="taskReceiveSingle-right-text">
				{{mes.statusText}}
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { taskTypeType } from "@/entities/taskType";
	import myImg from "@/components/my/myImg.vue"
	import { userTaskRegistrationSingleType } from '@/entities/userTaskRegistration';
	import { ref } from "vue";
	import { mapListType } from "@/entities/app";
	import { isNotNull, showModal } from "@/api/public";
	import { giveUp } from "@/api/userTaskRegistration";

	const props = withDefaults(defineProps<{
		mes : userTaskRegistrationSingleType
		iconMes ?: taskTypeType
		index : number
	}>(), {
		iconMes: () => {
			return null
		}
	})

	const emit = defineEmits(['updateStatus'])

	async function toGiveUp() {
		let showModelRes = await showModal("温馨提示", "您确定要放弃此任务吗？")
		if (showModelRes) {
			let res = await giveUp(props.mes.id)
			if (res) {
				emit('updateStatus', {
					index: props.index,
					mes: res
				})
			}
		}
	}

	function toDetail() {
		uni.navigateTo({
			url: "/pages/taskDetail/taskDetail?id=" + props.mes.taskId
		})
	}

	// 查看结果详情
	function toResultDetail() {
		uni.navigateTo({
			url: "/pages/taskAuditResults/taskAuditResults?id=" + props.mes.id
		})
	}
</script>

<style lang="less">
	.taskReceiveSingle {
		display: flex;
		align-items: center;
		justify-content: space-between;
		padding: 0 var(--padding);

		.taskReceiveSingle-left {}

		.taskReceiveSingle-center {
			margin: 0 var(--padding2);
			flex: 1;
			overflow: hidden;
			text-overflow: ellipsis;
			white-space: nowrap;

			.taskReceiveSingle-center-title {
				text-overflow: ellipsis;
				overflow: hidden;
			}

			.taskReceiveSingle-center-mes {
				display: flex;
				flex-wrap: wrap;
				font-size: var(--fontSizeM);
				color: var(--colorText2);
				padding: var(--padding1) 0;

				.taskReceiveSingle-center-mes-single {
					max-width: 200rpx;
					overflow: hidden;
					white-space: nowrap;
					text-overflow: ellipsis;
					padding: 0 var(--padding1);
					border-left: 1rpx solid var(--colorText2);
				}

				.taskReceiveSingle-center-mes-single:first-child {
					padding-left: 0;
					border-left: 0;
				}

			}

			.taskReceiveSingle-center-bottom {
				font-size: var(--fontSizeM);
				color: var(--colorText2);
			}
		}

		.taskReceiveSingle-right {
			display: flex;
			flex-direction: column;
			align-items: flex-end;

			.taskReceiveSingle-right-price {
				margin-bottom: var(--padding);
				color: var(--color3);
				font-weight: bold;

			}

			.taskReceiveSingle-right-text {
				color: var(--color5);
				font-weight: bold;
			}

			.taskReceiveSingle-right-button {
				display: flex;
				align-items: center;
				font-size: var(--fontSizeM);

				.taskReceiveSingle-right-button-single {
					background-color: var(--color4);
					color: var(--color3);
					border: 1rpx solid var(--color3);
					margin-left: var(--padding2);
					padding: 4rpx 8rpx;
					border-radius: var(--borderRadius);
				}

				.taskReceiveSingle-right-button-single:first-child {
					margin-left: 0;
				}
			}

		}
	}
</style>