import request from '@/utils/request'

let path = '/app/userTaskStep';

// 查询高佣任务步骤列表
export function listUserTaskStep(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询高佣任务步骤详细
export function getUserTaskStep(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增高佣任务步骤
export function addUserTaskStep(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改高佣任务步骤
export function updateUserTaskStep(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除高佣任务步骤
export function delUserTaskStep(id) {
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