import request from '@/utils/request'

// 查询参展商信息列表
export function listExhibitors(query) {
  return request({
    url: '/Anime/exhibitors/list',
    method: 'get',
    params: query
  })
}

// 查询参展商信息详细
export function getExhibitors(exhibitorId) {
  return request({
    url: '/Anime/exhibitors/' + exhibitorId,
    method: 'get'
  })
}

// 新增参展商信息
export function addExhibitors(data) {
  return request({
    url: '/Anime/exhibitors',
    method: 'post',
    data: data
  })
}

// 修改参展商信息
export function updateExhibitors(data) {
  return request({
    url: '/Anime/exhibitors',
    method: 'put',
    data: data
  })
}

// 删除参展商信息
export function delExhibitors(exhibitorId) {
  return request({
    url: '/Anime/exhibitors/' + exhibitorId,
    method: 'delete'
  })
}

// 导出参展商信息（EasyExcel高性能导出）
export function exportExhibitorsEasyExcel(query) {
  return request({
    url: '/Anime/exhibitors/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
