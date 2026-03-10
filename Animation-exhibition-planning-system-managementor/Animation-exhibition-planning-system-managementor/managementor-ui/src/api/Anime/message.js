import request from '@/utils/request'

// 查询用户信息列表
export function listMessage(query) {
  return request({
    url: '/Anime/message/list',
    method: 'get',
    params: query
  })
}

// 查询用户信息详细
export function getMessage(messageId) {
  return request({
    url: '/Anime/message/' + messageId,
    method: 'get'
  })
}

// 新增用户信息
export function addMessage(data) {
  return request({
    url: '/Anime/message',
    method: 'post',
    data: data
  })
}

// 修改用户信息
export function updateMessage(data) {
  return request({
    url: '/Anime/message',
    method: 'put',
    data: data
  })
}

// 删除用户信息
export function delMessage(messageId) {
  return request({
    url: '/Anime/message/' + messageId,
    method: 'delete'
  })
}
