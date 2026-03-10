import request from '@/utils/request'

// 查询用户账号列表
export function listAccount(query) {
  return request({
    url: '/Anime/account/list',
    method: 'get',
    params: query
  })
}

// 查询用户账号详细
export function getAccount(accountId) {
  return request({
    url: '/Anime/account/' + accountId,
    method: 'get'
  })
}

// 新增用户账号
export function addAccount(data) {
  return request({
    url: '/Anime/account',
    method: 'post',
    data: data
  })
}

// 修改用户账号
export function updateAccount(data) {
  return request({
    url: '/Anime/account',
    method: 'put',
    data: data
  })
}

// 删除用户账号
export function delAccount(accountId) {
  return request({
    url: '/Anime/account/' + accountId,
    method: 'delete'
  })
}

// 导出用户账号（EasyExcel高性能导出）
export function exportAccountEasyExcel(query) {
  return request({
    url: '/Anime/account/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
