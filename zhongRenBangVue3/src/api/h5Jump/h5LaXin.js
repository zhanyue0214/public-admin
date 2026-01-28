import request from '@/utils/request'

let path = '/h5Jump/h5LaXin';

// 查询H5落地页列表
export function listH5LaXin(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询H5落地页详细
export function getH5LaXin(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增H5落地页
export function addH5LaXin(data) {
	return request({
		url: path,
		method: 'post',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // 上传formData
		}
	})
}

// 修改H5落地页
export function updateH5LaXin(data) {
	return request({
		url: path + '/edit',
		method: 'post',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // 上传formData
		}
	})
}

// 删除H5落地页
export function delH5LaXin(id) {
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

// 获取输入栏类型
export function getInputType() {
	return request({
		url: path + '/getInputType',
		method: 'get'
	})
}

// 获取下拉框列表
export function getSelectList() {
	return request({
		url: path + '/getSelectList',
		method: 'get'
	})
}