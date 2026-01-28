<template>
	<view class="taskReview pageMain">
		<view class="taskReview-mes" v-if="list.length > 0">
			<scroll-view class="pageMain" scroll-y>
				<taskReviewSingle :mes="list[showIndex]" />
			</scroll-view>
			<view class="pageBottom">
				<view class="pageBottom-single" @click="review(true)">
					<view class="pageBottom-single-icon iconfont icon-tongguo">

					</view>
					<view class="pageBottom-single-text">
						通过
					</view>
				</view>
				<view class="pageBottom-single pageBottom-single2" @click="review(false)">
					<view class="pageBottom-single-icon iconfont icon-butongguo">

					</view>
					<view class="pageBottom-single-text">
						不通过
					</view>
				</view>
				<view class="pageBottom-single" @click="toNext">
					<view class="pageBottom-single-text">
						下一个
					</view>
					<view class="pageBottom-single-icon iconfont icon-xiayige">

					</view>
				</view>
			</view>
		</view>
		<listNull v-else text="你的待审任务为空" />
	</view>
</template>

<script setup lang="ts">
	import listNull from "@/components/listNull.vue"
	import taskReviewSingle from "@/components/taskReceive/taskReviewSingle.vue"
	import { ref } from "vue"
	import { onLoad, onShow } from "@dcloudio/uni-app"
	import { getUserTaskReview, registrationReviewApprove } from "@/api/userTask"
	import { userTaskReviewType } from "@/entities/userTask"
	import { isNotNull, isNull, showModal, showToast } from "@/api/public"

	onLoad((e : any) => {
		let id = e.id
		init(id)
	})

	onShow(() => {
		let removeId = uni.getStorageSync("taskReviewRejectId")
		if (isNotNull(removeId)) {
			uni.removeStorageSync("taskReviewRejectId")
			removeListById(removeId)
		}
	})

	const list = ref<userTaskReviewType[]>([])
	const showIndex = ref<number>(0)

	async function init(id : string) {
		let res = await getUserTaskReview(id)
		list.value = res
	}

	function removeListById(removeId : string) {
		if (isNull(removeId)) {
			return
		}
		for (let i = 0; i < list.value.length; i++) {
			let single = list.value[i]
			if (single.registrationId == removeId) {
				list.value.splice(i, 1)
				showIndex.value = showIndex.value - 1
				toNext()
				break;
			}
		}
	}

	// 审核
	async function review(status : boolean) {
		let single = list.value[showIndex.value]
		if (status) {
			let moedelRes = await showModal("温馨提示", "确认通过此用户提凭证？")
			if (moedelRes) {
				let res = await registrationReviewApprove(single.registrationId)
				uni.setStorageSync("flushTaskReleaseList", true)
				if (res) {
					removeListById(single.registrationId)
				}
			}
		} else {
			uni.setStorageSync("taskReviewReject", single)
			uni.navigateTo({
				url: "/pages/taskReviewReject/taskReviewReject"
			})
		}
	}

	// 下一个
	function toNext() {
		if (list.value.length == 0) {
			return;
		}
		if (showIndex.value < list.value.length - 1) {
			showIndex.value = showIndex.value + 1
		} else {
			showToast("没有更多的任务了，自动回到第一个")
			showIndex.value = 0
		}
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/myPage.css");
	@import url("@/static/css/myPageModel.css");

	.taskReview-mes {
		.pageBottom {
			display: flex;
			--fontSize: 30rpx;

			.pageBottom-single {
				flex: 1;
				background-color: var(--color3);
				color: var(--colorText1);
				display: flex;
				align-items: center;
				font-size: var(--fontSize);

				.pageBottom-single-icon {
					margin: 0 var(--padding1);
					font-size: var(--fontSize);
				}
			}

			.pageBottom-single2 {
				background-color: transparent;
				color: #000;
			}
		}
	}
</style>