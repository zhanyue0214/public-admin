<template>
	<view class="taskReviewSingle" v-if="isNotNull(props.mes)">
		<view class="pageMain-model">
			<taskRegistrationUserMes :mes="mes" />
		</view>
		<view class="pageMain-model" v-if="isNotNull(mes.reasonForRejection) || isNotNull(mes.reasonForImg)">
			<view class="pageMain-model-reason">
				<view class="pageMain-model-reason-title" v-if="isNotNull(mes.reasonForRejection)">
					<span> 驳回原因：<span class="pageMain-model-reason-title-color">{{mes.reasonForRejection}}</span></span>
				</view>
				<image class="pageMain-model-reason-img"
					:class="isNotNull(mes.reasonForRejection)?'pageMain-model-reason-imgMaginTop':''"
					v-if="isNotNull(mes.reasonForImg)" :src="mes.reasonForImg" mode="widthFix"
					@click="seeImg(mes.reasonForImg)"></image>
			</view>
		</view>
		<view class="pageMain-model">
			<view class="" v-for="(item,index) in mes.childrenList" :key="item.id">
				<!-- <taskReviewSingleChildren :mes="item" :index="(index + 1)" /> -->
				<taskStepSingle :index="index + 1" :text="item.instructions">
					<template #content>
						<view class="pageMain-model-main">
							<view v-if="isNotNull(item.textMes)" class="">
								{{item.textMes}}
							</view>
							<view v-if="isNotNull(item.imgPath)" class="">
								<image class="pageMain-model-img" :src="item.imgPath" mode="widthFix"
									@click="seeImg(item.imgPath)" />
							</view>
						</view>
					</template>
				</taskStepSingle>
			</view>

			<!-- <taskRegistrationUserMes :mes="mes" /> -->
		</view>
	</view>
</template>

<script lang="ts" setup>
	import taskStepSingle from "@/components/taskDetail/taskStepSingle.vue"
	import taskRegistrationUserMes from "@/components/taskRegistration/taskRegistrationUserMes.vue"
	import taskReviewSingleChildren from "@/components/taskReceive/taskReviewSingleChildren.vue"
	import { userTaskReviewType } from '@/entities/userTask';
	import { isNotNull } from "@/api/public";


	const props = withDefaults(defineProps<{
		mes ?: userTaskReviewType
	}>(), {
	})

	function seeImg(img : string) {
		uni.previewImage({
			urls: [img],
		})
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/myPage.css");
	@import url("@/static/css/myPageModel.css");

	.taskReviewSingle {
		background-color: var(--colorBg);

		.pageMain-model-main {
			margin: var(--padding2) 0;
			max-width: 100%;
			overflow: auto;

			.pageMain-model-img {
				width: 250rpx;
			}
		}

		.pageMain-model-reason {
			.pageMain-model-reason-title {

				// display: flex;
				.pageMain-model-reason-title-color {
					color: var(--color1);
				}


			}

			.pageMain-model-reason-img {
				width: 250rpx;
			}

			.pageMain-model-reason-imgMaginTop {
				margin-top: var(--padding);
			}
		}
	}
</style>