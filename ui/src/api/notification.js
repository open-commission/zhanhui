import request from '@/utils/request'

export function getNotifications(params) {
  return request({
    url: '/notifications',
    method: 'get',
    params
  })
}

export function markAsRead(id) {
  return request({
    url: `/notifications/${id}/read`,
    method: 'post'
  })
}

export function markAllAsRead(userId) {
  return request({
    url: '/notifications/read-all',
    method: 'post',
    params: { userId }
  })
}
