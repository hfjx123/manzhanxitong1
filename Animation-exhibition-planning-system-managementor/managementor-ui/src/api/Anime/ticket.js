import request from '@/utils/request'

// 查询门票管理列表
export function listTicket(query) {
  return request({
    url: '/Anime/ticket/list',
    method: 'get',
    params: query
  })
}

// 查询门票管理详细
export function getTicket(ticketId) {
  return request({
    url: '/Anime/ticket/' + ticketId,
    method: 'get'
  })
}

// 新增门票管理
export function addTicket(data) {
  return request({
    url: '/Anime/ticket',
    method: 'post',
    data: data
  })
}

// 修改门票管理
export function updateTicket(data) {
  return request({
    url: '/Anime/ticket',
    method: 'put',
    data: data
  })
}

// 删除门票管理
export function delTicket(ticketId) {
  return request({
    url: '/Anime/ticket/' + ticketId,
    method: 'delete'
  })
}

// 导出门票管理（EasyExcel高性能导出）
export function exportTicketEasyExcel(query) {
  return request({
    url: '/Anime/ticket/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
