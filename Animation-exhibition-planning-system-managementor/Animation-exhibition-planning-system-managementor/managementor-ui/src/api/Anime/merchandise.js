import request from '@/utils/request'

// 查询动漫周边列表
export function listMerchandise(query) {
  return request({
    url: '/Anime/merchandise/list',
    method: 'get',
    params: query
  })
}

// 查询动漫周边详细
export function getMerchandise(merchId) {
  return request({
    url: '/Anime/merchandise/' + merchId,
    method: 'get'
  })
}

// 新增动漫周边
export function addMerchandise(data) {
  return request({
    url: '/Anime/merchandise',
    method: 'post',
    data: data
  })
}

// 修改动漫周边
export function updateMerchandise(data) {
  return request({
    url: '/Anime/merchandise',
    method: 'put',
    data: data
  })
}

// 删除动漫周边
export function delMerchandise(merchId) {
  return request({
    url: '/Anime/merchandise/' + merchId,
    method: 'delete'
  })
}
