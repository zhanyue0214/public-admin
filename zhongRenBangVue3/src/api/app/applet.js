import request from '@/utils/request'

let path = '/app/applet';

// 查询小程序管理列表
export function listApplet(query) {
	return request({
		url: path + '/list',
		method: 'get',
		params: query
	})
}

// 查询小程序管理详细
export function getApplet(id) {
	return request({
		url: path + '/' + id,
		method: 'get'
	})
}

// 新增小程序管理
export function addApplet(data) {
	return request({
		url: path,
		method: 'post',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // 上传formData
		}
	})
}

// 修改小程序管理
export function updateApplet(data) {
	return request({
		url: path,
		method: 'put',
		data: data,
		headers: {
			'Content-Type': 'multipart/form-data' // 上传formData
		}
	})
}

// 删除小程序管理
export function delApplet(id) {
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

// 获取所有小程序列表
export async function listAllByRedis() {
	let res = await request({
		url: path + '/listAllByRedis',
		method: 'get'
	})
	let resMes = {
		list: [],
		nameMap: {},
		labelMap: {}
	}
	if (res.code == 200) {
		let list = res.data
		let nameMap = {}
		let labelMap = {}
		for (let i = 0; i < list.length; i++) {
			let single = list[i]
			let label
			if (single.appId == null) {
				label = single.name
			} else {
				label = single.name + '（' + single.appId + '）'
			}
			nameMap[single.appId] = single.name
			labelMap[single.appId] = label
			single.label = label
		}
		resMes.list = list
		resMes.nameMap = nameMap
		resMes.labelMap = labelMap
	}
	return resMes
}

// 获取所有证书类型小程序列表
export function listAllCertificate(id) {
	return request({
		url: path + '/listAllCertificate',
		method: 'get'
	})
}



// 获取小程序模板类型
export function getAppletModelMes() {
	return request({
		url: path + '/getAppletModelMes',
		method: 'get',
	})
}