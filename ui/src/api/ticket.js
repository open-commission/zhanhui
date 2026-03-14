import request from '@/utils/request'

export function getTickets(params) {
  return request({
    url: '/tickets',
    method: 'get',
    params
  })
}

export function createTicket(data) {
  return request({
    url: '/tickets',
    method: 'post',
    data
  })
}

export function useTicket(id) {
  return request({
    url: `/tickets/${id}/use`,
    method: 'post'
  })
}

export function deleteTicket(id) {
  return request({
    url: `/tickets/${id}`,
    method: 'delete'
  })
}
