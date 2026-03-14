import request from '@/utils/request'

export function getApplications(params) {
  return request({
    url: '/applications',
    method: 'get',
    params
  })
}

export function getApplicationById(id) {
  return request({
    url: `/applications/${id}`,
    method: 'get'
  })
}

export function createApplication(data) {
  return request({
    url: '/applications',
    method: 'post',
    data
  })
}

export function updateApplication(id, data) {
  return request({
    url: `/applications/${id}`,
    method: 'put',
    data
  })
}

export function approveApplication(id, params) {
  return request({
    url: `/applications/${id}/approve`,
    method: 'post',
    params
  })
}

export function rejectApplication(id, params) {
  return request({
    url: `/applications/${id}/reject`,
    method: 'post',
    params
  })
}

export function deleteApplication(id) {
  return request({
    url: `/applications/${id}`,
    method: 'delete'
  })
}
