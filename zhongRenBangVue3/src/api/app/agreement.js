import request from '@/utils/request'

let path = '/app/agreement';

// 查询协议管理列表
export function listAgreement(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询协议管理详细
export function getAgreement(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增协议管理
export function addAgreement(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改协议管理
export function updateAgreement(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除协议管理
export function delAgreement(id) {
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