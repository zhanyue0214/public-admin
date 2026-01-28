import request from '@/utils/request'

let path = '/app/taskRewardConfig';

// 获取详情
export function getMes() {
  return request({
    url: path,
    method: 'get'
  })
}

// 修改
export function updateMes(data) {
  return request({
    url: path,
    method: 'post',
    data: data
  })
}
