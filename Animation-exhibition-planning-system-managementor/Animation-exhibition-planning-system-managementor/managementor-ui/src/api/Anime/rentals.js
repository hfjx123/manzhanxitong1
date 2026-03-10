import request from '@/utils/request'

// 查询租赁记录列表
export function listRentals(query) {
  return request({
    url: '/Anime/rentals/list',
    method: 'get',
    params: query
  })
}

// 查询租赁记录详细
export function getRentals(rentalId) {
  return request({
    url: '/Anime/rentals/' + rentalId,
    method: 'get'
  })
}

// 新增租赁记录
export function addRentals(data) {
  return request({
    url: '/Anime/rentals',
    method: 'post',
    data: data
  })
}

// 修改租赁记录
export function updateRentals(data) {
  return request({
    url: '/Anime/rentals',
    method: 'put',
    data: data
  })
}

// 删除租赁记录
export function delRentals(rentalId) {
  return request({
    url: '/Anime/rentals/' + rentalId,
    method: 'delete'
  })
}
