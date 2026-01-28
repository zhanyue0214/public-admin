import request from '@/utils/request'

let path = '/app/userTaskType';

// 查询任务类型列表
export function listTaskType(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询任务类型详细
export function getTaskType(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增任务类型
export function addTaskType(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改任务类型
export function updateTaskType(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除任务类型
export function delTaskType(id) {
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