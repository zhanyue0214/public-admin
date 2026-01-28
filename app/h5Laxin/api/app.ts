import { pageMesType } from "@/entities/app";
import { showToast } from "@/api/public";
import { get as getNotToken, post } from "@/api/uni/requestNoToken"


// 接口请求地址
const path = 'app3Client/openInterface/';

// 获取配置
export const getPageMes = async (code : string) : Promise<pageMesType> => {
	let res = await getNotToken(path + 'getPageMes?code=' + code)
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 提交表单
export const submit = async (data : any) : Promise<boolean> => {
	let res = await post(path + 'submit', data)
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}