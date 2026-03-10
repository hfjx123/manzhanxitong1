import request from '@/utils/request'

// 查询投诉建议列表
export function listFeedback(query) {
  return request({
    url: '/Anime/feedback/list',
    method: 'get',
    params: query
  })
}

// 查询投诉建议详细
export function getFeedback(id) {
  return request({
    url: '/Anime/feedback/' + id,
    method: 'get'
  })
}

// 新增投诉建议
export function addFeedback(data) {
  return request({
    url: '/Anime/feedback',
    method: 'post',
    data: data
  })
}

// 修改投诉建议
export function updateFeedback(data) {
  return request({
    url: '/Anime/feedback',
    method: 'put',
    data: data
  })
}

// 删除投诉建议
export function delFeedback(id) {
  return request({
    url: '/Anime/feedback/' + id,
    method: 'delete'
  })
}

// 导出投诉建议（EasyExcel高性能导出）
export function exportFeedbackEasyExcel(query) {
  return request({
    url: '/Anime/feedback/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
