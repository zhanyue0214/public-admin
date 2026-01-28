
import { useUserStore } from '@/stores/user'
import { get, post } from "@/api/uni/request"
import { cacheLogin } from "@/api/login"
import { getAlipayLoginIdMesType, userMesType, withdrawalRequestType } from "@/entities/user"
import { isNotNull, isNull, showToast } from '@/api/public';
import { uploadFile } from '@/api/uni/uploadFile';
import { USER_MES } from './appConst';
import { ApiResultSimplify } from '../entities/request';

// 接口请求地址
const path = 'app4Client/user/';


/**
 * 从缓存中获取指定key如果没用则发起获取请求
 * key		store中的key
 * path		网络请求地址
 */
export const getUserMes = async () : Promise<userMesType> => {
	const userStore = useUserStore()
	let mes = userStore.userMes;
	if (mes.state == 0) {
		// 未获取
		let userMes = await toCacheLogin()
		if (isNotNull(userMes)) {
			userStore.userMes.mes = userMes
			userStore.userMes.state = 1
		} else {
			showToast("请先登录", null, true)
			setTimeout(function () {
				uni.navigateTo({
					url: "/pages/login/login"
				})
			}, 500)
		}
	} else if (mes.state == 1) {
		// 已获取
	} else if (mes.state == 2) {
		// 获取中
		await new Promise((resolve) => {
			let id = setInterval(function () {
				// 等待服务列表获取完毕
				if (userStore.userMes.state == 1 || userStore.userMes.state == 3) {
					// 等待完成
					clearInterval(id)
					resolve("");
				}
			}, 100);
		});
	}
	return userStore.userMes.mes;
}

// 重新登录
export const initUser = async () : Promise<userMesType> => {
	const userStore = useUserStore()
	// 设置状态为为获取
	userStore.userMes.state = 0;
	// 获取用户信息
	return await getUserMes()
}

// 获取用户id
export const getUserId = async () : Promise<string> => {
	let res = await getUserMes()
	return res.id
}

export const getUserIdOrNull = async () : Promise<string> => {
	const userStore = useUserStore()
	let mes = userStore.userMes;
	return mes.mes.id
}

// 缓存登录
export const toCacheLogin = async () => {
	let mes = uni.getStorageSync(USER_MES)
	if (isNotNull(mes)) {
		let res = await cacheLogin(mes)
		if (res.success) {
			// 缓存登录成功
			setUserMes(res.data)
			return res.data
		} else {
			// 登录失败
			uni.removeStorageSync(USER_MES)
		}
	}
	return null
}

// 设置缓存的用户信息
export const setUserMes = async (userMes : userMesType) => {
	const userStore = useUserStore()
	// 设置状态为为获取
	userStore.userMes.state = 1;
	userStore.userMes.mes = userMes;
	uni.setStorageSync(USER_MES, userMes)
}

// 获取用户登录token，没有返回null
export const getTokenOrNull = async () : Promise<string> => {
	const userStore = useUserStore()
	if (userStore.userMes.state == 1) {
		return userStore.userMes.mes.token
	} else {
		// 缓存登录或返回null
		let userMes = await toCacheLogin()
		if (isNull(userMes)) {
			return null
		} else {
			return userMes.token
		}

	}
}

// 修改缓存当前用户余额
export const updateUserBalance = async (newBalance : string) => {
	const userStore = useUserStore()
	if (userStore.userMes.state == 1 && isNotNull(newBalance)) {
		userStore.userMes.mes.balance = newBalance
	}
}

// 阻止登录，1秒后可正常登录
const prventLogin = () => {
	const userStore = useUserStore()
	if (userStore.userMes.state == 2) {
		// 登录中改成禁止登录
		userStore.userMes.state = 3
		setTimeout(function () {
			if (userStore.userMes.state == 3) {
				userStore.userMes.state = 0
			}
		}, 1000)

	}
}

// 修改头像
export const updateAvatar = async (imgFile : any) => {
	let res = await uploadFile(path + 'updateAvatar', imgFile)
	setUserMes(res.data)
}

// 修改名称
export const updateName = async (name : string) => {
	let res = await post(path + 'updateName', {
		name: name
	})
	setUserMes(res.data)
}

// 修改名称
export const getAlipayLoginIdMes = async () : Promise<getAlipayLoginIdMesType> => {
	let res = await get(path + 'getAlipayLoginIdMes')
	return res.data
}

// 获取用户余额
export const getUserMesAndFlushBalance = async () : Promise<userMesType> => {
	let res = await get(path + 'getBalance')
	let userMes = await getUserMes()
	let resData = res.data
	userMes.balance = resData.balance
	userMes.accumulatedWithdrawal = resData.accumulatedWithdrawal
	setUserMes(userMes)
	return userMes
}

// 关联手机号
export const relPhoneNumber = async (response : string) => {
	let res = await post(path + 'relPhoneNumber', {
		'response': response
	})
	console.log(res)
}

// 更新用户实名状态信息
export const setUserMesRealNameStatus = async (realNameStatus : string) => {
	const userStore = useUserStore()
	// 设置状态为为获取
	userStore.userMes.mes.realNameStatus = realNameStatus;
}

// 申请提现
export const withdrawalRequest = async (paramData : any) : Promise<withdrawalRequestType> => {
	let res = await post(path + 'withdrawalRequest', paramData)
	let data = res.data as withdrawalRequestType
	if (data && data.isFinish) {
		// 核对成功,修改用户余额
		updateUserBalance(data.balanceNow)
	}
	return data
}