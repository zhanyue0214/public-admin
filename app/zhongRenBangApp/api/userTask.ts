
// 接口请求地址
import { mapListType, pageListMesType } from "@/entities/app";
import { delTaskStepSortType, listByStatusType, saveTaskStepType, taskStepAddType, updateTaskStepSortType, userTaskRegistrationReviewRejectionType, userTaskReviewType, userTaskType } from "@/entities/userTask";
import { isNotNull, isNull, showToast, showToastAndNavigateBack } from "@/api/public";
import { uploadFile } from "@/api/uni/uploadFile";
import { del, get, post, put } from "@/api/uni/request"
const path = 'appClient/userTask/';

// 根据id获取任务或草稿
export const getByIdOrTaskDraft = async (id ?: string) : Promise<userTaskType> => {
	let pathUrl = path + 'getByIdOrTaskDraft'
	if (isNotNull(id)) {
		pathUrl = pathUrl + '?id=' + id
	}
	let res = await get(pathUrl)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 修改任务草稿单个字段
export const updateSingleMes = async (id : string, key : string, mes : string) : Promise<boolean> => {
	let res = await put(path + 'updateSingleMes', {
		id: id,
		key: key,
		mes: mes
	})
	return res.data
}

// 修改任务草稿
export const updateMes = async (data : userTaskType) : Promise<boolean> => {
	let res = await put(path + 'updateMes', data)
	return res.data
}

// 新增|修改任务步骤
export const saveTaskStep = async (data : saveTaskStepType) : Promise<taskStepAddType[]> => {
	let res : any;
	if (data.imgUpdate && isNotNull(data.imgUpdate)) {
		// 有文件
		res = await uploadFile(path + 'saveTaskStepFile', data.imgFile, data)
	} else {
		// 无文件
		res = await post(path + 'saveTaskStepText', data)
	}
	return res.data
}

// 任务步骤修改排序
export const updateTaskStepSort = async (data : updateTaskStepSortType) : Promise<taskStepAddType[]> => {
	let res = await put(path + 'updateTaskStepSort', data)
	return res.data
}

// 删除任务步骤
export const delTaskStep = async (data : delTaskStepSortType) : Promise<taskStepAddType[]> => {
	let res = await del(path + 'delTaskStep', data)
	return res.data
}

// 发布任务
export const taskRelease = async (data : userTaskType) : Promise<boolean> => {
	let res = await put(path + 'taskRelease', data)
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 查询任务列表
export const listByStatus = async (data : listByStatusType) : Promise<pageListMesType> => {
	let res = await get(path + 'listByStatus?', data)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 任务下架
export const takeDown = async (id : string) : Promise<boolean> => {
	let res = await put(path + 'takeDown?', {
		id: id
	})
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 任务暂停
export const taskPause = async (id : string) : Promise<boolean> => {
	let res = await put(path + 'taskPause?', {
		id: id
	})
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 任务暂停恢复
export const taskRecover = async (id : string) : Promise<boolean> => {
	let res = await put(path + 'taskRecover?', {
		id: id
	})
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 报名
export const registration = async (id : string) : Promise<boolean> => {
	let res = await put(path + 'registration?', {
		id: id
	})
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 查看任务
export const getTaskDetailById = async (id : string) : Promise<userTaskType> => {
	let res = await get(path + 'getTaskDetailById?id=' + id)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 查看用户提交的审核
export const getUserTaskReview = async (id : string) : Promise<userTaskReviewType[]> => {
	let res = await get(path + 'getUserTaskReview?id=' + id)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 任务审核通过
export const registrationReviewApprove = async (id : string) : Promise<boolean> => {
	let res = await put(path + 'registrationReviewApprove?', {
		id: id
	})
	if (!res.success) {
		showToast(res.err)
	}
	return res.data
}

// 任务审核驳回
export const registrationReviewRejection = async (data : userTaskRegistrationReviewRejectionType) : Promise<boolean> => {
	let res
	if (data.uploadImg && data.img) {
		res = await uploadFile(path + 'registrationReviewRejectionFile', data.img, data)
	} else {
		res = await post(path + 'registrationReviewRejectionText', data)
	}

	return res.data
}

// 上传任务图标
export const userTaskUploadImg = async (id : string, filePath : string) : Promise<string> => {
	let res = await uploadFile(path + 'uploadImg', filePath, {
		id: id
	})
	return res.msg
}

// 获取待审核数量
export const obtainTheNumberOfPendingAudits = async () : Promise<string> => {
	let res = await get(path + 'obtainTheNumberOfPendingAudits')
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.msg
}