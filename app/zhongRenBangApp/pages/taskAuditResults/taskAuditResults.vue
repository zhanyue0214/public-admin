<template>
	<view class="taskAuditResults">
		<taskReviewSingle :mes="mes" />
		<!-- {{mes}} -->
	</view>
</template>

<script setup lang="ts">
	import taskReviewSingle from "@/components/taskReceive/taskReviewSingle.vue"
	import { onLoad } from "@dcloudio/uni-app"
	import { isNull, showToastAndNavigateBack } from "@/api/public";
	import { getAuditResults } from "@/api/userTaskRegistration";
	import { ref } from "vue";
	import { userTaskReviewType } from "@/entities/userTask";

	const mes = ref<userTaskReviewType>()

	onLoad((e : any) => {
		let id = e.id
		if (isNull(id)) {
			showToastAndNavigateBack("参数丢失")
		}
		init(id)
	})

	async function init(id : string) {
		let res = await getAuditResults(id)
		mes.value = res
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/myPage.css");
	@import url("@/static/css/myPageModel.css");

	.taskAuditResults {
		// background-color: aliceblue;
	}
</style>