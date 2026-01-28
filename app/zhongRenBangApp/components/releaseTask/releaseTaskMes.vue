<template>
	<!-- 发布任务信息表达 -->
	<view class="releaseTaskMes">
		<template v-for="item in props.keyList" :key="item.key">
			<releaseTaskMesSingle :label="item.label" :myType="item.type" :myKey="item.key"
				:placeholder="item.placeholder" :maxlength="item.maxlength" :bottomRemark="item.bottomRemark"
				:myValue="props.form[item.key]" :numberOfRepetitionsMes="props.form.numberOfRepetitionsMes"
				:min="item.min" @updateMes="updateMes">
				<template v-if="item.showRight==1" #right>
					<view
						class="releaseTaskMesSingle-right releaseTaskMesSingle-rightIcon iconfont icon-wenhao-xianxingyuankuang"
						@click="showPromptProjectTitle">
					</view>
				</template>
				<template v-else-if="item.showRight==2" #rightPicker>
					<view class="releaseTaskMesSingle-right releaseTaskMesSingle-rightIcon iconfont icon-gengduo">
					</view>
				</template>
				<template v-if="item.type==3" #bottom>
					<view class="releaseTaskMesSingle-main releaseTaskMesSingle-main2">
						<view class="releaseTaskMesSingle-label">
							重复次数
						</view>
						<view class="releaseTaskMesSingle-value">
							<picker mode="selector" :range="numberOfRepetitionsMes.labelList"
								@change="pickerChange(numberOfRepetitionsMes,$event)">
								<view class="releaseTaskMesSingle-value-picker">
									<view v-if="isNotNull(props.form.numberOfRepetitions)">
										{{numberOfRepetitionsMes.map[props.form.numberOfRepetitions]}}
									</view>
									<slot name="rightPicker"></slot>
								</view>
							</picker>
						</view>
						<view class="releaseTaskMesSingle-right releaseTaskMesSingle-rightIcon iconfont icon-gengduo">
						</view>
					</view>
				</template>
			</releaseTaskMesSingle>
		</template>
		<maskShowToastList ref="maskRef" :title="projectTitleMask.title" :list="projectTitleMask.list">

		</maskShowToastList>
	</view>
</template>

<script lang="ts" setup>
	import maskShowToastList from "@/components/myMask/maskShowToastList.vue"
	import { onMounted, ref } from "vue";
	import releaseTaskMesSingle from "@/components/releaseTask/releaseTaskMes/releaseTaskMesSingle.vue"
	import { keyValueType, mapListLabelListType } from "@/entities/app";
	import { isNotNull, isNull, showToast } from "@/api/public";
	import { taskLabelMes } from "@/entities/task";
	import { getTaskNumberOfRepetitionsMes } from "@/api/task";

	const props = withDefaults(defineProps<{
		form : any
		keyList : taskLabelMes[]
	}>(), {
		form: () => {
			return {}
		},
		keyList: () => {
			return []
		}
	})

	const numberOfRepetitionsMes = ref<mapListLabelListType>({
		map: {},
		list: [],
		labelList: []
	})

	onMounted(() => {
		numberOfRepetitionsMes.value = getTaskNumberOfRepetitionsMes()
		if (isNull(props.form.numberOfRepetitions) && numberOfRepetitionsMes.value.list.length > 0) {
			updateMes({
				key: 'numberOfRepetitions',
				value: numberOfRepetitionsMes.value.list[0].value
			})
		}

	})

	const emit = defineEmits(['updateMes'])
	const maskRef = ref()
	// const keyList = ref([
	// 	{
	// 		label: "项目名称",
	// 		type: 1,
	// 		key: "projectName",
	// 		maxlength: 200,
	// 		placeholder: "请输入项目名"
	// 	}, {
	// 		label: "项目标题",
	// 		type: 1,
	// 		key: "projectTitle",
	// 		maxlength: 200,
	// 		placeholder: "请输入项目标题",
	// 		showRight: 1
	// 	}, {
	// 		label: "项目说明",
	// 		type: 1,
	// 		key: "projectDescription",
	// 		maxlength: 2000,
	// 		placeholder: "请输入项目说明",
	// 	}, {
	// 		label: "接单限时",
	// 		type: 2,
	// 		key: "limitedTime",
	// 		bottomRemark: "若超时未提交，自动释放名额！",
	// 		showRight: 2
	// 	}, {
	// 		label: "审核时间",
	// 		type: 2,
	// 		key: "reviewTime",
	// 		bottomRemark: "若未按时审核，将自动通过！",
	// 		showRight: 2
	// 	}, {
	// 		label: "做单次数",
	// 		type: 3,
	// 		key: "frequencyType",
	// 	}
	// ])

	const projectTitleMask = ref({
		title: "任务标题说明",
		list: [
			"1、标题需简明扼要描述任务关键信息，有助于接单人高效做单；",
			"2、合成类，试玩类单，标题必须明确任务要求(如:下载试玩提现1元，合成养龙 20级...等);",
			"3、标题严禁虚假、夸大...等不实宣传,",
			"4、标题仅用于做单说明，严禁作为验收是否合格的标准;"
		]
	})

	function pickerChange(mes : mapListLabelListType, e : any) {
		let list = mes.list
		let single = list[e.detail.value]
		updateMes({
			key: 'numberOfRepetitions',
			value: single.value
		})
	}

	function updateMes(e : keyValueType) {
		emit('updateMes', e)
	}

	// 项目标题提示
	function showPromptProjectTitle() {
		maskRef.value.show();
	}
</script>

<style lang="less">
	@import url("@/static/css/releaseTask.css");

	.releaseTaskMesSingle-right {
		margin-left: var(--padding1);
	}

	.releaseTaskMesSingle-rightIcon {
		color: var(--colorText3);
		margin-left: var(--padding1);
		margin-top: 4rpx;
	}
</style>