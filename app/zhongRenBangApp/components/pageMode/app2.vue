<template>
	<view class="">
		<view class="indexMain" :style="'background-image: url('+pageMes.configMes.backImg+');'">
			<view class="indexMain-header">
				<myImg :img="userMes.img" size="80rpx" />
				<view class="indexMain-header-money">
					<view class="indexMain-header-money-text">
						账户余额(元)：<span class="indexMain-header-money-text-money">{{userMes.balance}}</span>
					</view>
					<view class="indexMain-header-money-button" @click="toMy">
						去提现
					</view>
				</view>
			</view>
			<!-- <textScrolling :data="pageMes.textScrollingList" /> -->
			<view class="indexMain-button">
				<image class="indexMain-button-img" :src="pageMes.configMes.buttonImg" mode="heightFix"
					@click="clickImg">
				</image>
			</view>
			<myMask ref="maskRef" showClose>
				<template #content>
					<view class="mask-index">
						<image class="mask-index-img" :src="pageMes.configMes.taskImg" mode="widthFix">

						</image>
						<view class="mask-index-img-button">
							<view v-if="taskLoading" class="mask-index-img-button-text mask-index-img-button-textNull">
								校验中，请稍等
							</view>
							<ad-task-component v-else-if="taskIdList.length > 0" :adBizId="taskIdList[0]">
								<image class="mask-index-img-button-textButton-img" @click="clickTask(taskIdList[0])"
									:src="pageMes.configMes.taskButtonImg" mode="heightFix"></image>
							</ad-task-component>
							<view v-else class="mask-index-img-button-text mask-index-img-button-textNull">
								暂无任务
							</view>
						</view>
					</view>
				</template>
			</myMask>
		</view>
		<myFeeds />
	</view>
</template>

