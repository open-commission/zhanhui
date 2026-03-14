import request from '@/utils/request'

export function getAppointments(params) {
  return request({
    url: '/appointments',
    method: 'get',
    params
  })
}

export function createAppointment(data) {
  return request({
    url: '/appointments',
    method: 'post',
    data
  })
}

export function confirmAppointment(id, params) {
  return request({
    url: `/appointments/${id}/confirm`,
    method: 'post',
    params
  })
}

export function rejectAppointment(id, params) {
  return request({
    url: `/appointments/${id}/reject`,
    method: 'post',
    params
  })
}

export function deleteAppointment(id) {
  return request({
    url: `/appointments/${id}`,
    method: 'delete'
  })
}
