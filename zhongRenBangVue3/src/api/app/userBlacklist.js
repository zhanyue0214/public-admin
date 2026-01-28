import request from '@/utils/request'

let path = '/app/userBlacklist';

// 查询用户黑名单列表
export function listUserBlacklist(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询用户黑名单详细
export function getUserBlacklist(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增用户黑名单
export function addUserBlacklist(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改用户黑名单
export function updateUserBlacklist(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除用户黑名单
export function delUserBlacklist(id) {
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