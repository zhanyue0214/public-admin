<template>
	<view class="indexTask">
		<view class="indexTask-type">
			<template v-for="item in typeList" :key="item.type">
				<view v-if="item.hiddenModel.indexOf(modelType)==-1" class="indexTask-type-single"
					:class="chooseType == item.type?'indexTask-type-single-choose':''" @tap="updateType(item)">
					{{item.name}}
				</view>
			</template>
		</view>
		<scroll-view class="indexTask-list" scroll-y :refresher-triggered="refresherTriggered" @scrolltolower="getMore"
			@refresherrefresh="initList" :refresher-enabled="refresherEnabledStatus">
			<template v-if="chooseType == 0 || chooseType == 2">
				<view class="indexTask-list-single" v-for="item in pageMes.rows" :key="item.id">
					<indexTaskSingle :mes="item" />
				</view>
			</template>
			<myAdTesk v-if="showAdTask" />
			<listNull v-if="chooseType==2 && pageMes.rows.length == 0" paddingTop="10" iconSize="150" />
		</scroll-view>
	</view>
</template>

<script lang="ts" setup>
	import listNull from "@/components/listNull.vue"
	import myAdTesk from "@/components/ad/myAdTesk.vue"
	import indexTaskSingle from "@/components/index/indexTask/indexTaskSingle.vue"
	import { computed, onMounted, ref } from "vue";
	import { taskType } from "@/entities/task"
	import { pageListMes2Type, pageListMesType, pageParamType } from "@/entities/app";
	import { getModelType, getUserTaskList } from "@/api/app";
	const typeList = ref<typeListType[]>([
		{
			name: "全部任务",
			type: 0,
			hiddenModel: []
		}, {
			name: "高佣任务",
			type: 2,
			hiddenModel: ["3"]
		},
	])

	type typeListType = {
		name : string
		type : number
		hiddenModel : string[]
	}

	const pageParam = ref<pageParamType>({
		pageNum: 0
	})


	const pageMes = ref<pageListMes2Type>({
		rows: [],
		total: -1
	})

	const refresherEnabledStatus = ref(false)

	const chooseType = ref(0)
	const modelType = ref("1")
	const refresherTriggered = ref(false)

	const showAdTask = computed(() => {
		return chooseType.value == 0 || chooseType.value == 1
	})

	onMounted(async () => {
		modelType.value = await getModelType()
		initList()
	})

	function updateType(e : typeListType) {
		chooseType.value = e.type
		if (showAdTask.value) {
			// 展示广告任务
			refresherTriggered.value = true
		}
		initList()
	}

	function initList() {
		refresherEnabledStatus.value = false
		refresherTriggered.value = true
		pageParam.value.pageNum = 0
		pageMes.value = {
			total: -1,
			rows: []
		}
		getMore()
	}

	async function getMore() {
		if (modelType.value == "1" && (chooseType.value == 0 || chooseType.value == 2)) {
			// 自定义任务
			if (pageMes.value.total != -1 && pageMes.value.total <= pageMes.value.rows.length) {
				return
			}
			pageParam.value.pageNum = pageParam.value.pageNum + 1
			let res = await getUserTaskList(pageParam.value)
			res.rows = [...pageMes.value.rows, ...res.rows]
			pageMes.value = res
		}
		setTimeout(function () {
			refresherTriggered.value = false
		}, 50)
		refresherEnabledStatus.value = true
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/index.css");
	@import url("@/static/css/myPage.css");

	.indexTask {
		.indexTask-type {
			height: var(--heightTaskType);
			display: flex;
			align-items: center;
			font-weight: 700;
			margin-bottom: var(--padding);

			.indexTask-type-single {
				margin-right: 50rpx;
			}

			.indexTask-type-single {
				// color: var(--colorText2);
			}

			.indexTask-type-single-choose {
				color: var(--color1);
			}

		}

		.indexTask-list {
			.indexTask-list-single {
				margin-bottom: var(--padding2);
			}

			.indexTask-list-single:last-child {
				margin-bottom: 0;
			}
		}
	}
</style>