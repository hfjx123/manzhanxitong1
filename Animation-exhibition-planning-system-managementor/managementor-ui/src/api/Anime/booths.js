import request from '@/utils/request'

// 查询展位管理列表
export function listBooths(query) {
  return request({
    url: '/Anime/booths/list',
    method: 'get',
    params: query
  })
}

// 查询展位管理详细
export function getBooths(boothId) {
  return request({
    url: '/Anime/booths/' + boothId,
    method: 'get'
  })
}

// 新增展位管理
export function addBooths(data) {
  return request({
    url: '/Anime/booths',
    method: 'post',
    data: data
  })
}

// 修改展位管理
export function updateBooths(data) {
  return request({
    url: '/Anime/booths',
    method: 'put',
    data: data
  })
}

// 删除展位管理
export function delBooths(boothId) {
  return request({
    url: '/Anime/booths/' + boothId,
    method: 'delete'
  })
}

// 导出展位管理（EasyExcel高性能导出）
export function exportBoothsEasyExcel(query) {
  return request({
    url: '/Anime/booths/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
