import request from '@/utils/request'

let path = '/app/userRealName';

// 查询用户实名列表
export function listUserRealName(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询用户实名详细
export function getUserRealName(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增用户实名
export function addUserRealName(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改用户实名
export function updateUserRealName(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除用户实名
export function delUserRealName(id) {
	return request({
		url: path + '/' + id,
		method: 'delete'
	})
}

// 修改状态
export function updateStatus(data) {
	return request({
		url: path + '/updateStatus',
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