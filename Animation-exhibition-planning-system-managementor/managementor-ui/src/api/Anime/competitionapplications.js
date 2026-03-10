import request from '@/utils/request'

// 查询比赛申请列表
export function listCompetitionapplications(query) {
  return request({
    url: '/Anime/competitionapplications/list',
    method: 'get',
    params: query
  })
}

// 查询比赛申请详细
export function getCompetitionapplications(applicationId) {
  return request({
    url: '/Anime/competitionapplications/' + applicationId,
    method: 'get'
  })
}

// 新增比赛申请
export function addCompetitionapplications(data) {
  return request({
    url: '/Anime/competitionapplications',
    method: 'post',
    data: data
  })
}

// 修改比赛申请
export function updateCompetitionapplications(data) {
  return request({
    url: '/Anime/competitionapplications',
    method: 'put',
    data: data
  })
}

// 删除比赛申请
export function delCompetitionapplications(applicationId) {
  return request({
    url: '/Anime/competitionapplications/' + applicationId,
    method: 'delete'
  })
}

// 导出比赛申请（EasyExcel高性能导出）
export function exportCompetitionapplicationsEasyExcel(query) {
  return request({
    url: '/Anime/competitionapplications/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
