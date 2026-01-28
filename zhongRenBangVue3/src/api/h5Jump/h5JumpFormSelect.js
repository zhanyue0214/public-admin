import request from '@/utils/request'

let path = '/h5Jump/h5JumpFormSelect';

// 查询下拉选项列表
export function listH5JumpFormSelect(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询下拉选项详细
export function getH5JumpFormSelect(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增下拉选项
export function addH5JumpFormSelect(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改下拉选项
export function updateH5JumpFormSelect(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除下拉选项
export function delH5JumpFormSelect(id) {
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