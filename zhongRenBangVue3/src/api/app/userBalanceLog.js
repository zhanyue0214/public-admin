import request from '@/utils/request'

let path = '/app/userBalanceLog';

// 查询用户余额变更列表
export function listUserBalanceLog(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询用户余额变更详细
export function getUserBalanceLog(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增用户余额变更
export function addUserBalanceLog(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改用户余额变更
export function updateUserBalanceLog(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除用户余额变更
export function delUserBalanceLog(id) {
	return request({
		url: path + '/' + id,
		method: 'delete'
	})
}

// 删除所有用户余额变更
export function delUserBalanceLogAll(data) {
	return request({
		url: path + '/delUserBalanceLogAll',
		method: 'delete',
		data: data
	})
}

// 修改二次效验状态
export function updateSecondaryVerificationLabel(data) {
	return request({
		url: path + '/updateSecondaryVerificationLabel',
		method: 'put',
		data: data
	})
}

// 审核通过
export function reviewPass(data) {
	return request({
		url: path + '/reviewPass',
		method: 'put',
		data: data
	})
}

// 审核驳回
export function reviewReject(data) {
	return request({
		url: path + '/reviewReject',
		method: 'put',
		data: data
	})
}

// 获取余额变更状态信息
export function getUserBalanceLogStatusMes() {
	return request({
		url: path + '/getUserBalanceLogStatusMes',
		method: 'get'
	})
}

// 拉黑用户
export function block(userTbId) {
	return request({
		url: path + '/block',
		method: 'put',
		data: {
			"userTbId": userTbId
		}
	})
}