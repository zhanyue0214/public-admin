import request from '@/utils/request'

let path = '/app/paymentRecord';

// 查询打款记录列表
export function listPaymentRecord(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询打款记录详细
export function getPaymentRecord(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增打款记录
export function addPaymentRecord(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改打款记录
export function updatePaymentRecord(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除打款记录
export function delPaymentRecord(id) {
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

// 修改二次效验状态
export function updateSecondaryVerificationLabel(data) {
	return request({
		url: path + '/updateSecondaryVerificationLabel',
		method: 'put',
		data: data
	})
}