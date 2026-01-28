import { tryApiAdClickType, tryApiListType } from "@/entities/xianwan";
import { showToast, showToastAndNavigateBack } from "@/api/public";
import { getMesByStore, get as getNotToken } from "@/api/uni/requestNoToken"
import { labelValueType, pageMesType, withdrawalRulesType } from "@/entities/app";
import { get } from "@/api/uni/request";
import { ApiResultSimplify } from "@/entities/request";


// 接口请求地址
const path = 'app4Client/openInterface/';



// 获取配置
export const getPageMes = async () : Promise<pageMesType> => {
	let res = await getMesByStore('other', 'pageMes', path + 'getPageMes')
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 获取客服微信
export const getWeChat = async () : Promise<string> => {
	let res = await getPageMes()
	return res.serviceWeChat
}

// 获取广告类型列表
export const getAdType = async () : Promise<labelValueType[]> => {
	let res = await getNotToken(path + 'getAdType')
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 获取广告列表
export const tryApiList = async (data : any) : Promise<tryApiListType> => {
	let res = await getNotToken(path + 'tryApiList', data)
	if (!res.success) {
		showToast(res.err)
		return {
			status: 1,
			items: []
		}
	}
	return res.data
}

// 我参与的广告列表
export const myActionAdList = async (data : any) : Promise<tryApiListType> => {
	let res = await getNotToken(path + 'myActionAdList', data)
	if (!res.success) {
		showToast(res.err)
		return {
			status: 1,
			items: []
		}
	}
	return res.data
}

// 广告详情
export const tryApiAdInfo = async (data : any) : Promise<tryApiListType> => {
	let res = await get(path + 'tryApiAdInfo', data)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
		return null
	}
	return res.data
}

// 用户点击-下载APP
export const tryApiAdClick = async (data : any) : Promise<ApiResultSimplify> => {
	let res = await get(path + 'tryApiAdClick', data)
	if (!res.success) {
		showToast(res.err)
	}
	return res
}

// 获取提现规则列表
export const getWithdrawalRulesList = async () : Promise<withdrawalRulesType[]> => {
	let res = await getMesByStore('other', 'withdrawalRulesListMes', path + 'getWithdrawalRulesList')
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}