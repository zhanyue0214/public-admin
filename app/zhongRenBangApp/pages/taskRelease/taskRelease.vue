<template>
	<view class="taskMain">
		<view class="pageBottom">
			<view class="pageBottom-single" :class="item.value == pageParam.status?'pageBottom-singleChoose':''"
				v-for="item in statusMes.list" :key="item.value" @click="updateType(item)">
				{{item.label}}
			</view>

		</view>
		<scroll-view class="pageMain" scroll-y @scrolltolower="getMore">
			<template v-if="pageMes.records.length > 0">
				<view class="pageMain-list">
					<view class="pageMain-list-single" v-for="item in pageMes.records" :key="item.id">
						<taskReleaseSingle :mes="item" :iconMes="userTaskTypeMes.map[item.type]" @init="init" />
					</view>
				</view>
			</template>
			<listNull v-else />
			<view class="pageMain-add" @click="toAdd">
				<view class="pageMain-add-icon iconfont icon-jia1">

				</view>
			</view>
		</scroll-view>
		<!-- 我的发布 -->
		<!-- <view class="taskMain-button" @click="toReleaseTask">
			{{发布悬赏}}
		</view> -->
	</view>
</template>

<script setup lang="ts">
	import listNull from "@/components/listNull.vue"
	import taskReleaseSingle from "@/components/taskRelease/taskReleaseSingle.vue"
	import { onShow } from "@dcloudio/uni-app"
	import { onMounted, ref, watch } from 'vue';
	import { idNameType, labelValueType, mapListType, pageListMesType } from '@/entities/app';
	import { listByStatus } from '@/api/userTask';
	import { listByStatusType } from '@/entities/userTask';
	import { getTaskTypeMes, getUserTaskStatusList } from "@/api/app";
	import { isNotNull } from "@/api/public";

	const statusMes = ref<mapListType>({
		list: [],
		map: {}
	})

	const pageMes = ref<pageListMesType>({
		current: 0,
		pages: 0,
		records: [],
		total: 0
	})

	const pageParam = ref<listByStatusType>({
		pageNum: 0,
		status: null
	})

	const userTaskTypeMes = ref<mapListType>({
		map: {},
		list: []
	})

	watch(() => pageParam.value.status, () => {
		init()
	})

	onShow(() => {
		let res = uni.getStorageSync('flushTaskReleaseList')
		if (isNotNull(res)) {
			uni.removeStorageSync('flushTaskReleaseList')
			init()
		}
	})

	onMounted(async () => {
		userTaskTypeMes.value = await getTaskTypeMes()
		statusMes.value = await getUserTaskStatusList()
		if (statusMes.value.list.length > 0) {
			pageParam.value.status = statusMes.value.list[0].value
		}
	})

	function init() {
		pageParam.value.pageNum = 0
		pageMes.value = {
			pages: 1,
			records: [],
			total: 0
		}
		getMore()
	}

	async function getMore() {
		if (pageMes.value.pages <= pageParam.value.pageNum) {
			return
		}
		pageParam.value.pageNum = pageParam.value.pageNum + 1
		let res = await listByStatus(pageParam.value)
		res.records = [...pageMes.value.records, ...res.records]
		pageMes.value = res
	}

	function toReleaseTask() {
		uni.navigateTo({
			url: "/pages/releaseTask/releaseTask"
		})
	}

	function updateType(e : labelValueType) {
		if (pageParam.value.status != e.value) {
			pageParam.value.status = e.value
		} else {
			init()
		}

	}

	function toAdd() {
		uni.navigateTo({
			url: "/pages/releaseTask/releaseTask"
		})
	}
</script>

<style lang="less">
	@import url("@/static/css/myPage.css");
	@import url("@/static/css/myTaskListPage.css");

	.pageBottom {
		display: flex;

		.pageBottom-single {
			flex: 1;
			margin: var(--padding1);
		}

		.pageBottom-singleChoose {
			color: var(--color3);
			z-index: 1;
			border-bottom: 4rpx solid var(--color3);
		}

	}

	.pageMain {
		position: relative;

		.pageMain-list {
			padding: var(--padding) 0;

			.pageMain-list-single {
				// margin-top: var(--padding);
				border-bottom: 1rpx solid var(--colorText4);
				padding: var(--padding2) var(--padding);
			}

			.pageMain-list-single:first-child {
				padding-top: 0;
			}

			.pageMain-list-single:last-child {
				border-bottom: 0;
				padding-bottom: 0;
			}
		}

		.pageMain-add {
			--addSize: 120rpx;
			position: fixed;
			right: var(--padding);
			bottom: var(--padding);
			height: var(--addSize);
			width: var(--addSize);
			border-radius: var(--addSize);
			color: var(--colorText1);
			background-color: var(--color1);
			display: flex;
			align-items: center;
			justify-content: center;

			.pageMain-add-icon {
				font-size: calc(var(--addSize) * 0.5);
			}
		}

	}

	.pageMain1 {
		// background-color: aqua;
		height: 200vh;
	}
</style>