import request from '@/utils/request'

let path = '/app4GameTrial/app4WithdrawalRules';

// 查询提现规则列表
export function listWithdrawalRules(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询提现规则详细
export function getWithdrawalRules(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增提现规则
export function addWithdrawalRules(data) {
	return request({
		url: path,
		method: 'post',
		data: data
	})
}

// 修改提现规则
export function updateWithdrawalRules(data) {
	return request({
		url: path,
		method: 'put',
		data: data
	})
}

// 删除提现规则
export function delWithdrawalRules(id) {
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