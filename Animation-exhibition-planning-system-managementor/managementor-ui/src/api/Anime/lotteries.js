import request from '@/utils/request'

// 查询抽奖活动列表
export function listLotteries(query) {
  return request({
    url: '/Anime/lotteries/list',
    method: 'get',
    params: query
  })
}

// 查询抽奖活动详细
export function getLotteries(lotteryId) {
  return request({
    url: '/Anime/lotteries/' + lotteryId,
    method: 'get'
  })
}

// 新增抽奖活动
export function addLotteries(data) {
  return request({
    url: '/Anime/lotteries',
    method: 'post',
    data: data
  })
}

// 修改抽奖活动
export function updateLotteries(data) {
  return request({
    url: '/Anime/lotteries',
    method: 'put',
    data: data
  })
}

// 删除抽奖活动
export function delLotteries(lotteryId) {
  return request({
    url: '/Anime/lotteries/' + lotteryId,
    method: 'delete'
  })
}

// 导出抽奖活动（EasyExcel高性能导出）
export function exportLotteriesEasyExcel(query) {
  return request({
    url: '/Anime/lotteries/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
