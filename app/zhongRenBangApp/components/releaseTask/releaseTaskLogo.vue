<template>
	<!-- 发布任务任务logo -->
	<view class="releaseTaskLogo releaseTask-single-padding">
		<view class="releaseTask-single-header">
			<view class="releaseTask-single-header-title">
				请上传任务图标
			</view>
		</view>
		<view class="releaseTask-single-mes">
			<view v-if="isNull(props.img)" class="chooseAndAddImg">
				<view class="chooseAndAddImg-null" @click="chooseImg">
					<view class="chooseAndAddImg-null-icon iconfont icon-xiangji">
			
					</view>
					<view class="chooseAndAddImg-null-text">
						添加图片
					</view>
				</view>
			</view>
			<view v-else class="">
				<image class="chooseAndAddImg-img" :src="props.img" mode="scaleToFill"
					@click="chooseImg">
				</image>
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import maskShowToastList from "@/components/myMask/maskShowToastList.vue"
	import { onMounted, ref } from "vue";
	import releaseTaskMesSingle from "@/components/releaseTask/releaseTaskMes/releaseTaskMesSingle.vue"
	import { keyValueType, mapListLabelListType } from "@/entities/app";
	import { isNotNull, isNull, showToast } from "@/api/public";
	import { taskLabelMes } from "@/entities/task";
	import { getTaskNumberOfRepetitionsMes } from "@/api/task";

	const props = withDefaults(defineProps<{
		img ?: string
	}>(), {
		
	})

	const emit = defineEmits(['chooseImg'])

	function chooseImg() {
		emit('chooseImg')
	}
</script>

<style lang="less">
	@import url("@/static/css/releaseTask.css");

	.releaseTaskLogo {
		
		.releaseTaskLogo-img{
			
		}
		
	}
</style>