import request from '@/utils/request'

// 获取数据概览统计
export function getOverview() {
  return request({
    url: '/anime/statistics/overview',
    method: 'get'
  })
}

// 获取门票销售趋势
export function getTicketTrend(days) {
  return request({
    url: '/anime/statistics/ticketTrend',
    method: 'get',
    params: { days }
  })
}

// 获取收入分布
export function getIncomeDistribution() {
  return request({
    url: '/anime/statistics/exhibitorDistribution',
    method: 'get'
  })
}

// 获取收入支出对比
export function getIncomeExpense() {
  return request({
    url: '/anime/statistics/incomeExpense',
    method: 'get'
  })
}

// 获取实时统计
export function getRealtime() {
  return request({
    url: '/anime/statistics/realtime',
    method: 'get'
  })
}

// 获取比赛统计
export function getCompetitionStats() {
  return request({
    url: '/anime/statistics/competitionStatistics',
    method: 'get'
  })
}

// 获取展位统计
export function getBoothStats() {
  return request({
    url: '/anime/statistics/boothStatistics',
    method: 'get'
  })
}

// 获取仪表盘综合数据
export function getDashboard() {
  return request({
    url: '/anime/statistics/dashboard',
    method: 'get'
  })
}

// 获取月度趋势
export function getMonthlyTrend(months) {
  return request({
    url: '/anime/statistics/monthlyTrend',
    method: 'get',
    params: { months }
  })
}
