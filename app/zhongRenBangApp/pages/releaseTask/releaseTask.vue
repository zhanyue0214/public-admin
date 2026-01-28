<template>
	<view class="releaseTask" v-if="form!=null">
		<scroll-view scroll-y="true" class="releaseTaskMain pageMain">
			<view class="releaseTask-single">
				<releaseTaskLogo :img="form.img" @chooseImg="chooseLogoImg" />
			</view>
			<view class="releaseTask-single">
				<chooseTaskType @updateChoose="updateType" :chooseId="form.type" />
			</view>
			<view class="releaseTask-single">
				<chooseEquipment @updateChoose="updateEquipment" :chooseId="form.equipment" />
			</view>
			<view class="releaseTask-single">
				<releaseTaskMes :keyList="keyList" :form="form" @updateChoose="updateEquipment"
					:chooseId="form.equipment" @updateMes="updateMesByKey" />
			</view>
			<view class="releaseTask-single">
				<releaseTaskMes :keyList="keyMoneyList" :form="form" @updateChoose="updateEquipment"
					:chooseId="form.equipment" @updateMes="updateMesByKey" />
			</view>
			<view class="releaseTask-single releaseTask-single-padding">
				<taskStep :type="0" :list="form.stepList" title="做单步骤" subTitle="(建议网址和二维码放在第一步)" @chooseImg="chooseImg"
					@textUpdate="textUpdate" @edit="edit" @del="del" @moveUp="moveUp" @moveDown="moveDown" />
			</view>
			<view class="releaseTask-single">
				<taskStepAdd @updateMes="updateStepMes" ref="taskStepAddRef" />
			</view>
			<view class="releaseTask-single">
				<!-- 发布任务 -->
				<taskStepBottom :ruleStatus="ruleStatus" @updateRuleStatus="updateRuleStatus" />
			</view>
		</scroll-view>
		<view class="pageBottom">
			<view class="pageBottom-single pageBottom-left" @click="toPreview">
				<view class="pageBottom-left-icon iconfont icon-print-view">

				</view>
				<view class="">
					预览
				</view>
			</view>
			<view class="pageBottom-single pageBottom-right" @click="toRelease">
				申请发布
			</view>
		</view>
	</view>
</template>

