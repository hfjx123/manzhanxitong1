import request from '@/utils/request'

// 查询展位申请列表
export function listApplications(query) {
  return request({
    url: '/Anime/applications/list',
    method: 'get',
    params: query
  })
}

// 查询展位申请详细
export function getApplications(applicationId) {
  return request({
    url: '/Anime/applications/' + applicationId,
    method: 'get'
  })
}

// 新增展位申请
export function addApplications(data) {
  return request({
    url: '/Anime/applications',
    method: 'post',
    data: data
  })
}

// 修改展位申请
export function updateApplications(data) {
  return request({
    url: '/Anime/applications',
    method: 'put',
    data: data
  })
}

// 删除展位申请
export function delApplications(applicationId) {
  return request({
    url: '/Anime/applications/' + applicationId,
    method: 'delete'
  })
}

// 导出展位申请（EasyExcel高性能导出）
export function exportApplicationsEasyExcel(query) {
  return request({
    url: '/Anime/applications/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
