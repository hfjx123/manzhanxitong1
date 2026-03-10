import request from '@/utils/request'

// 查询动漫服饰列表
export function listCostumes(query) {
  return request({
    url: '/Anime/costumes/list',
    method: 'get',
    params: query
  })
}

// 查询动漫服饰详细
export function getCostumes(costumeId) {
  return request({
    url: '/Anime/costumes/' + costumeId,
    method: 'get'
  })
}

// 新增动漫服饰
export function addCostumes(data) {
  return request({
    url: '/Anime/costumes',
    method: 'post',
    data: data
  })
}

// 修改动漫服饰
export function updateCostumes(data) {
  return request({
    url: '/Anime/costumes',
    method: 'put',
    data: data
  })
}

// 删除动漫服饰
export function delCostumes(costumeId) {
  return request({
    url: '/Anime/costumes/' + costumeId,
    method: 'delete'
  })
}
