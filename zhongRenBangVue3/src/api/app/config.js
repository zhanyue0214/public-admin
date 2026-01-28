import request from '@/utils/request'

let path = '/app/config';

// 获取详情
export function getConfig() {
  return request({
    url: path,
    method: 'get'
  })
}

// 修改
export function updateConfig(data) {
  return request({
    url: path,
    method: 'post',
    data: data
  })
}

// 获取跳转类型列表
export function getJumpTypeMes() {
  return request({
    url: path + '/getJumpTypeMes',
    method: 'get'
  })
}
