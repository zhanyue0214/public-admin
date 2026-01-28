<template>
	<view class="userBalanceLog ">
		<view class="pageBottom">
			<view class="pageBottom-single" :class="pageParam.mes==item.id?'pageBottom-singleChoose':''"
				v-for="item in typeList" :key="item.name" @click="updateType(item.id)">
				{{item.name}}
			</view>
		</view>
		<scroll-view scroll-y class="pageMain" @scrolltolower="getMore">
			<template v-if="pageMes.records.length>0">
				<view class="userBalanceLog-single" v-for="item in pageMes.records" :key="item.id">
					<userBalanceLogSingle :mes="item" />
				</view>
			</template>
			<listNull v-else />
		</scroll-view>
	</view>
</template>

<script setup lang="ts">
	import listNull from "@/components/listNull.vue"
	import userBalanceLogSingle from "@/components/userBalanceLog/userBalanceLogSingle.vue"
	import {
		onMounted,
		ref
	} from 'vue';
	import {
		pageListMesType,
		pageParamType
	} from "@/entities/app"
	import {
		pageSelect
	} from '@/api/userBalanceLog';

	const typeList = ref([
		{
			id: "0",
			name: "全部"
		}, {
			id: "1",
			name: "增加"
		}, {
			id: "2",
			name: "减少"
		},
	])

	const pageParam = ref<pageParamType>({
		pageNum: 0,
		mes: "0"
	})

	const pageMes = ref<pageListMesType>({
		pages: 1,
		records: [],
		total: 0
	})

	onMounted(() => {
		init()
	})

	function init() {
		pageParam.value.pageNum = 0
		pageMes.value.pages = 1
		pageMes.value.records = []
		getMore()
	}

	async function getMore() {
		if (pageMes.value.pages <= pageParam.value.pageNum) {
			return
		}
		pageParam.value.pageNum = pageParam.value.pageNum + 1
		let res = await pageSelect(pageParam.value)
		let list = pageMes.value.records
		pageMes.value = {
			...res,
			records: [...list, ...res.records]
		}
	}

	function updateType(e : string) {
		pageParam.value.mes = e
		init()
	}
</script>

<style lang="less">
	@import url("@/static/css/myPage.css");
	@import url("@/static/css/myTaskListPage.css");

	.userBalanceLog {
		.pageBottom {
			display: flex;

			.pageBottom-single {
				flex: 1;
				color: var(--color1);
			}

			.pageBottom-singleChoose {
				color: var(--colorText1);
				background-color: var(--color1);
			}

		}
	}
</style>