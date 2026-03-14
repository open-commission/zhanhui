import request from '@/utils/request'

export function getBooths(params) {
  return request({
    url: '/booths',
    method: 'get',
    params
  })
}

export function getBoothById(id) {
  return request({
    url: `/booths/${id}`,
    method: 'get'
  })
}

export function createBooth(data) {
  return request({
    url: '/booths',
    method: 'post',
    data
  })
}

export function updateBooth(id, data) {
  return request({
    url: `/booths/${id}`,
    method: 'put',
    data
  })
}

export function deleteBooth(id) {
  return request({
    url: `/booths/${id}`,
    method: 'delete'
  })
}

export function updateBoothStatus(id, status) {
  return request({
    url: `/booths/${id}/status`,
    method: 'put',
    params: { status }
  })
}
