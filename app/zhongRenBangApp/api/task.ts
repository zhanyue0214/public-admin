
// 接口请求地址
import { checkAdTaskReturnType } from "@/entities/task";
import { get } from "@/api/uni/request"
import { updateUserBalance } from "@/api/user";
import { keyValueType, mapListLabelListType } from "@/entities/app";
import { getModelType } from "@/api/app";
import { todayCompleteGameTasksCountAdd } from "./public";
const path = 'appClient/task/';

// 任务广告完成状态查询接口
export const checkAdTask = async (bizId : string, isGameTask ?: boolean) : Promise<checkAdTaskReturnType> => {
	let res = await get(path + 'checkAdTask', {
		bizId: bizId,
		isGameTask: isGameTask
	})
	let data = res.data as checkAdTaskReturnType
	if (data.isFinish) {
		// 核对成功,修改用户余额
		updateUserBalance(data.balanceNow)
		if (isGameTask) {
			// 完成游戏任务，更新今日游戏完成数
			todayCompleteGameTasksCountAdd()
		}
	}
	return data
}

/**
 * 获取任务时限
 */
export const getTaskTime = () : mapListLabelListType => {
	let list = [
		{
			key: "1小时",
			value: "1"
		}, {
			key: "6小时",
			value: "6"
		}, {
			key: "12小时",
			value: "12"
		}, {
			key: "一天",
			value: "24"
		}, {
			key: "两天",
			value: "48"
		}, {
			key: "三天",
			value: "72"
		}, {
			key: "五天",
			value: "120"
		}
	]
	let labelList = [] as string[]
	let map = {}

	for (let i = 0; i < list.length; i++) {
		let single = list[i]
		map[single.value] = single.key
		labelList.push(single.key)
	}
	return {
		map: map,
		list: list,
		labelList: labelList
	}
}

/**
 * 获取重复次数
 */
export const getTaskNumberOfRepetitionsMes = () : mapListLabelListType => {
	let list = [
		{
			key: "2",
			value: "2"
		}, {
			key: "3",
			value: "3"
		}, {
			key: "5",
			value: "5"
		}, {
			key: "7",
			value: "7"
		}, {
			key: "9",
			value: "9"
		}, {
			key: "10",
			value: "10"
		}, {
			key: "不限次数",
			value: "-1"
		}
	]
	let labelList = [] as string[]
	let map = {}

	for (let i = 0; i < list.length; i++) {
		let single = list[i]
		map[single.value] = single.key
		labelList.push(single.key)
	}
	return {
		map: map,
		list: list,
		labelList: labelList
	}
}

/**
 * 任务步骤类型
 */
export const getTaskStepMes = () : mapListLabelListType => {
	let list = [
		{
			key: "输入网址",
			value: "1"
		}, {
			key: "图文说明",
			value: "2"
		}, {
			key: "传二维码",
			value: "3"
		}, {
			key: "复制数据",
			value: "4"
		}, {
			key: "收集截图",
			value: "5"
		}, {
			key: "收集信息",
			value: "6"
		}
	] as keyValueType[]

	let labelList = [] as string[]
	let map = {}
	for (let i = 0; i < list.length; i++) {
		let single = list[i]
		map[single.value] = single.key
		labelList.push(single.key)
	}
	return {
		map: map,
		list: list,
		labelList: labelList
	}
}