import request from '@/utils/request'

// 查询用户角色关联列表
export function listRoless(query) {
  return request({
    url: '/Anime/roless/list',
    method: 'get',
    params: query
  })
}

// 查询用户角色关联详细
export function getRoless(id) {
  return request({
    url: '/Anime/roless/' + id,
    method: 'get'
  })
}

// 新增用户角色关联
export function addRoless(data) {
  return request({
    url: '/Anime/roless',
    method: 'post',
    data: data
  })
}

// 修改用户角色关联
export function updateRoless(data) {
  return request({
    url: '/Anime/roless',
    method: 'put',
    data: data
  })
}

// 删除用户角色关联
export function delRoless(id) {
  return request({
    url: '/Anime/roless/' + id,
    method: 'delete'
  })
}

// 导出用户角色关联（EasyExcel高性能导出）
export function exportRolessEasyExcel(query) {
  return request({
    url: '/Anime/roless/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
