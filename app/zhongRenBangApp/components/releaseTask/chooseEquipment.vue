<template>
	<view class="releaseTask-single-padding">
		<view class="releaseTask-single-header">
			<view class="releaseTask-single-header-title">
				支持设备
			</view>
		</view>
		<view class="releaseTask-single-mes taskTypeList">
			<view v-for="item in list" :key="item.name">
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
	import { idNameType } from "@/entities/app"
	import { isNull } from "@/api/public"

	const emit = defineEmits(['updateChoose'])
	let list = ref<idNameType[]>([{
		id: "0",
		name: "全部"
	}, {
		id: "1",
		name: "安卓"
	}, {
		id: "2",
		name: "苹果"
	}])
	const props = withDefaults(defineProps<{
		chooseId ?: string
	}>(), {
		chooseId: null
	})


	onMounted(() => {
		init()
	})

	async function init() {
		if (isNull(props.chooseId) && list.value.length > 0) {
			chooseItem(list.value[0].id)
		}
	}

	function chooseItem(id : string) {
		emit('updateChoose', id)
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