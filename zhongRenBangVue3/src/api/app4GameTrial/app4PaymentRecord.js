import request from '@/utils/request'

let path = '/app4GameTrial/app4PaymentRecord';

// 查询打款记录列表
export function listApp4PaymentRecord(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询打款记录详细
export function getApp4PaymentRecord(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增打款记录
export function addApp4PaymentRecord(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改打款记录
export function updateApp4PaymentRecord(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除打款记录
export function delApp4PaymentRecord(id) {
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