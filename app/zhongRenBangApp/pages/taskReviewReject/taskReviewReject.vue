<template>
	<view class="taskReviewReject pageMain">
		<scroll-view class="pageMain" scroll-y>
			<view class="pageMain-model pageMain-user">
				<taskRegistrationUserMes :mes="mes" />
			</view>
			<view class="pageMain-model">
				<textarea class="pageMain-model-text" :value="form.text" placeholder="请输入任务驳回原因" rows="10"
					maxlength="2000" @input="textUpdate"></textarea>
			</view>
			<view class="pageMain-model pageMain-model-img">
				<view class="pageMain-model-img-choose">
					<chooseImgSingle :img="form.img" @chooseImg="chooseImg" />
				</view>
				<view class="pageMain-model-img-text">
					提交审核后台数据便于快速处理，请上传后台数据截图!
				</view>
			</view>
			<view class="pageMain-model">
				<view class="pageMain-model-complaint" @click="updateComplaint">
					<view class="pageMain-model-complaint-icon iconfont "
						:class="form.isComplaint=='1'?'icon-xuanzhongduigou pageMain-model-complaint-iconChoose':'icon-weixuanzhongkuang'">

					</view>
					<view class="pageMain-model-complaint-text">
						是否投诉该用户
					</view>
				</view>
			</view>
		</scroll-view>
		<view class="pageBottom">
			<view class="pageBottom-single" @click="toSubmit">
				确定驳回
			</view>
		</view>
	</view>
</template>

<script setup lang="ts">
	import taskRegistrationUserMes from "@/components/taskRegistration/taskRegistrationUserMes.vue"
	import chooseImgSingle from "@/components/chooseImgSingle.vue"
	import { ref } from "vue"
	import { onLoad } from "@dcloudio/uni-app"
	import { getUserTaskReview, registrationReviewApprove, registrationReviewRejection } from "@/api/userTask"
	import { userTaskRegistrationReviewRejectionType, userTaskReviewType } from "@/entities/userTask"
	import { isNull, showModal, showToast, showToastAndNavigateBack } from "@/api/public"

	const mes = ref<userTaskReviewType>()

	const form = ref<userTaskRegistrationReviewRejectionType>({
		registrationId: null,
		text: null,
		img: null,
		isComplaint: "0",
		uploadImg: false
	})

	onLoad(() => {
		init()
	})

	function init() {
		let res = uni.getStorageSync("taskReviewReject")
		if (isNull(res)) {
			showToastAndNavigateBack("参数丢失")
		}
		// uni.removeStorageSync("taskReviewReject")
		mes.value = res
		form.value.registrationId = mes.value.registrationId
	}

	async function toSubmit() {
		if (isNull(form.value.text)) {
			return showToast("驳回原因不能为空")
		}
		let res = await registrationReviewRejection(form.value)
		if (res) {
			uni.setStorageSync('taskReviewRejectId', form.value.registrationId)
			showToastAndNavigateBack("操作成功")
		}
	}

	function chooseImg(img : string) {
		form.value.img = img
		form.value.uploadImg = true
	}

	function updateComplaint() {
		let n = form.value.isComplaint
		if (n == "1") {
			form.value.isComplaint = "0"
		} else {
			form.value.isComplaint = "1"
		}
	}

	function textUpdate(e : any) {
		form.value.text = e.detail.value
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/myPage.css");
	@import url("@/static/css/myPageModel.css");

	.taskReviewReject {

		.pageMain {

			.pageMain-model-text {
				width: 100%;
			}

			.pageMain-model-img {
				display: flex;

				.pageMain-model-img-text {
					margin-left: var(--padding2);
					font-size: var(--fontSize);
					color: var(--colorText3);
				}
			}

			.pageMain-model-complaint {
				display: flex;
				align-items: center;

				.pageMain-model-complaint-icon {
					// font-weight: bold;
				}

				.pageMain-model-complaint-iconChoose {
					color: var(--color3);
				}

				.pageMain-model-complaint-text {
					margin-left: var(--padding1);
					font-size: var(--fontSize);
				}
			}

		}

		.pageBottom {
			display: flex;
			align-items: flex-start;
			justify-content: center;

			.pageBottom-single {
				border-radius: var(--borderRadius);
				width: calc(100% - var(--padding) - var(--padding));
				height: calc(100% - var(--padding));
				// padding: var(--padding1);
				display: flex;
				align-items: center;
				justify-content: center;
				background-color: var(--color3);
				color: var(--colorText1);
				// flex: 1;
			}
		}
	}
</style>