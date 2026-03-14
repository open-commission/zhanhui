import request from '@/utils/request'

export function getExhibitions(params) {
  return request({
    url: '/exhibitions',
    method: 'get',
    params
  })
}

export function getExhibitionById(id) {
  return request({
    url: `/exhibitions/${id}`,
    method: 'get'
  })
}

export function createExhibition(data) {
  return request({
    url: '/exhibitions',
    method: 'post',
    data
  })
}

export function updateExhibition(id, data) {
  return request({
    url: `/exhibitions/${id}`,
    method: 'put',
    data
  })
}

export function deleteExhibition(id) {
  return request({
    url: `/exhibitions/${id}`,
    method: 'delete'
  })
}
