<template>
	<view class="releaseTask-single-padding">
		<view class="releaseTask-single-header">
			<view class="releaseTask-single-header-title">
				请选择类型
			</view>
			<view class="releaseTask-single-header-prompt" @click="toTypeDescription">
				<view class="releaseTask-single-header-prompt-icon iconfont icon-zhuyi">

				</view>
				类型说明
			</view>
		</view>
		<view class="releaseTask-single-mes taskTypeList">
			<view v-for="item in taskTypeList" :key="item.id">
				<chooseTaskChooseSingle :id="item.id" :name="item.name" :choose="props.chooseId==item.id"
					@updateId="chooseItem" />
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import chooseTaskChooseSingle from "@/components/releaseTask/chooseTaskChooseSingle.vue"
	import { onMounted, ref } from 'vue'
	import { getTaskTypeList } from '@/api/app'
	import { taskTypeType } from '@/entities/taskType'
	import { isNull, toRule } from "@/api/public"

	const emit = defineEmits(['updateChoose'])
	let taskTypeList = ref<taskTypeType[]>([])
	const props = withDefaults(defineProps<{
		chooseId ?: string
	}>(), {
		chooseId: null
	})

	onMounted(() => {
		init()
	})

	async function init() {
		let res = await getTaskTypeList()
		taskTypeList.value = res
		if(isNull(props.chooseId) && res.length > 0){
			chooseItem(res[0].id)
		}
	}

	function chooseItem(id : string) {
		emit('updateChoose', id)
	}

	function toTypeDescription() {
		toRule("taskTypeDescription")
	}
</script>

<style lang="less">
	@import url("@/static/css/releaseTask.css");

	.taskTypeList {
		display: grid;
		grid-template-columns: repeat(4, 1fr);
		grid-gap: var(--padding);
	}
</style>