<script setup lang="ts">
	import myMask from "@/components/myMask.vue"
	import myFeeds from "@/components/ad/myFeeds.vue"
	import myImg from "@/components/my/myImg.vue"
	import textScrolling from "@/components/pageMode/app2/textScrolling.vue"
	import { onLoad, onShow } from "@dcloudio/uni-app"
	import { getUserMesAndFlushBalance } from "@/api/user"
	import { adIsGame, adTaskUpdateMyTaskMes, createInterstitialAd, createRewardedAd } from "@/api/ad"
	import {
		computed,
		onUnmounted,
		ref
	} from 'vue';
	import {
		useOtherStore
	} from '@/stores/other'
	import { pageMesType } from "@/entities/app"
	import { userMesType } from "@/entities/user"
	import { getPageMes } from "@/api/app"
	import { taskType } from "@/entities/task"
	import { checkAdTask } from "@/api/task";
	import { isNotNull, isNull, showToast } from "@/api/public"
	import { adTaskType } from "@/entities/ad"

	const maskRef = ref()
	let interstitialAd = null;
	let userMes = ref<userMesType>({})
	let pageMes = ref<pageMesType>({
		configMes: {
			showAdIndexList: []
		},
		textScrollingList: [],
		adMes: {}
	})

	// 是否自动跳过重复的任务
	const doNotRepeatTasksStatus = computed(() => {
		let status = pageMes.value.adMes.doNotRepeatTasksStatus
		return status == "1"
	})

	// #ifdef MP-ALIPAY
	const plugin = requirePlugin('xlightPlugin'); // 插件引入
	// #endif
	const sdk = ref(null)
	const spaceCode = ref(null)
	const taskIdList = ref<string[]>([])
	const taskList = ref<taskType[]>([])
	// 查看的任务id
	const openAdBizId = ref<string>(null)
	const taskSuccess = ref(false)
	const taskLoading = ref(false)
	let ad = null

	async function load() {
		// 初始化页面,获取轮播图与用户余额
		pageMes.value = await getPageMes()
		// #ifdef MP-ALIPAY
		let adMes = pageMes.value.adMes
		spaceCode.value = adMes.ad5SpaceCode
		// 该函数若是不在onLoad中初始化，则一定保证只能调用一次，多次调用将会导致任务回调触发多次
		await initTask();
		// #endif
	}


	async function show() {
		userMes.value = await getUserMesAndFlushBalance()
		let pageMes = await getPageMes()
		const otherStore = useOtherStore();
		if (otherStore.indexShowAdMes.show) {
			let ad3SpaceCode = pageMes.adMes.ad3SpaceCode
			if (otherStore.indexShowAdMes.count == 0) {
				// 首次进入,展示多个广告
				if (showAdIndexListIndex0()) {
					// 后台没有设置完成指定任务数，展示广告
					createInterstitialAd(ad3SpaceCode, showAd2)
				}
			} else {
				// 非首次进入，展示单个广告
				// 全屏广告
				createInterstitialAd(ad3SpaceCode)
			}
			otherStore.indexShowAdMesHidden()
		}
		if (doNotRepeatTasksStatus.value && isNotNull(openAdBizId.value)) {
			// 不重复任务
			taskLoading.value = true
			setTimeout(function () {
				taskLoading.value = false
				if (!taskSuccess.value) {
					// 任务未完成，下一个任务
					removeByAdBizId(openAdBizId.value)
					showToast("任务未完成")
				} else {
					// 任务已完成
				}
			}, 500)
		}
	}

	function showAdIndexListIndex0() {
		return isNull(pageMes.value.configMes) || pageMes.value.configMes.showAdIndexList.length == 0 || (pageMes.value.configMes.showAdIndexList.length > 0 && pageMes.value.configMes.showAdIndexList[0] == 0)
	}


	function clickImg() {
		maskRef.value.show()
	}

	function toMy() {
		uni.switchTab({
			url: "/pages/my/my"
		})
	}

	// 插屏广告
	const showAd2 = () => {
		if (showAdIndexListIndex0()) {
			// 非首次进入展示不打开激励广告
			createInterstitialAd(pageMes.value.adMes.ad6SpaceCode, showAd3)
		} else {
			createInterstitialAd(pageMes.value.adMes.ad6SpaceCode, null)
		}
	}

	// 激励广告
	const showAd3 = () => {
		if (isNull(ad)) {
			ad = createRewardedAd(pageMes.value.adMes.ad4SpaceCode)
		} else {
			ad.show()
		}
	}

	onUnmounted(() => {
		// 在 onUnload 阶段，需要将组件销毁
		if (sdk.value != null) {
			sdk.value.destroy();
		}
	})

	async function initTask() {
		sdk.value = plugin.createTaskAd({
			// 参数传入 spaceCode
			adUnitId: spaceCode.value
		});
		// 任务完成调用
		sdk.value.onTaskFinished(async (ad : adTaskType) => {
			taskSuccess.value = true
			// ...可处理任务完成后的逻辑
			let ad2 = taskList.value[0]
			let isGame : boolean;
			if (ad2.id == ad.adBizId) {
				isGame = adIsGame(ad2.title, ad2.subTitle)
			} else {
				isGame = false
			}
			let checkRes = await checkAdTask(ad.adBizId, isGame)
			if (checkRes.isFinish) {
				// 成功
				// 刷新余额
				userMes.value = await getUserMesAndFlushBalance()
				// 下一个任务
				// nextTask()
				// 去掉当前任务
				removeByAdBizId(ad.adBizId)
				// 判断是否需要展示全屏广告
				countAdSuccessCheckAndAdd()
			}
			showToast(checkRes.resMes)
		});
		// 订阅数据更新事件
		sdk.value.onUpdate((list : adTaskType[]) => {
			// 转成适配组件的对象
			adTaskUpdateMyTask(list)
		});
		// 任务错误的回调
		sdk.value.onError((error) => {
			// 组件报错时的逻辑处理
			console.log(error);
		});
		// 刷新任务列表
		initTaskList()
	}

	// 校验是否展示弹窗任务
	function countAdSuccessCheckAndAdd() {
		const otherStore = useOtherStore();
		// 校验是否展示任务弹窗
		otherStore.addAdSuccessCount()
		let countAdSuccess = otherStore.getAdSuccessCount()
		let showAdIndexList = pageMes.value.configMes.showAdIndexList;
		if (showAdIndexList.indexOf(countAdSuccess) != -1) {
			let ad3SpaceCode = pageMes.value.adMes.ad3SpaceCode
			createInterstitialAd(ad3SpaceCode, showAd2)
		}
	}

	/**
	 * 去掉列表中的指定任务，防止列表存在已完成的任务
	 * @param {Object} adBizId
	 */
	async function removeByAdBizId(adBizId : string) {
		openAdBizId.value = null
		if (isNull(adBizId)) {
			return
		}
		let index = taskIdList.value.indexOf(adBizId)
		if (index >= 0) {
			taskIdList.value.splice(index, 1)
			taskList.value.splice(index, 1)
		}
		if (taskIdList.value.length == 0) {
			// 刷新
			initTaskList()
		}
	}

	/**
	 * ad广告对象属性转成我们内部对象
	 */
	async function adTaskUpdateMyTask(list : adTaskType[]) {
		// 转成适配组件的对象
		let mes = adTaskUpdateMyTaskMes(list, pageMes.value.adMes.ad5NotTaskCategoryList)
		taskIdList.value = mes.idList
		taskList.value = mes.taskList
	}

	async function initTaskList() {
		// 任务数据的加载，这是一个异步函数，前面一定要加await
		await sdk.value.load();
	}

	function clickTask(id : string) {
		openAdBizId.value = id
	}

	defineExpose({ show, load })
