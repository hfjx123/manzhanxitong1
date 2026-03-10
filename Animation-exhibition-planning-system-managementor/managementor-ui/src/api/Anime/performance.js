import request from '@/utils/request'

// 查询表演管理列表
export function listPerformance(query) {
  return request({
    url: '/Anime/performance/list',
    method: 'get',
    params: query
  })
}

// 查询表演管理详细
export function getPerformance(performanceId) {
  return request({
    url: '/Anime/performance/' + performanceId,
    method: 'get'
  })
}

// 新增表演管理
export function addPerformance(data) {
  return request({
    url: '/Anime/performance',
    method: 'post',
    data: data
  })
}

// 修改表演管理
export function updatePerformance(data) {
  return request({
    url: '/Anime/performance',
    method: 'put',
    data: data
  })
}

// 删除表演管理
export function delPerformance(performanceId) {
  return request({
    url: '/Anime/performance/' + performanceId,
    method: 'delete'
  })
}

// 导出表演管理（EasyExcel高性能导出）
export function exportPerformanceEasyExcel(query) {
  return request({
    url: '/Anime/performance/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
