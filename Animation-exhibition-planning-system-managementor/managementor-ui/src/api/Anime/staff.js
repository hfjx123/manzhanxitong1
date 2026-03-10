import request from '@/utils/request'

// 查询人员管理列表
export function listStaff(query) {
  return request({
    url: '/Anime/staff/list',
    method: 'get',
    params: query
  })
}

// 查询人员管理详细
export function getStaff(staffId) {
  return request({
    url: '/Anime/staff/' + staffId,
    method: 'get'
  })
}

// 新增人员管理
export function addStaff(data) {
  return request({
    url: '/Anime/staff',
    method: 'post',
    data: data
  })
}

// 修改人员管理
export function updateStaff(data) {
  return request({
    url: '/Anime/staff',
    method: 'put',
    data: data
  })
}

// 删除人员管理
export function delStaff(staffId) {
  return request({
    url: '/Anime/staff/' + staffId,
    method: 'delete'
  })
}

// 导出人员管理（EasyExcel高性能导出）
export function exportStaffEasyExcel(query) {
  return request({
    url: '/Anime/staff/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
