<template>
	<view class="">
		<view class="taskDetail" v-if="data!=null">
			<scroll-view scroll-y="true" :class="data.status!='-1'?'pageMain':'pageMain1'">
				<taskDetailHeader :mes="data" />
				<taskDetailMes :type="type" :mes="data" @chooseImg="chooseImg" @textUpdate="textUpdate" />
			</scroll-view>
			<view class="pageBottom" v-if="data.status!='-1'">
				<view v-if="weChatService" class="pageBottom-single pageBottom-left" @click="showService">
					<view class="pageBottom-left-icon iconfont icon-lianxiren">
						联系客服
					</view>
				</view>
				<!-- 已经接了任务 -->
				<view v-if="data.registrationStatus=='1'"
					class="pageBottom-single pageBottom-right pageBottom-rightErr">
					{{data.registrationStatusText}}
				</view>
				<view v-else-if="type==3" class="pageBottom-single pageBottom-right pageBottom-rightSuccess"
					@click="toSubmitVerification">
					{{buttonText}}{{countdownToEndText}}
				</view>
				<!-- 未接任务 -->
				<view v-else class="pageBottom-single pageBottom-right"
					:class="data.status=='1'?'pageBottom-rightSuccess':'pageBottom-rightErr'" @click="toRegistration">
					{{buttonText}}
				</view>
			</view>
		</view>
		<maskShowToastList ref="maskRef" title="客服微信" :list="[weChatService]" minWidth="80">
			<template #contentBottom>
				<view class="maskShowToast-main-bottom">
					<view class="maskShowToast-main-bottom-single" @click="copyWechatService">
						复制微信号
					</view>
				</view>
			</template>
		</maskShowToastList>
	</view>
</template>

<script lang="ts" setup>
	import maskShowToastList from "@/components/myMask/maskShowToastList.vue"
	import taskDetailHeader from "@/components/taskDetail/taskDetailHeader.vue"
	import taskDetailMes from "@/components/taskDetail/taskDetailMes.vue"
	import { onLoad, onUnload } from "@dcloudio/uni-app"
	import { getTaskDetailById, registration } from "@/api/userTask"
	import { copyStr, isNotNull, isNull, secondsToFullTimeString, showModal, showToast, showToastAndNavigateBack } from "@/api/public"
	import { computed, ref } from "vue"
	import { taskStepUpdateTextType, userTaskType } from "@/entities/userTask"
	import { getWeChatService } from "@/api/app"
	import { getUserId } from "@/api/user"
	import {
		useOtherStore
	} from '@/stores/other'
	import { userTaskRegistrationSubmit, userTaskRegistrationUpload } from "@/api/userTaskRegistration"
	const otherStore = useOtherStore();

	const typeStatus = ref<number>(null)
	const data = ref<userTaskType>(null)
	const maskRef = ref()
	const weChatService = ref(null)

	const timeoutId = ref(null)
	const countdownToEnd = ref<number>(null)
	const countdownToEndText = computed(() => {
		// 倒计时
		if (countdownToEnd.value > 0) {
			return "（" + secondsToFullTimeString(countdownToEnd.value) + "）"
		}
	})

	// 可提交状态
	const type = computed(() => {
		if (isNotNull(typeStatus.value)) {
			return typeStatus.value
		}
		if (isNull(data.value.registrationId)) {
			// 未报名 或已过期
			return 2
		} else {
			// 已报名
			return 3
		}
	})

	onLoad(async (e : any) => {
		typeStatus.value = e.type
		otherStore.indexShowAdCountAdd()
		let id = e.id
		if (isNull(id)) {
			return showToastAndNavigateBack("参数丢失")
		}
		init(id)
	})

	onUnload(() => {
		clearInterval(timeoutId.value)
	})

	async function init(id : string) {
		let res = await getTaskDetailById(id)
		data.value = res
		if (res.countdownToEnd > 0) {
			setCountdownToEndMes(res.countdownToEnd)
		}
		let weChatServiceStr = await getWeChatService()
		if (isNotNull(weChatServiceStr)) {
			weChatService.value = weChatServiceStr
		}
	}

	function setCountdownToEndMes(num : number) {
		countdownToEnd.value = num
		timeoutId.value = setInterval(function () {
			if (countdownToEnd.value > 0) {
				countdownToEnd.value = countdownToEnd.value - 1
			} else {
				clearInterval(timeoutId.value)
			}
		}, 1000)
	}

	async function showService() {
		maskRef.value.show()
	}

	async function toSubmitVerification() {
		let showModelRes = await showModal("温馨提示", "请按照悬赏要求提交验证信息，乱提交一律封号！");
		if (!showModelRes) {
			return
		}
		let stepList = data.value.stepList
		// 验证
		for (let i = 0; i < stepList.length; i++) {
			let single = stepList[i]
			if (single.notNullText && isNull(single.text)) {
				return showToast("第" + (i + 1) + "步需按要求输入相应内容！")
			} else if (single.notNullImg && isNull(single.imgUserPath)) {
				return showToast("第" + (i + 1) + "步需要提交验证图，请上传后在提交！")
			}
		}
		// 提交
		for (let i = 0; i < stepList.length; i++) {
			let single = stepList[i]
			if (single.isUpdate) {
				// 有变更
				let res = await userTaskRegistrationUpload(single.imgUserPath, {
					id: null,
					registrationId: data.value.registrationId,
					taskStepId: single.id,
					textMes: single.text,
				})
				if (!res) {
					return;
				}
			}
		}
		let res = await userTaskRegistrationSubmit(data.value.registrationId);
		if (res) {
			showToast("提交成功等待审核", null, true)
			setTimeout(function(){
				init(data.value.id)
			},800)
		}
	}

	async function toRegistration() {
		if (data.value.status != '1' || data.value.isAuthor) {
			return
		}
		let res = await registration(data.value.id)
		if (res) {
			showToast("报名成功", null, true)
			setTimeout(function () {
				init(data.value.id)
			}, 500)
		}
	}

	const buttonText = computed(() => {
		let dataV = data.value
		if (isNotNull(dataV.registrationId)) {
			return '提交验证'
		} else if (dataV.isAuthor || dataV.status != '1') {
			return dataV.statusString
		} else {
			return '立即报名'
		}
	})


	function copyWechatService() {
		copyStr(weChatService.value)
	}

	function chooseImg(index : number) {
		uni.chooseImage({
			count: 1,
			success(e : any) {
				data.value.stepList[index].imgUserPath = e.tempFilePaths[0]
				data.value.stepList[index].isUpdate = true
			}
		})
	}

	function textUpdate(e : taskStepUpdateTextType) {
		data.value.stepList[e.index].text = e.value
		data.value.stepList[e.index].isUpdate = true
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/taskDetail.css");
	@import url("@/static/css/myPage.css");

	.pageMain1 {
		height: 100%;
	}



	.pageBottom-single {
		height: 100%;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.pageBottom-left {
		flex: 2;
		color: var(--colorText2);
	}

	.pageBottom-right {
		flex: 3;
		border-radius: var(--borderRadius);
		background-color: var(--color3);
		color: var(--colorText1);
	}

	.pageBottom-rightErr {
		background-color: var(--colorText3);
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
</style>