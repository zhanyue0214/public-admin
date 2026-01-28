
// 接口请求地址
import { userTaskReviewType, listByStatusType } from "@/entities/userTask";
import { mapListType, pageListMes2Type } from "@/entities/app";
import { get, getPage, post, put } from "@/api/uni/request"
import { isNull, showToast, showToastAndNavigateBack } from "@/api/public";
import { giveUpReturnType, userTaskRegistrationUploadType } from "@/entities/userTaskRegistration";
import { uploadFile } from "@/api/uni/uploadFile";

const path = 'appClient/userTaskRegistration/';


/**
 * 已接任务状态类型
 */
export const getUserTaskRegistrationStatusMes = () : mapListType => {
	let list = [
		{
			name: "全部",
			id: "-1"
		}, {
			name: "未提交",
			id: "0"
		}, {
			name: "审核中",
			id: "1"
		}, {
			name: "已通过",
			id: "2"
		}, {
			name: "未通过",
			id: "3"
		}
	]

	let map = {}
	for (let i = 0; i < list.length; i++) {
		let single = list[i]
		map[single.name] = single.id
	}
	return {
		map: map,
		list: list
	}
}

// 根据状态查询已接任务列表
export const listByStatus = async (data : listByStatusType) : Promise<pageListMes2Type> => {
	let res = await getPage(path + 'listByStatus', data)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res
}

// 根据状态查询已接任务列表
export const giveUp = async (id : string) : Promise<giveUpReturnType> => {
	let res = await put(path + 'giveUp', {
		id: id
	})
	if (!res.success) {
		showToast(res.err)
	} else {
		showToast("操作成功")
	}
	return res.data
}

// 用户提交任务步骤内容
export const userTaskRegistrationUpload = async (imgFile : string, data : userTaskRegistrationUploadType) : Promise<boolean> => {
	// let res = await uploadFile(path + 'userTaskRegistrationUpload', imgFile, data)
	// if (!res.success) {
	// 	showToast(res.err)
	// } else {
	// 	showToast("操作成功")
	// }
	// return res.data
	let res : any;
	if (isNull(imgFile)) {
		// 无文件
		res = await post(path + 'userTaskRegistrationUploadText', data)
	} else {
		// 有文件
		res = await uploadFile(path + 'userTaskRegistrationUploadFile', imgFile, data)
	}
	return res.data

}

// 用户提交任务步骤内容后提交验证
export const userTaskRegistrationSubmit = async (id : string) : Promise<boolean> => {
	let res = await post(path + 'userTaskRegistrationSubmit', {
		id: id
	})
	if (!res.success) {
		showToast(res.err)
	} else {
		showToast("操作成功")
	}
	return res.data
}

// 查看用户提交的审核
export const getAuditResults = async (id : string) : Promise<userTaskReviewType> => {
	let res = await get(path + 'getAuditResults?id=' + id)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}