import request from '@/utils/request'

// 查询问卷答复列表
export function listResponses(query) {
  return request({
    url: '/Anime/responses/list',
    method: 'get',
    params: query
  })
}

// 查询问卷答复详细
export function getResponses(responseId) {
  return request({
    url: '/Anime/responses/' + responseId,
    method: 'get'
  })
}

// 新增问卷答复
export function addResponses(data) {
  return request({
    url: '/Anime/responses',
    method: 'post',
    data: data
  })
}

// 修改问卷答复
export function updateResponses(data) {
  return request({
    url: '/Anime/responses',
    method: 'put',
    data: data
  })
}

// 删除问卷答复
export function delResponses(responseId) {
  return request({
    url: '/Anime/responses/' + responseId,
    method: 'delete'
  })
}

// 导出问卷答复（EasyExcel高性能导出）
export function exportResponsesEasyExcel(query) {
  return request({
    url: '/Anime/responses/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
