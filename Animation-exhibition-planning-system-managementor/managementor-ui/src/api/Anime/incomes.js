import request from '@/utils/request'

// 查询收入管理列表
export function listIncomes(query) {
  return request({
    url: '/Anime/incomes/list',
    method: 'get',
    params: query
  })
}

// 查询收入管理详细
export function getIncomes(incomeId) {
  return request({
    url: '/Anime/incomes/' + incomeId,
    method: 'get'
  })
}

// 新增收入管理
export function addIncomes(data) {
  return request({
    url: '/Anime/incomes',
    method: 'post',
    data: data
  })
}

// 修改收入管理
export function updateIncomes(data) {
  return request({
    url: '/Anime/incomes',
    method: 'put',
    data: data
  })
}

// 删除收入管理
export function delIncomes(incomeId) {
  return request({
    url: '/Anime/incomes/' + incomeId,
    method: 'delete'
  })
}

// 导出收入管理（EasyExcel高性能导出）
export function exportIncomesEasyExcel(query) {
  return request({
    url: '/Anime/incomes/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
