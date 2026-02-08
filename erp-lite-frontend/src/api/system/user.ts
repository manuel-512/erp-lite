import request from '@/utils/request'

export function getUserList(params: any) {
    return request({
        url: '/system/users',
        method: 'get',
        params
    })
}

export function createUser(data: any) {
    return request({
        url: '/system/users',
        method: 'post',
        data
    })
}

export function updateUser(id: number, data: any) {
    return request({
        url: '/system/users/' + id,
        method: 'put',
        data
    })
}

export function deleteUser(id: number) {
    return request({
        url: '/system/users/' + id,
        method: 'delete'
    })
}
