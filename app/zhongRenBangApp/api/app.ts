import { adMesType, getAgreementByKeyType, mapListType, pageListMes2Type, pageMesType, pageParamType, withdrawalRulesType } from "@/entities/app";
import { showToast, getAppId, showToastAndNavigateBack, isNull } from "@/api/public";
import { getMesByStore, get as getNotToken } from "@/api/uni/requestNoToken"
import { taskTypeType } from "@/entities/taskType";
import { getPage } from "./uni/request";


// 接口请求地址
const path = 'appClient/openInterface/';

// 获取配置
export const getPageMes = async () : Promise<pageMesType> => {
	let appId = getAppId()
	let res = await getMesByStore('other', 'pageMes', path + 'getPageMes?appId=' + appId)
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 获取任务广告奖励金额
export const getAd5Commission = async () : Promise<string> => {
	let res = await getPageMes()
	if (!isNull(res) || isNull(res.ad5Commission)) {
		return "0.01"
	}else{
		return res.ad5Commission
	}
}

export const getAdMes = async () : Promise<adMesType> => {
	let res = await getPageMes()
	return res.config.adMes
}

export const getModelType = async () : Promise<string> => {
	let res = await getPageMes()
	return res.modelType
}

export const getWeChatService = async () : Promise<string> => {
	let res = await getPageMes()
	return res.serviceWeChat
}

// 获取提现规则列表
export const getWithdrawalRulesList = async () : Promise<withdrawalRulesType[]> => {
	let res = await getMesByStore('other', 'withdrawalRulesListMes', path + 'getWithdrawalRulesList')
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 获取任务类型
export const getTaskTypeList = async () : Promise<taskTypeType[]> => {
	let res = await getMesByStore('other', 'taskTypeListMes', path + 'getTaskTypeList')
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 获取任务类型
export const getTaskTypeMes = async () : Promise<mapListType> => {
	let mes = {
		list: null,
		map: {}
	}
	let res = await getMesByStore('other', 'taskTypeListMes', path + 'getTaskTypeList')
	if (!res.success) {
		showToast(res.err)
	} else {
		let map = {}
		let list = res.data
		for (let i = 0; i < list.length; i++) {
			let single = list[i]
			map[single.id] = single
		}
		mes.list = list
		mes.map = map
	}
	return mes
}

// 任务广告完成状态查询接口
export const getAgreementByKey = async (key : string) : Promise<getAgreementByKeyType> => {
	let res = await getNotToken(path + 'getAgreementByKey?key=' + key)
	return res.data
}

// 查询任务列表
export const getUserTaskList = async (data : pageParamType) : Promise<pageListMes2Type> => {
	let res = await getPage(path + 'getUserTaskList?', data)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res
}

// 获取高佣任务状态
export const getUserTaskStatusList = async () : Promise<mapListType> => {
	let res = await getMesByStore('other', 'userTaskStatusMes', path + 'getUserTaskStatusList')
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 获取高佣任务重复状态
export const getUserTaskFrequencyMes = async () : Promise<mapListType> => {
	let res = await getMesByStore('other', 'userTaskFrequencyMes', path + 'getUserTaskFrequencyMes')
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}