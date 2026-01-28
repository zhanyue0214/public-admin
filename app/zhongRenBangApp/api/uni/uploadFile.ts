// 网络请求
import {
	ApiResult,
	uploadFileType,
	ApiResultSimplify
} from "@/entities/request"
import { checkFormData, showToast } from "@/api/public"
import { getUserMes } from "@/api/user"
import { BASE_URL } from "@/config"

export const uploadFile = async (url : string, filePath : string, data ?: any) : Promise<ApiResultSimplify> => {
	return await myUploadFile2({
		url,
		filePath,
		name: "file",
		data: data
	});
}


/**
 * 发起请求，并根据code判断结果是否正确
 */
const myUploadFile2 = async (options : uploadFileType) : Promise<ApiResultSimplify> => {
	let result = await myUploadFile(options);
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

// 上传文件
const myUploadFile = async (options : uploadFileType) => {
	let userMes = await getUserMes()
	let data = checkFormData(options.data);
	return new Promise<ApiResult>(async (resolve, reject) => {
		uni.showLoading({
			mask: true,
			title: ""
		})
		uni.uploadFile({
			url: encodeURI(BASE_URL + options.url),
			filePath: options.filePath,
			name: options.name,
			formData: data,
			header: {
				'Authorization': userMes.token
			},
			success: (res) => {
				resolve(JSON.parse(res.data));
			},
			fail: (err) => {
				showToast("请求接口失败");
				reject(err);
			},
			complete() {
				uni.hideLoading();
			}
		});
	})
}