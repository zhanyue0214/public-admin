import request from '@/utils/request'

let path = '/app4GameTrial/app4Config';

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
