import request from '@/utils/request'

let path = '/app/user';

// 查询用户列表
export function listUser(query) {
  return request({
    url: path + '/list',
    method: 'get',
    params: query
  })
}

// 查询用户详细
export function getUser(id) {
  return request({
    url: path + '/' + id,
    method: 'get'
  })
}

// 新增用户
export function addUser(data) {
  return request({
    url: path,
    method: 'post',
    data: data
  })
}

// 修改用户
export function updateUser(data) {
  return request({
    url: path,
    method: 'put',
    data: data
  })
}

// 删除用户
export function delUser(id) {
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

// 获取用户余额变更类型
export function getUserAmountTypeMes() {
  return request({
    url: path + '/getUserAmountTypeMes',
    method: 'get'
  })
}