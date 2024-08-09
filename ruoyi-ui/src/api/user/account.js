import request from '@/utils/request'

// 查询登录日志列表
export function list(query) {
  return request({
    url: '/system/account/list',
    method: 'get',
    params: query
  })
}

// 删除登录日志
export function getinfo(id) {
  return request({
    url: '/system/account/getinfo/' + id,
    method: 'get'
  })
}

// 修改用户
export function updateAccount(data) {
  return request({
    url: '/system/account/update',
    method: 'put',
    data: data
  })
}
