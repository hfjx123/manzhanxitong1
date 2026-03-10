import request from '@/utils/request'

// 查询比赛管理列表
export function listCompetitions(query) {
  return request({
    url: '/Anime/competitions/list',
    method: 'get',
    params: query
  })
}

// 查询比赛管理详细
export function getCompetitions(competitionId) {
  return request({
    url: '/Anime/competitions/' + competitionId,
    method: 'get'
  })
}

// 新增比赛管理
export function addCompetitions(data) {
  return request({
    url: '/Anime/competitions',
    method: 'post',
    data: data
  })
}

// 修改比赛管理
export function updateCompetitions(data) {
  return request({
    url: '/Anime/competitions',
    method: 'put',
    data: data
  })
}

// 删除比赛管理
export function delCompetitions(competitionId) {
  return request({
    url: '/Anime/competitions/' + competitionId,
    method: 'delete'
  })
}

// 导出比赛管理（EasyExcel高性能导出）
export function exportCompetitionsEasyExcel(query) {
  return request({
    url: '/Anime/competitions/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
