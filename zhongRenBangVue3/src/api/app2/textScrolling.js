import request from '@/utils/request'

let path = '/app2/textScrolling';

// 查询文字滚动列表
export function listTextScrolling(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询文字滚动详细
export function getTextScrolling(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增文字滚动
export function addTextScrolling(data) {
	return request({
		url: path,
		method: 'post',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // 上传formData
		}
	})
}

// 修改文字滚动
export function updateTextScrolling(data) {
	return request({
		url: path + "/edit",
		method: 'post',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // 上传formData
		}
	})
}

// 删除文字滚动
export function delTextScrolling(id) {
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