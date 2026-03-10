import request from '@/utils/request'

// 查询宣传信息列表
export function listAnnouncements(query) {
  return request({
    url: '/Anime/announcements/list',
    method: 'get',
    params: query
  })
}

// 查询宣传信息详细
export function getAnnouncements(announcementId) {
  return request({
    url: '/Anime/announcements/' + announcementId,
    method: 'get'
  })
}

// 新增宣传信息
export function addAnnouncements(data) {
  return request({
    url: '/Anime/announcements',
    method: 'post',
    data: data
  })
}

// 修改宣传信息
export function updateAnnouncements(data) {
  return request({
    url: '/Anime/announcements',
    method: 'put',
    data: data
  })
}

// 删除宣传信息
export function delAnnouncements(announcementId) {
  return request({
    url: '/Anime/announcements/' + announcementId,
    method: 'delete'
  })
}

// 导出宣传信息（EasyExcel高性能导出）
export function exportAnnouncementsEasyExcel(query) {
  return request({
    url: '/Anime/announcements/exportEasyExcel',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
