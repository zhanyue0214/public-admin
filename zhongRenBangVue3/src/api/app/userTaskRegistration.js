import request from '@/utils/request'

let path = '/app/userTaskRegistration';

// 查询高佣任务报名列表
export function listUserTaskRegistration(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询高佣任务报名详细
export function getUserTaskRegistration(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增高佣任务报名
export function addUserTaskRegistration(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改高佣任务报名
export function updateUserTaskRegistration(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除高佣任务报名
export function delUserTaskRegistration(id) {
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

// 获取状态列表
export function getStatusList() {
	return request({
		url: path + '/getStatusList',
		method: 'get',
	})
}