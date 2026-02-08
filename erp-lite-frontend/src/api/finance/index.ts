import request from '@/utils/request'

export function submitReimbursement(data: any) {
    return request({
        url: '/finance/reimbursements',
        method: 'post',
        data
    })
}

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

export function getReimbursementApprovals() {
    return request({
        url: '/finance/reimbursements/audit',
        method: 'get'
    })
}

export function updateReimbursementStatus(id: number, data: any) {
    return request({
        url: `/finance/reimbursements/${id}/status`,
        method: 'put',
        data
    })
}
