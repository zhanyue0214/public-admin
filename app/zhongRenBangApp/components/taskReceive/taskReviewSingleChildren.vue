<template>
	<view class="taskReviewSingleChildren">
		<view class="taskReviewSingleChildren-title">
			<view class="taskReviewSingleChildren-title-index">
				{{index}}
			</view>
			<view class="taskReviewSingleChildren-title-text">
				{{mes.instructions}}
			</view>
		</view>
		taskReviewSingleChildren
		{{mes}}
	</view>
</template>

<script lang="ts" setup>
	import taskRegistrationUserMes from "@/components/taskRegistration/taskRegistrationUserMes.vue"
	import { userTaskReviewchildrenType } from '@/entities/userTask';

	const props = withDefaults(defineProps<{
		mes : userTaskReviewchildrenType
		index : number
	}>(), {

	})
</script>

<style lang="less" scoped>
	.taskReviewSingleChildren {
		.taskReviewSingleChildren-title {
			display: flex;
			align-items: center;
			flex-wrap: wrap;

			.taskReviewSingleChildren-title-index {
				// height: ;
			}

			.taskReviewSingleChildren-title-text {}
		}
	}
</style>