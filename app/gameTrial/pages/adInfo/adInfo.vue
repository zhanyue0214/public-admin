<template>
	<!-- 待完善：1.刷新；2.F5用户信息丢失 -->
	<view class="adInfo" v-if="isNotNull(adInfoMes)">
		<scroll-view scroll-y class="pageMain">
			<adInfoHeader :userId="adInfoMes.userId" :mes="adInfoMes.adinfo.baseInfo" @flush="init" />
			<adInfoList :mes="adInfoMes.adinfo" />
		</scroll-view>
		<view class="pageBottom" :class="isNotNull(weChat)?'pageBottom1':'pageBottom2'">
			<view v-if="isNotNull(weChat)" class="pageBottom-left" @click="openService">
				<view class="pageBottom-left-icon iconfont icon-kefu">

				</view>
				<view class="pageBottom-left-text">
					联系客服
				</view>
			</view>
			<view class="pageBottom-right" @click="startTask">
				开始任务
			</view>
		</view>
		<myMask ref="myMaskRef" showClose @touchmove.prevent.stop @wheel.prevent.stop>
			<template #content>
				<view class="maskShowToast-main">
					<view class="maskShowToast-main-title">
						联系客服
					</view>
					<view class="maskShowToast-main-mes">
						{{weChat}}
					</view>
					<view class="maskShowToast-main-bottom">
						<view class="maskShowToast-main-bottom-single" @click="copyWechatService">
							复制微信号
						</view>
					</view>
				</view>
			</template>
		</myMask>
	</view>
</template>

<script lang="ts" setup>
	import adInfoHeader from "@/components/adInfo/adInfoHeader.vue"
	import adInfoList from "@/components/adInfo/adInfoList.vue"
	import myMask from "@/components/myMask.vue"
	import { onLoad, onShow } from '@dcloudio/uni-app';
	import { getXianWanFormMes } from '@/api/xianWan';
	import { copyStr, isNotNull, isNull, showToastAndNavigateBack } from '@/api/public';
	import { getWeChat, tryApiAdClick, tryApiAdInfo } from '@/api/app';
	import { ref } from 'vue';

	const adInfoMes = ref(null)
	const adId = ref(null)
	const weChat = ref(null)
	const myMaskRef = ref()


	onLoad((e) => {
		adId.value = e.adid
	})

	onShow(() => {
		init()
	})

	async function init() {
		weChat.value = await getWeChat()
		adInfoMes.value = null
		if (isNull(adId.value)) {
			return showToastAndNavigateBack("任务id丢失")
		}
		let res = await tryApiAdInfo({
			...await getXianWanFormMes(),
			adid: adId.value
		});
		adInfoMes.value = res

		let baseInfo = res.adinfo.baseInfo
		uni.setNavigationBarTitle({
			title: baseInfo.adName
		})
		console.log(res)
	}

	function openService() {
		myMaskRef.value.show()
	}

	async function startTask() {
		let res = await tryApiAdClick({
			...await getXianWanFormMes(),
			adid: adId.value
		})
		if (!res.success) {
			return
		}
		let data = res.data as tryApiAdClickType
		switch (data.downType) {
			case '0':
				// 直接下载
				plus.runtime.openWeb(data.appurl);
				break;
			case '1':
				// 在客户端外部默认浏览器打开url（下载地址或h5链接 ）
				plus.runtime.openURL(data.appurl);
				break;
			case '2':
				// H5游戏（可webview打开，需要渠道webview支持对接文档中的方法）
				break;
		}
	}


	function copyWechatService() {
		copyStr(weChat.value)
	}
	
</script>

<style lang="less">
	@import url("@/static/css/myPage.css");

	.adInfo {
		.pageBottom {
			box-shadow: 0 0 10rpx var(--colorText3);


			.pageBottom-left {
				flex: 1;
				display: flex;
				flex-direction: column;
				align-items: center;

				.pageBottom-left-text {
					font-size: var(--fontSizeM);
				}
			}

			.pageBottom-right {
				height: calc(100% - var(--padding2));
				display: flex;
				align-items: center;
				justify-content: center;
			}
		}

		.pageBottom1 {
			padding-right: var(--padding2);
		}

		.pageBottom2 {
			padding: 0 var(--padding2);
		}

		.maskShowToast-main {
			background-color: #fff;
			margin: var(--padding5) var(--padding);
			border-radius: var(--borderRadius);
			width: 80%;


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

			.maskShowToast-main-bottom {
				display: flex;
				align-items: center;
				justify-content: center;
				padding: var(--padding);

				.maskShowToast-main-bottom-single {
					background-color: var(--color3);
					color: var(--colorText1);
					width: 100%;
					padding: var(--padding1);
					text-align: center;
					border-radius: var(--borderRadius);
				}

			}
		}

	}
</style>