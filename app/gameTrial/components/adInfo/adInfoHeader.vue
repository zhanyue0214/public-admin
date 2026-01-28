<template>
	<view class="adInfoHeader">
		<view class="adInfoHeader-mes">
			<image class="adInfoHeader-mes-img" :src="mes.imgUrl" mode="scaleToFill"></image>
			<view class="adInfoHeader-mes-mes">
				<view class="adInfoHeader-mes-mes-name">
					{{mes.adName}}
				</view>
				<view class="adInfoHeader-mes-mes-size">
					{{mes.appSize}}
				</view>
				<view class="adInfoHeader-mes-mes-label">
					<view class="adInfoHeader-mes-mes-label-single">
						<view class="iconfont icon-yanzheng adInfoHeader-mes-mes-label-single-text-icon">

						</view>
						<view class="adInfoHeader-mes-mes-label-single-text">
							已验证
						</view>
					</view>
					<view class="adInfoHeader-mes-mes-label-single">
						<view class="iconfont icon-wubingdu adInfoHeader-mes-mes-label-single-text-icon">

						</view>
						<view class="adInfoHeader-mes-mes-label-single-text">
							无病毒
						</view>
					</view>
					<view class="adInfoHeader-mes-mes-label-single">
						<view class="iconfont icon-cubanwuguanggao adInfoHeader-mes-mes-label-single-text-icon">

						</view>
						<view class="adInfoHeader-mes-mes-label-single-text">
							无广告
						</view>
					</view>
				</view>
			</view>
			<view class="adInfoHeader-mes-right">
				<view class="adInfoHeader-mes-right-button">
					{{mes.appAMoney}}
				</view>
				<view class="adInfoHeader-mes-right-timeRemaining" v-if="timeRemaining.length > 0">
					剩余
					<view class="adInfoHeader-mes-right-timeRemaining-number" v-for="(item,index) in timeRemaining"
						:key="'timeRemaining-'+index">
						{{item}}
					</view>
					天
				</view>
			</view>
		</view>
		<view class="adInfoHeader-bottomMes">
			<view class="adInfoHeader-bottomMes-header">
				<view class="adInfoHeader-bottomMes-header-left">
					<view class="adInfoHeader-bottomMes-header-left-vip">
						VIP号
					</view>
					<view class="adInfoHeader-bottomMes-header-left-userId">
						{{userId}}
					</view>
				</view>
				<view class="adInfoHeader-bottomMes-header-content">
					<view class="adInfoHeader-bottomMes-header-content-single" @click="toFlush">
						<view class="iconfont icon-shuaxin adInfoHeader-bottomMes-header-content-single-icon">

						</view>
						<view class="adInfoHeader-bottomMes-header-content-single-text">
							刷新
						</view>
					</view>
				</view>
				<view class="adInfoHeader-bottomMes-header-right">
					{{mes.appReg?'已注册':'未注册'}}
				</view>

			</view>
			<view class="adInfoHeader-bottomMes-mes">
				<view class="adInfoHeader-bottomMes-mes-html" v-html="mes.appShowMsg"></view>
				<!-- <view class="adInfoHeader-bottomMes-mes-html" v-html="mes.appDescription"></view> -->
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { computed, onMounted, watch } from 'vue';


	const emit = defineEmits(['flush'])

	const props = withDefaults(defineProps<{
		mes : any,
		userId : number
	}>(), {
		mes: {},
		userId: null
	})

	const timeRemaining = computed(() => {
		const time1 = new Date(props.mes.nowDate).getTime();
		const time2 = new Date(props.mes.stopTime).getTime();
		const timeDifference = time2 - time1;
		const daysDifference = timeDifference / (1000 * 60 * 60 * 24);
		// 向上取整并拆分为数字数组
		const days = Math.ceil(daysDifference);
		return String(days).split('').map(Number);
	})

	function toFlush() {
		emit('flush')
	}
	
	function init(){
		console.log(123)
	}
</script>

