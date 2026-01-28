<template>
	<view class="taskStep ">
		<view class="releaseTask-single-header">
			<view class="releaseTask-single-header-title">
				{{props.title}}
				<view class="releaseTask-single-header-title-remark">
					{{props.subTitle}}
				</view>
			</view>
		</view>
		<view class="taskStep-list">
			<view class="taskStep-list-single" v-for="(item,index) in list" :key="index">
				<taskStepSingleMes :mes="item" :index="index" :type="props.type" @chooseImg="chooseImg"
					@textUpdate="textUpdate" @edit="edit" @del="del" @moveUp="moveUp" @moveDown="moveDown" />
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { taskStepUpdateTextType, taskStepAddType } from "@/entities/userTask";
	import { showToast } from "@/api/public";
	import taskStepSingleMes from "@/components/releaseTask/taskStep/taskStepSingleMes.vue"

	const emit = defineEmits(['chooseImg', 'textUpdate', 'edit', 'moveUp', 'moveDown', 'del'])
	const props = withDefaults(defineProps<{
		title ?: string
		subTitle ?: string
		list : taskStepAddType[] | null
		// 当前模式：0发布模式；1预览模式；2未报名预览；3已报名
		type : string | number
	}>(), {
		list: () => {
			return []
		},
		type: null,
		title: null,
		subTitle: null,
	})

	function chooseImg(index : number) {
		emit('chooseImg', index)
	}

	function textUpdate(mes : taskStepUpdateTextType) {
		emit('textUpdate', mes)
	}

	function edit(index : number) {
		emit('edit', index)
	}

	function moveUp(index : number) {
		emit('moveUp', index)
	}

	function moveDown(index : number) {
		emit('moveDown', index)
	}

	function del(index : number) {
		emit('del', index)
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");

	.taskStep {
		.releaseTask-single-header-title {
			display: flex;

			.releaseTask-single-header-title-remark {
				margin-left: var(--padding2);
				color: var(--colorText3);
			}
		}

		.taskStep-list {
			.taskStep-list-single {
				margin-top: var(--padding);
			}
		}
	}
</style>