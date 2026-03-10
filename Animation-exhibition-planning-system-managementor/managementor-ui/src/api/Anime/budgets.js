import request from '@/utils/request'

// 查询预算管理列表
export function listBudgets(query) {
  return request({
    url: '/Anime/budgets/list',
    method: 'get',
    params: query
  })
}

// 查询预算管理详细
export function getBudgets(budgetId) {
  return request({
    url: '/Anime/budgets/' + budgetId,
    method: 'get'
  })
}

// 新增预算管理
export function addBudgets(data) {
  return request({
    url: '/Anime/budgets',
    method: 'post',
    data: data
  })
}

// 修改预算管理
export function updateBudgets(data) {
  return request({
    url: '/Anime/budgets',
    method: 'put',
    data: data
  })
}

// 删除预算管理
export function delBudgets(budgetId) {
  return request({
    url: '/Anime/budgets/' + budgetId,
    method: 'delete'
  })
}

// 导出预算管理（EasyExcel高性能导出）
export function exportBudgetsEasyExcel(query) {
  return request({
    url: '/Anime/budgets/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
