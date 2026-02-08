import request from '@/utils/request'

export function getCustomers(params: any) {
    return request({
        url: '/crm/customers',
        method: 'get',
        params
    })
}

export function createCustomer(data: any) {
    return request({
        url: '/crm/customers',
        method: 'post',
        data
    })
}

export function assignCustomer(id: number, data: any) {
    return request({
        url: '/crm/customers/' + id + '/assign',
        method: 'post',
        data
    })
}

export function addFollowUp(data: any) {
    return request({
        url: '/crm/followups',
        method: 'post',
        data
    })
}

export function getFollowUps(customerId: number) {
    return request({
        url: '/crm/customers/' + customerId + '/followups',
        method: 'get'
    })
}
