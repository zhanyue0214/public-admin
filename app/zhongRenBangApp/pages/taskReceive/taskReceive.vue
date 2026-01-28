<template>
	<view class="taskReceive">
		<view class="pageBottom">
			<view class="pageBottom-single" :class="item.id == pageParam.status?'pageBottom-singleChoose':''"
				v-for="item in statusMes.list" :key="item.id" @click="updateType(item)">
				{{item.name}}
			</view>
		</view>
		<scroll-view class="pageMain" scroll-y @scrolltolower="getMore" :refresher-enabled="refresherEnabled"
			:refresher-triggered="refresherTriggeredStatus" @refresherrefresh="init">
			<template v-if="pageMes.rows.length > 0">
				<view class="pageMain-list">
					<view class="pageMain-list-single" v-for="(item,index) in pageMes.rows" :key="item.id">
						<taskReceiveSingle :mes="item" :index="index" :iconMes="userTaskTypeMes.map[item.type]"
							@init="init" @updateStatus="updateStatus" />
					</view>
				</view>
			</template>
			<listNull v-else />
		</scroll-view>
	</view>
</template>

<script setup lang="ts">
	import listNull from "@/components/listNull.vue"
	import taskReceiveSingle from "@/components/taskReceive/taskReceiveSingle.vue"
	import { onMounted, ref, watch } from 'vue';
	import { idNameType, mapListType, pageListMes2Type } from '@/entities/app';
	import { listByStatusType } from '@/entities/userTask';
	import { getUserTaskRegistrationStatusMes, listByStatus } from '@/api/userTaskRegistration';
	import { getTaskTypeMes } from "@/api/app";
	import { giveUpReturnType } from "@/entities/userTaskRegistration";

	const statusMes = ref<mapListType>({
		list: [],
		map: {}
	})

	const pageMes = ref<pageListMes2Type>({
		rows: [],
		total: -1
	})

	const pageParam = ref<listByStatusType>({
		pageNum: 0,
		status: null
	})

	const userTaskTypeMes = ref<mapListType>({
		map: {},
		list: []
	})

	const refresherTriggeredStatus = ref(false)

	const refresherEnabled = ref(false)

	watch(() => pageParam.value.status, () => {
		init()
	})

	onMounted(async () => {
		userTaskTypeMes.value = await getTaskTypeMes()
		statusMes.value = getUserTaskRegistrationStatusMes()
		if (statusMes.value.list.length > 0) {
			pageParam.value.status = statusMes.value.list[0].id
		}
	})

	function init() {
		refresherEnabled.value = false
		refresherTriggeredStatus.value = true
		pageParam.value.pageNum = 0
		pageMes.value = {
			rows: [],
			total: -1
		}
		getMore()
	}

	async function getMore() {
		if (pageMes.value.total != -1 && pageMes.value.total <= pageMes.value.rows.length) {
			return
		}
		pageParam.value.pageNum = pageParam.value.pageNum + 1
		let res = await listByStatus(pageParam.value)
		res.rows = [...pageMes.value.rows, ...res.rows]
		pageMes.value = res
		refresherEnabled.value = true
		setTimeout(function () {
			refresherTriggeredStatus.value = false
		}, 50)
	}

	function updateType(e : idNameType) {
		pageParam.value.status = e.id
	}

	function updateStatus(e : any) {
		let index = e.index
		let mes = e.mes as giveUpReturnType
		pageMes.value.rows[index].status = mes.status
		pageMes.value.rows[index].statusText = mes.statusText
	}
</script>

<style lang="less">
	@import url("@/static/css/myPage.css");

	.pageMain-list-single {
		padding: var(--padding) 0;
		border-bottom: 1rpx solid var(--colorText4);
	}

	.pageMain-list-single:last-child {
		border-bottom: 0;
	}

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
</style>