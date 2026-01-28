import request from '@/utils/request'

let path = '/app/userTask';

// 查询高佣任务列表
export function listUserTask(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询高佣任务详细
export function getUserTask(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增高佣任务
export function addUserTask(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改高佣任务
export function updateUserTask(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除高佣任务
export function delUserTask(id) {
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

// 审核
export function review(data) {
	return request({
		url: path + '/review',
		method: 'put',
		data: data
	})
}

// 查询任务状态列表
export function getStatusList() {
	return request({
		url: path + '/getStatusList',
		method: 'get',
	})
}

// 获取任务重复次数类型
export function getFrequencyMes() {
	return request({
		url: path + '/getFrequencyMes',
		method: 'get',
	})
}
