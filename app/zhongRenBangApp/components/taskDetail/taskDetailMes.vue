<template>
	<view class="taskDetailMes">
		<view class="taskDetailMes-model">
			<view class="taskDetailMes-model-title">
				温馨提示
			</view>
			<view class="taskDetailMes-model-mes">
				<view class="taskDetailMes-model-mes-single" v-for="(item,index) in prompt" :key="item">
					{{index+1}}、{{item}}
				</view>
			</view>
		</view>
		<view class="taskDetailMes-model">
			<view class="taskDetailMes-model-title flexBetween">
				<view class="flexBetween-left">
					任务说明
				</view>
				<view class="flexBetween-right">
					{{mes.frequencyText}}
				</view>
			</view>
			<view class="taskDetailMes-model-mes">
				{{mes.projectDescription}}
			</view>
		</view>
		<view class="taskDetailMes-model">
			<view class="">
				<taskStep title="任务步骤" subTitle="（请参照以下步骤完成做单）" :list="mes.stepList" :type="props.type"
					@chooseImg="chooseImg" @textUpdate="textUpdate" />
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import taskStep from "@/components/releaseTask/taskStep.vue"
	import { ref } from "vue";
	import { taskStepUpdateTextType, userTaskType } from "@/entities/userTask";

	const emit = defineEmits(['chooseImg', 'textUpdate'])

	const props = withDefaults(defineProps<{
		mes : userTaskType
		type ?: string | number
	}>(), {
		type: null
	})

	const prompt = ref([
		"发现诱导私加，私下交易，发布同类平台任务，举报重赏。",
		"需要打钱投资的任务需谨慎，亏损自负。",
		"请先报名再做任务，否则无赏金。"
	])

	function chooseImg(index : number) {
		emit('chooseImg', index)
	}

	function textUpdate(data : taskStepUpdateTextType) {
		emit('textUpdate', data)
	}
</script>

<style lang="less">
	@import url("@/static/css/taskDetail.css");

	.taskDetailMes {

		.taskDetailMes-model {
			padding: var(--padding);

			.taskDetailMes-model-title {
				display: flex;
				flex-wrap: wrap;
				margin-bottom: var(--padding1);

				.taskDetailMes-model-subTitle {
					color: var(--colorText3);
					margin-left: var(--padding1);
				}
			}

			.taskDetailMes-model-mes {
				font-weight: bold;
				font-size: var(--fontSize);

			}

			.flexBetween {
				display: flex;
				align-items: center;
				justify-content: space-between;

				.flexBetween-right {
					font-size: var(--fontSize);
				}
			}

		}
	}
</style>