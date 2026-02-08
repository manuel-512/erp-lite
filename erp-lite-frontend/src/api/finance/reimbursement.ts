import request from '@/utils/request'

export function getMyReimbursements() {
  return request({
    url: '/finance/reimbursements',
    method: 'get'
  })
}

export function getReimbursementDetail(id: number) {
  return request({
    url: '/finance/reimbursements/' + id,
    method: 'get'
  })
}

export function submitReimbursement(data: any) {
  return request({
    url: '/finance/reimbursements',
    method: 'post',
    data
  })
}
