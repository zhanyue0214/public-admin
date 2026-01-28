import request from '@/utils/request'

let path = '/app4GameTrial/app4CallBack';

// 查询闲玩回调列表
export function listApp4CallBack(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询闲玩回调详细
export function getApp4CallBack(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增闲玩回调
export function addApp4CallBack(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改闲玩回调
export function updateApp4CallBack(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除闲玩回调
export function delApp4CallBack(id) {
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