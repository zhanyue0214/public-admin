import {
	Options,
	ApiResult,
	RequestOptions,
	ApiResultSimplify
} from "@/entities/request"
import { BASE_URL } from "@/config"
import { isNull, showToast } from "@/api/public"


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
