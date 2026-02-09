import request from '@/utils/request'

export function login(data: any) {
    return request({
        url: '/auth/login',
        method: 'post',
        data
    })
}

export function register(data: { username: string; password: string; realName?: string }) {
    return request({
        url: '/auth/register',
        method: 'post',
        data
    })
}

export function resetPassword(data: { username: string; newPassword: string }) {
    return request({
        url: '/auth/reset-password',
        method: 'post',
        data
    })
}

export function logout() {
    return request({
        url: '/auth/logout',
        method: 'post'
    })
}
