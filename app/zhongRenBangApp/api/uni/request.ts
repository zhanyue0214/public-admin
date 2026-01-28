// 网络请求
import {
	Options,
	ApiResult,
	RequestOptions,
	ApiResultSimplify
} from "@/entities/request"
import { isNull, showToast } from "@/api/public"
import { BASE_URL } from "@/config"
import { getUserMes } from '@/api/user'
import { pageListMes2Type } from "@/entities/app"

// 带token请求
export const myRequest = async (options : RequestOptions) => {
	// 获取用户信息
	let userMes = await getUserMes()
	if (isNull(userMes.id)) {
		return;
	}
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
	const res = await new Promise<ApiResult>(async (resolve, reject) => {
		uni.request({
			url: encodeURI(BASE_URL + options.url),
			method: options.method || 'GET',
			data: optionsData,
			header: {
				'Authorization': userMes.token
			},
			success: async (res : any) => {
				resolve(res.data);
			},
			fail: async (err) => {
				showToast("请求接口失败");
				reject(err);
			},
			complete() { }
		})
	})
	uni.hideLoading();
	return res;
}

/**
 * 发起请求，并根据code判断结果是否正确
 */
const myRequest2 = async (options : any) : Promise<ApiResultSimplify> => {
	let result = await myRequest(options);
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
 * ruoyi自带分页查询
 */
const myRequest3 = async (options : any) : Promise<pageListMes2Type> => {
	let result = await myRequest(options);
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
	return await myRequest3({
		url,
		data,
		method: 'GET',
		...options
	});
}


export const get = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequest2({
		url,
		data,
		method: 'GET',
		...options
	});
}
export const post = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequest2({
		url,
		data,
		method: 'POST',
		...options
	});
}
export const put = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequest2({
		url,
		data,
		method: 'PUT',
		...options
	});
}
export const del = async (url : string, data ?: any, options ?: Options) : Promise<ApiResultSimplify> => {
	return await myRequest2({
		url,
		data,
		method: 'DELETE',
		...options
	});
}