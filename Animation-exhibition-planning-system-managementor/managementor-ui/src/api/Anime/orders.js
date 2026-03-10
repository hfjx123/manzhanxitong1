import request from '@/utils/request'

// 查询门票订单列表
export function listOrders(query) {
  return request({
    url: '/Anime/orders/list',
    method: 'get',
    params: query
  })
}

// 查询门票订单详细
export function getOrders(orderId) {
  return request({
    url: '/Anime/orders/' + orderId,
    method: 'get'
  })
}

// 新增门票订单
export function addOrders(data) {
  return request({
    url: '/Anime/orders',
    method: 'post',
    data: data
  })
}

// 修改门票订单
export function updateOrders(data) {
  return request({
    url: '/Anime/orders',
    method: 'put',
    data: data
  })
}

// 删除门票订单
export function delOrders(orderId) {
  return request({
    url: '/Anime/orders/' + orderId,
    method: 'delete'
  })
}

// 导出门票订单（EasyExcel高性能导出）
export function exportOrdersEasyExcel(query) {
  return request({
    url: '/Anime/orders/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