</script>

<style lang="less" scoped>
	@import url("@/static/css/index.css");

	.indexMain {
		/* #ifdef H5 */
		height: calc(100vh - 50px);
		/* #endif */
		/* #ifndef H5 */
		height: 100vh;
		/* #endif */
		width: 100vw;
		background-size: 100% 100%;
		z-index: 1;
		position: relative;

		.indexMain-header {
			display: flex;
			align-items: center;
			padding: var(--padding);

			.indexMain-header-money {
				--heightHeader: 80rpx;
				margin-left: var(--padding);
				background-color: #fff;
				flex: 1;
				height: var(--heightHeader);
				border-radius: var(--heightHeader);
				padding: 0 var(--padding);
				display: flex;
				align-items: center;
				justify-content: space-between;

				.indexMain-header-money-text {
					display: flex;
					align-items: center;

					.indexMain-header-money-text-money {
						margin-top: 4rpx;
						color: var(--color3);
						font-size: var(--fontSize3);
						font-weight: bold;
					}
				}

				.indexMain-header-money-button {
					background-color: var(--color3);
					color: var(--colorText1);
					font-size: var(--fontSize);
					padding: 10rpx 20rpx;
					border-radius: var(--heightHeader);
				}
			}
		}

		.indexMain-button {
			z-index: 2;
			position: absolute;
			bottom: 120rpx;
			display: flex;
			align-items: center;
			justify-content: center;
			width: 100%;

			.indexMain-button-img {
				max-width: 80vw;
				height: 120rpx;
				animation: changeHeight 1.2s ease-in-out infinite;
			}

			@keyframes changeHeight {
				0% {
					height: 120rpx;
				}

				50% {
					height: 130rpx;
				}

				100% {
					height: 120rpx;
				}
			}
		}
	}

	.mask-index {
		position: relative;

		.mask-index-img {
			width: 80vw;
			max-height: 70vh;
			margin-bottom: var(--padding);
		}

		.mask-index-close {
			position: absolute;
			bottom: -110rpx;
			display: flex;
			align-items: center;
			justify-content: center;
			width: 100%;

		}

		.mask-index-img-button {
			z-index: 2;
			position: absolute;
			bottom: 80rpx;
			display: flex;
			align-items: center;
			justify-content: center;
			width: 100%;

			.mask-index-img-button-textButton-img {
				height: 80rpx;
				max-width: 100vw;
			}

			.mask-index-img-button-text {
				font-weight: bold;
				padding: 26rpx 0;
				width: 60vw;
				text-align: center;
				border-radius: 100rpx;
				font-size: var(--fontSize4);
				white-space: nowrap;
			}

			.mask-index-img-button-textButton {
				background-color: #FFF8CC;
				color: #FB2A1C;
			}

			.mask-index-img-button-textNull {
				color: #FFF8CC;
			}
		}
	}
</style>