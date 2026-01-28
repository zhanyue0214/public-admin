import request from '@/utils/request'

let path = '/app4GameTrial/app4AdType';

// 查询广告类型列表
export function listAdType(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询广告类型详细
export function getAdType(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增广告类型
export function addAdType(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改广告类型
export function updateAdType(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除广告类型
export function delAdType(id) {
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