import request from '@/utils/request'

let path = '/app/myCarouselChart';

// 查询轮播图列表
export function listMyCarouselChart(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询轮播图详细
export function getMyCarouselChart(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增轮播图
export function addMyCarouselChart(data) {
	return request({
		url: path,
		method: 'post',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // 上传formData
		}
	})
}

// 修改轮播图
export function updateMyCarouselChart(data) {
	return request({
		url: path + '/edit',
		method: 'post',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // formData
		}
	})
}

// 删除轮播图
export function delMyCarouselChart(id) {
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