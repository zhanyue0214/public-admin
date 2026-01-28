import request from '@/utils/request'

let path = '/h5Jump/h5LaXinFormUserSubmit';

// 查询提交数据列表
export function listH5LaXinFormUserSubmit(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询提交数据详细
export function getH5LaXinFormUserSubmit(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增提交数据
export function addH5LaXinFormUserSubmit(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改提交数据
export function updateH5LaXinFormUserSubmit(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除提交数据
export function delH5LaXinFormUserSubmit(id) {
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

// 获取拉新id与名称列表
export function getLaXinIdNameList() {
	return request({
		url: path + '/getLaXinIdNameList',
		method: 'get'
	})
}

// 获取拉新id输入栏名称列表
export function getLaXinFormIdNameList(id) {
	return request({
		url: path + '/getLaXinFormIdNameList?id=' + id,
		method: 'get'
	})
}