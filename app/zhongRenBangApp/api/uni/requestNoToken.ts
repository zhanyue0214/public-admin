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
import { pageListMes2Type } from "@/entities/app"


const myRequestNoToken = async (options : RequestOptions) => {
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
		uni.request({
			url: encodeURI(BASE_URL + options.url),
			method: options.method || 'GET',
			data: optionsData,
			header: {
				'Authorization': await getTokenOrNull()
			},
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
 * 发起请求，并根据code判断结果是否正确
 */
const myRequestNoToken2 = async (options : any) : Promise<ApiResultSimplify> => {
	let result = await myRequestNoToken(options);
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
 * ruoyi自带分页查询
 */
const myRequestNoToken3 = async (options : any) : Promise<pageListMes2Type> => {
	let result = await myRequestNoToken(options);
	let res : pageListMes2Type = {
		success: result.code == 200,
		rows: [],	// 列表
		total: 0	// 总数
	};
	if (res.success) {
		// 成功
		res.rows = result.rows;
		res.total = result.total;
	} else {
		// 失败
		let msg = result.msg;
		showToast(msg);
		res.err = msg;
	}
	return res;
}

export const getPage = async (url : string, data ?: any, options ?: Options) : Promise<pageListMes2Type> => {
	return await myRequestNoToken3({
		url,
		data,
		method: 'GET',
		...options
	});
}