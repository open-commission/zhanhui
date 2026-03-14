import request from '@/utils/request'

export function getFeedbacks(params) {
  return request({
    url: '/feedbacks',
    method: 'get',
    params
  })
}

export function createFeedback(data) {
  return request({
    url: '/feedbacks',
    method: 'post',
    data
  })
}

export function replyFeedback(id, params) {
  return request({
    url: `/feedbacks/${id}/reply`,
    method: 'post',
    params
  })
}

export function deleteFeedback(id) {
  return request({
    url: `/feedbacks/${id}`,
    method: 'delete'
  })
}