<style lang="less" scoped>
	.adInfoHeader {
		padding: var(--padding2);

		.adInfoHeader-mes {
			display: flex;
			align-items: center;

			.adInfoHeader-mes-img {
				height: var(--imgSize);
				width: var(--imgSize);
			}

			.adInfoHeader-mes-mes {
				flex: 1;
				overflow: hidden;
				white-space: nowrap;
				text-overflow: ellipsis;
				margin: 0 var(--padding2);

				.adInfoHeader-mes-mes-name {
					overflow: hidden;
					white-space: nowrap;
					text-overflow: ellipsis;
					font-size: var(--fontSize2);
					font-weight: bold;
				}

				.adInfoHeader-mes-mes-size {
					font-size: var(--fontSizeM);
					color: var(--colorText3);
					margin: var(--padding1) 0;
				}

				.adInfoHeader-mes-mes-label {
					display: flex;
					align-items: center;
					flex-wrap: wrap;

					.adInfoHeader-mes-mes-label-single {
						margin-left: var(--padding1);
						font-size: var(--fontSizeM);
						color: var(--colorText2);
						display: flex;
						align-items: center;

						.adInfoHeader-mes-mes-label-single-text-icon {
							font-size: calc(var(--fontSizeM) + 4rpx);
							color: var(--color5);
							margin-right: 4rpx;
						}
					}

					.adInfoHeader-mes-mes-label-single:first-child {
						margin-left: 0;
					}
				}
			}

			.adInfoHeader-mes-right {
				.adInfoHeader-mes-right-button {
					color: var(--colorText1);
					background-color: var(--color3);
					display: flex;
					align-items: center;
					justify-content: center;
					padding: var(--padding1) var(--padding2);
					border-radius: var(--borderRadius);
				}

				.adInfoHeader-mes-right-timeRemaining {
					--numberMargin: 6rpx;
					--numberSize: calc(var(--fontSizeM) + 4rpx);
					margin-top: var(--padding2);
					font-size: var(--fontSizeM);
					color: var(--colorText2);
					display: flex;
					align-items: center;
					justify-content: center;

					.adInfoHeader-mes-right-timeRemaining-number {
						color: var(--color3);
						height: var(--numberSize);
						width: var(--numberSize);
						display: flex;
						align-items: center;
						justify-content: center;
						box-shadow: 0 0 10rpx #ccc;
						margin-left: var(--numberMargin);
						border-radius: 6rpx;
					}

					.adInfoHeader-mes-right-timeRemaining-number:last-child {
						margin-right: var(--numberMargin);
					}

				}
			}
		}

		.adInfoHeader-bottomMes {
			border-radius: 20rpx;
			overflow: hidden;
			margin-top: var(--padding2);


			.adInfoHeader-bottomMes-header {
				background-color: #EBF2F5;
				padding: var(--padding2);
				font-size: var(--fontSizeM);
				display: flex;
				align-items: center;
				position: relative;

				.adInfoHeader-bottomMes-header-left {
					display: flex;
					align-items: center;

					.adInfoHeader-bottomMes-header-left-vip {
						color: var(--color3);
						border: 2rpx solid var(--color3);
						padding: 0 var(--padding1);
						border-radius: 100rpx;
						margin-right: 10rpx;
					}

					.adInfoHeader-bottomMes-header-left-userId {
						font-weight: bold;
					}
				}

				.adInfoHeader-bottomMes-header-content {
					display: flex;
					align-items: center;

					.adInfoHeader-bottomMes-header-content-single {
						display: flex;
						align-items: center;
						margin-left: var(--padding);
						color: var(--colorText2);

						.adInfoHeader-bottomMes-header-content-single-icon {
							color: var(--color3);
							padding-right: var(--padding1);
							font-weight: bold;
						}
					}
				}

				.adInfoHeader-bottomMes-header-right {
					position: absolute;
					right: 0;
					background-color: #6693EA;
					color: #ffffff;
					padding: 8rpx 30rpx;
					border-radius: 0 0 0 30rpx;
				}

			}

			.adInfoHeader-bottomMes-mes {
				background-color: #F5F9FB;
				padding: var(--padding2);
			}
		}

	}
</style>