<script setup lang="ts">
	import releaseTaskLogo from "@/components/releaseTask/releaseTaskLogo.vue"
	import chooseTaskType from "@/components/releaseTask/chooseTaskType.vue"
	import chooseEquipment from "@/components/releaseTask/chooseEquipment.vue"
	import releaseTaskMes from "@/components/releaseTask/releaseTaskMes.vue"
	import taskStep from "@/components/releaseTask/taskStep.vue"
	import taskStepAdd from "@/components/releaseTask/taskStepAdd.vue"
	import taskStepBottom from "@/components/releaseTask/taskStepBottom.vue"
	import { onLoad, onHide, onUnload } from "@dcloudio/uni-app"
	import { ref } from 'vue';
	import { getTaskTypeList } from '@/api/app';
	import { taskTypeType } from '@/entities/taskType';
	import { keyValueType } from "@/entities/app";
	import { taskLabelMes } from "@/entities/task";
	import { isNotNull, isNull, navigateBack, showToast, showToastAndNavigateBack } from "@/api/public"
	import { delTaskStep, getByIdOrTaskDraft, saveTaskStep, taskRelease, updateMes, updateSingleMes, updateTaskStepSort, userTaskUploadImg } from "@/api/userTask"
	import { saveTaskStepType, taskStepUpdateTextType, taskStepUpdateType, userTaskType } from "@/entities/userTask"

	let taskTypeList = ref<taskTypeType[]>([])
	const taskStepAddRef = ref()
	const ruleStatus = ref(false)
	const form = ref<userTaskType>(null)
	const toSaveStatus = ref(true)
	const clearId = ref(false)

	const keyList = ref<taskLabelMes[]>([
		{
			label: "项目名称",
			type: 1,
			key: "projectName",
			maxlength: 10,
			placeholder: "请输入项目名"
		}, {
			label: "项目标题",
			type: 1,
			key: "projectTitle",
			maxlength: 200,
			placeholder: "请输入项目标题",
			showRight: 1
		}, {
			label: "项目说明",
			type: 1,
			key: "projectDescription",
			maxlength: 2000,
			placeholder: "请输入项目说明",
		}, {
			label: "接单限时",
			type: 2,
			key: "limitedTime",
			bottomRemark: "若超时未提交，自动释放名额！",
			showRight: 2
		}, {
			label: "审核时间",
			type: 2,
			key: "reviewTime",
			bottomRemark: "若未按时审核，将自动通过！",
			showRight: 2
		}, {
			label: "做单次数",
			type: 3,
			key: "frequencyType",
		}
	])

	const keyMoneyList = ref<taskLabelMes[]>([
		{
			label: "悬赏单价",
			type: 4,
			key: "commission",
			min: 0.01,
			placeholder: "请输入悬赏单价"
		}, {
			label: "悬赏数量",
			type: 5,
			key: "numberOfTask",
			maxlength: 200,
			placeholder: "请输入悬赏数量",
			min: 1,
		}, {
			label: "任务排序",
			type: 5,
			key: "sort",
			placeholder: "请输入任务排序",
			min: 0,
		}
	])

	onLoad((e : any) => {
		if (isNotNull(e.clearId)) {
			clearId.value = e.clearId
		}
		init(e.id)
	})

	onHide(() => {
		toSave()
	})

	onUnload(() => {
		toSave()
	})

	function toSave() {
		if (toSaveStatus.value) {
			updateMes(form.value)
		}
	}


	async function init(id : string) {
		await getTaskTypeList()
		let res = await getByIdOrTaskDraft(id)
		if (isNull(res)) {
			toSaveStatus.value = false
		} else {
			form.value = res
		}
	}

	async function updateType(id : string) {
		// let res = await updateSingleMes(form.value.id, 'type', id)
		// if (!res) {
		// 	showToast("修改失败，请刷新后重试")
		// }
		form.value.type = id
	}

	function updateEquipment(id : string) {
		form.value.equipment = id
	}

	function updateMesByKey(e : keyValueType) {
		form.value[e.key] = e.value
	}

	async function updateStepMes(e : taskStepUpdateType) {
		console.log(e)
		form.value.stepList = await saveTaskStep({
			taskId: form.value.id,
			stepId: e.form.id,
			type: e.form.type,
			instructions: e.form.instructions,
			text: e.form.text,
			imgFile: e.form.img,
			imgUpdate: e.form.imgUpdate
		})
	}

	function chooseImg(index : number) {
		let single = form.value.stepList[index]
		uni.chooseImage({
			count: 1,
			success(e) {
				single.imgUserPath = e.tempFilePaths[0]
			},
			fail() {
				showToast("选择图片失败")
			}
		})
		form.value.stepList[index] = single
	}

	function chooseLogoImg() {
		uni.chooseImage({
			count: 1,
			success(e) {
				chooseLogoImgUpload(e.tempFilePaths[0])
			},
			fail() {
				showToast("选择图片失败")
			}
		})
	}

	async function chooseLogoImgUpload(filePath : string) {
		let res = await userTaskUploadImg(form.value.id, filePath)
		form.value.img = res
	}

	function textUpdate(mes : taskStepUpdateTextType) {
		form.value.stepList[mes.index].text = mes.value
	}

	function edit(index : number) {
		let list = form.value.stepList
		taskStepAddRef.value.edit(list[index], index)
	}

	function moveUp(index : number) {
		if (index == 0) {
			return showToast("第一个步骤，不能上移哦")
		}
		moveByIndex(index, true)
	}

	function moveDown(index : number) {
		let list = form.value.stepList
		if (index == list.length - 1) {
			return showToast("最后一个步骤，不能下移哦")
		}
		moveByIndex(index, false)
	}

	async function moveByIndex(index : number, moveUp : boolean) {
		let list = form.value.stepList
		form.value.stepList = await updateTaskStepSort({
			taskId: form.value.id,
			stepId: list[index].id,
			moveUp: moveUp
		})
	}

	async function del(index : number) {
		let list = form.value.stepList
		form.value.stepList = await delTaskStep({
			taskId: form.value.id,
			stepId: list[index].id,
		})
	}

	// 预览
	async function toPreview() {
		// 保存编辑内容
		await updateMes(form.value)
		// 前往预览
		if (!releaseCheck()) {
			return;
		}
		uni.navigateTo({
			url: "/pages/taskDetail/taskDetail?type=1&id=" + form.value.id
		})
	}

	// 发布
	async function toRelease() {
		if (!ruleStatus.value) {
			return showToast("请先阅读并同意发布规则")
		}
		let res = await taskRelease(form.value)
		if (res) {
			uni.setStorageSync("flushTaskReleaseList", true)
			showToastAndNavigateBack("提交成功")
			toSaveStatus.value = false
		}
	}

	// 校验
	function releaseCheck() {
		let formV = form.value
		if (isNull(formV.img)) {
			return showToast("任务图标不能为空")
		} else if (isNull(formV.projectName)) {
			return showToast("项目名称不能为空")
		} else if (isNull(formV.projectTitle)) {
			return showToast("项目标题不能为空")
		} else if (isNull(formV.projectDescription)) {
			return showToast("项目说明不能为空")
		} else if (isNull(formV.limitedTime)) {
			return showToast("请选择接单限时")
		} else if (isNull(formV.reviewTime)) {
			return showToast("请选择审核时间")
		} else if (isNull(formV.commission)) {
			return showToast("请选择任务单价")
		} else if (isNull(formV.numberOfTask)) {
			return showToast("请选择任务数量")
		}
		return true
	}

	function updateRuleStatus() {
		ruleStatus.value = !ruleStatus.value
	}
</script>

<style lang="less">
	@import url("@/static/css/releaseTask.css");
	@import url("@/static/css/myPage.css");

	.releaseTask {
		background-color: #fff;

		.pageBottom {
			font-size: 32rpx;
			line-height: 32rpx;

			.pageBottom-left-icon {
				font-size: 32rpx;
				margin-right: 8rpx;
			}
		}
	}
</style>