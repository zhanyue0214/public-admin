<template>
	<view class="userBalanceLogSingle">
		<view class="userBalanceLogSingle-mes">
			<view class="userBalanceLogSingle-mes-single">
				<view class="userBalanceLogSingle-mes-single-left">
					{{mes.typeText}}
				</view>
				<view class="userBalanceLogSingle-mes-single-left fontWeight"
					:class="isAdd?'colorSuccess':'colorError'">
					{{isAdd?'+':''}}{{mes.balanceChange}}
				</view>
			</view>
			<view class="userBalanceLogSingle-mes-single fontSizeM">
				<view class="userBalanceLogSingle-mes-single-left">
					账户余额：{{mes.balanceBefore}}
				</view>
			</view>
			<view class="userBalanceLogSingle-mes-single fontSizeM">
				<view class="userBalanceLogSingle-mes-single-left">
					{{mes.createTime}}
				</view>
				<view class="userBalanceLogSingle-mes-single-left">
					{{mes.statusText}}
				</view>
			</view>
			<view v-if="mes.reasonForRejection" class="userBalanceLogSingle-mes-single myTextArea colorError">
				驳回理由：{{mes.reasonForRejection}}
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { computed } from 'vue';
	import { userBalanceLogPageSelectType } from '@/entities/userBalanceLog';

	const props = withDefaults(defineProps<{
		mes : userBalanceLogPageSelectType
	}>(), {

	})

	const isAdd = computed(() => {
		return props.mes.balanceChange > 0
	})
</script>

<style lang="less" scoped>
	.userBalanceLogSingle {
		.fontSizeM {
			font-size: var(--fontSize);
			color: var(--colorText3);
		}

		.fontWeight {
			font-weight: bold;
		}

		.myTextArea {
			word-break: break-all;
		}

		.colorSuccess {
			color: var(--color1);
		}

		.colorError {
			color: var(--color3);
		}

		.userBalanceLogSingle-mes {
			border-bottom: 4rpx solid var(--colorText4);
			padding: var(--padding);

			.userBalanceLogSingle-mes-single {
				display: flex;
				align-items: center;
				justify-content: space-between;
				margin-top: var(--padding2);
			}

			.userBalanceLogSingle-mes-single:first-child {
				margin-top: 0;
			}

		}
	}
</style>