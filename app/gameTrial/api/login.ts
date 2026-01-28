import { userLoginType } from "@/entities/user";
import { postMesByStore, post as postNoToken } from "@/api/uni/requestNoToken"
import { setUserMes } from "@/api/user";
import { ApiResultSimplify } from "@/entities/request";

// 接口请求地址
const path = 'app4Client/login/';

// 登录
export const login = async (data : any) : Promise<userLoginType> => {
	let res = await postNoToken(path + 'login', data)
	if (res.success) {
		// 保存登录信息
		setUserMes(res.data)
	}
	return res
}

// 缓存登录
export const cacheLogin = async (data : any) : Promise<ApiResultSimplify> => {
	return await postMesByStore('user', 'userMes', path + 'cacheLogin', data)
}

// 注册
export const register = async (data : any) : Promise<boolean> => {
	let res = await postNoToken(path + 'register', data)
	return res.data;
}