import request from '@/utils/request'

// 查询支出管理列表
export function listExpenses(query) {
  return request({
    url: '/Anime/expenses/list',
    method: 'get',
    params: query
  })
}

// 查询支出管理详细
export function getExpenses(expenseId) {
  return request({
    url: '/Anime/expenses/' + expenseId,
    method: 'get'
  })
}

// 新增支出管理
export function addExpenses(data) {
  return request({
    url: '/Anime/expenses',
    method: 'post',
    data: data
  })
}

// 修改支出管理
export function updateExpenses(data) {
  return request({
    url: '/Anime/expenses',
    method: 'put',
    data: data
  })
}

// 删除支出管理
export function delExpenses(expenseId) {
  return request({
    url: '/Anime/expenses/' + expenseId,
    method: 'delete'
  })
}

// 导出支出管理（EasyExcel高性能导出）
export function exportExpensesEasyExcel(query) {
  return request({
    url: '/Anime/expenses/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
