import {
	Options,
	ApiResult,
	RequestOptions,
	ApiResultSimplify
} from "@/entities/request"
import { BASE_URL } from "@/config"
import { isNull, showToast } from "@/api/public"
import { getTokenOrNull } from "@/api/user"
import { useOtherStore } from '@/stores/other'
import { useUserStore } from '@/stores/user'

const myRequestNoToken = async (options : RequestOptions, setToken ?: boolean) => {
	return new Promise<ApiResult>(async (resolve, reject) => {
		uni.showLoading({
			mask: true,
			title: ""
		})
		let optionsData = { ...options.data }
		Object.keys(optionsData).forEach(key => {
			if (isNull(optionsData[key])) {
				delete optionsData[key]
			}
		})
		let header = {}
		if (setToken) {
			header['Authorization'] = await getTokenOrNull()
		}
		uni.request({
			url: encodeURI(BASE_URL + options.url),
			method: options.method || 'GET',
			data: optionsData,
			header: header,
			success: (res : any) => {
				resolve(res.data);
			},
			fail: (err) => {
				showToast("请求接口失败");
				reject(err);
			},
			complete() {
				uni.hideLoading();
			}
		})
	})
}

/**
 * 发起请求，并根据code判断结果是否正确，如果有用户id自动填充用户id
 */
const myRequestNoToken2 = async (options : any) : Promise<ApiResultSimplify> => {
	let result = await myRequestNoToken(options, true);
	let res : ApiResultSimplify = {
		success: result.code == 200,
	};
	if (res.success) {
		// 成功
		res.data = result.data;
		res.msg = result.msg;
	} else {
		// 失败
		let msg = result.msg;
		showToast(msg);
		res.err = msg;
	}
	return res;
}

/**
 * 发起请求，并根据code判断结果是否正确，且不获取用户token
 */
const myRequestNoToken3 = async (options : any) : Promise<ApiResultSimplify> => {
	let result = await myRequestNoToken(options, false);
	let res : ApiResultSimplify = {
		success: result.code == 200,
	};
	if (res.success) {
		// 成功
		res.data = result.data;
		res.msg = result.msg;
	} else {
		// 失败
		let msg = result.msg;
		showToast(msg);
		res.err = msg;
	}
	return res;
}

export const get = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequestNoToken2({
		url,
		data,
		method: 'GET',
		...options
	});
}
export const post = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequestNoToken2({
		url,
		data,
		method: 'POST',
		...options
	});
}
export const put = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequestNoToken2({
		url,
		data,
		method: 'PUT',
		...options
	});
}
export const del = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequestNoToken2({
		url,
		data,
		method: 'DELETE',
		...options
	});
}

/**
 * 从缓存中获取指定key如果没用则发起获取请求
 * key		store中的key
 * path		网络请求地址
 */
export const getMesByStore = async (storeName : string, key : string, path : string) : Promise<ApiResultSimplify> => {
	let store : any;
	switch (storeName) {
		case 'user':
			store = useUserStore()
			break;
		default:
			store = useOtherStore()
			break;
	}
	let mes = store[key];
	if (mes.state == 0) {
		// 未获取
		store[key].state = 2;
		let result = await get(path)
		if (!result.success) {
			store[key].state = 0;
			return {
				success: false,
				err: result.err
			};
		}
		let data = result.data;
		store[key] = {
			mes: data,
			state: 1
		};
	} else if (mes.state == 1) {
		// 已获取
	} else if (mes.state == 2) {
		// 获取中
		await new Promise((resolve, reject) => {
			let id = setInterval(function () {
				// 等待服务列表获取完毕
				if (store[key].state == 1) {
					// 等待完成
					clearInterval(id)
					resolve("");
				}
			}, 100);
		});
	}
	return {
		success: true,
		data: store[key].mes
	};
}

/**
 * 从缓存中获取指定key如果没用则发起获取请求
 * key		store中的key
 * path		网络请求地址
 */
export const postMesByStore = async (storeName : string, key : string, path : string, paramData : any) : Promise<ApiResultSimplify> => {
	let store : any;
	switch (storeName) {
		case 'user':
			store = useUserStore()
			break;
		default:
			store = useOtherStore()
			break;
	}
	let mes = store[key];
	if (mes.state == 0) {
		// 未获取
		store[key].state = 2;
		let result = await myRequestNoToken3({
			url: path,
			method: 'POST',
			data: paramData
		})
		if (!result.success) {
			store[key].state = 0;
			return {
				success: false,
				err: result.err
			};
		}
		let data = result.data;
		store[key] = {
			mes: data,
			state: 1
		};
	} else if (mes.state == 1) {
		// 已获取
	} else if (mes.state == 2) {
		// 获取中
		await new Promise((resolve, reject) => {
			let id = setInterval(function () {
				// 等待服务列表获取完毕
				if (store[key].state == 1) {
					// 等待完成
					clearInterval(id)
					resolve("");
				}
			}, 100);
		});
	}
	return {
		success: true,
		data: store[key].mes
	};
}