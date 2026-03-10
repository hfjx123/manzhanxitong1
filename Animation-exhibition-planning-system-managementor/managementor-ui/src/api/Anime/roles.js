import request from '@/utils/request'

// 查询角色管理列表
export function listRoles(query) {
  return request({
    url: '/Anime/roles/list',
    method: 'get',
    params: query
  })
}

// 查询角色管理详细
export function getRoles(roleId) {
  return request({
    url: '/Anime/roles/' + roleId,
    method: 'get'
  })
}

// 新增角色管理
export function addRoles(data) {
  return request({
    url: '/Anime/roles',
    method: 'post',
    data: data
  })
}

// 修改角色管理
export function updateRoles(data) {
  return request({
    url: '/Anime/roles',
    method: 'put',
    data: data
  })
}

// 删除角色管理
export function delRoles(roleId) {
  return request({
    url: '/Anime/roles/' + roleId,
    method: 'delete'
  })
}

// 导出角色管理（EasyExcel高性能导出）
export function exportRolesEasyExcel(query) {
  return request({
    url: '/Anime/roles/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
