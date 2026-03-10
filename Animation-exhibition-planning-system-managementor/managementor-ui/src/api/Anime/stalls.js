import request from '@/utils/request'

// 查询餐饮管理列表
export function listStalls(query) {
  return request({
    url: '/Anime/stalls/list',
    method: 'get',
    params: query
  })
}

// 查询餐饮管理详细
export function getStalls(stallId) {
  return request({
    url: '/Anime/stalls/' + stallId,
    method: 'get'
  })
}

// 新增餐饮管理
export function addStalls(data) {
  return request({
    url: '/Anime/stalls',
    method: 'post',
    data: data
  })
}

// 修改餐饮管理
export function updateStalls(data) {
  return request({
    url: '/Anime/stalls',
    method: 'put',
    data: data
  })
}

// 删除餐饮管理
export function delStalls(stallId) {
  return request({
    url: '/Anime/stalls/' + stallId,
    method: 'delete'
  })
}

// 导出餐饮管理（EasyExcel高性能导出）
export function exportStallsEasyExcel(query) {
  return request({
    url: '/Anime/stalls/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
