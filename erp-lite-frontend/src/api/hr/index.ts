import request from '@/utils/request'

export function clockIn() {
    return request({
        url: '/hr/attendance/clock',
        method: 'post'
    })
}

export function clockOut() {
    return request({
        url: '/hr/attendance/clock-out',
        method: 'post'
    })
}

export function getMyAttendance() {
    return request({
        url: '/hr/attendance/my',
        method: 'get'
    })
}

export function applyLeave(data: any) {
    return request({
        url: '/hr/leaves',
        method: 'post',
        data
    })
}

export function getMyLeaves() {
    return request({
        url: '/hr/leaves/my',
        method: 'get'
    })
}

export function getLeaveApprovals() {
    return request({
        url: '/hr/leaves/approvals',
        method: 'get'
    })
}

export function auditLeave(id: number, data: any) {
    return request({
        url: `/hr/leaves/${id}/audit`,
        method: 'put',
        data
    })
}
