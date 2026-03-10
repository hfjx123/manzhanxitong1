import request from '@/utils/request'

// 查询问卷管理列表
export function listSurveys(query) {
  return request({
    url: '/Anime/surveys/list',
    method: 'get',
    params: query
  })
}

// 查询问卷管理详细
export function getSurveys(surveyId) {
  return request({
    url: '/Anime/surveys/' + surveyId,
    method: 'get'
  })
}

// 新增问卷管理
export function addSurveys(data) {
  return request({
    url: '/Anime/surveys',
    method: 'post',
    data: data
  })
}

// 修改问卷管理
export function updateSurveys(data) {
  return request({
    url: '/Anime/surveys',
    method: 'put',
    data: data
  })
}

// 删除问卷管理
export function delSurveys(surveyId) {
  return request({
    url: '/Anime/surveys/' + surveyId,
    method: 'delete'
  })
}
