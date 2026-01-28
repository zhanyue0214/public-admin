import { userLoginType } from "@/entities/user";
import { getAppId } from "@/api/public";
import { post as postNoToken } from "@/api/uni/requestNoToken"

// 接口请求地址
const path = 'appClient/login/';

// 登录
export const login = async (code : string) : Promise<userLoginType> => {
	return await postNoToken(path + 'aliPay', {
		code: code,
		appId: getAppId()
	})
}

// 登录(测试环境)
export const loginTest = async () : Promise<userLoginType> => {
	let appId = getAppId()
	return await postNoToken(path + 'aliPayTest', {
		appId: getAppId(),
		openid: "045ZecbWcxfQYbbsUUOWzWCoy1FaTQJ_yKa83NxXR0J7Ec7"
		// userId: "2088602233828950",
		// appId: "2021004130618035",
	})
}