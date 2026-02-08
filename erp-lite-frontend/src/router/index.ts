import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

import Login from '@/views/login/index.vue'
import Layout from '@/layout/index.vue'

const router = createRouter({
    history: createWebHistory(),
    routes: [
        {
            path: '/login',
            name: 'Login',
            component: Login,
            meta: { hidden: true, title: '登录' }
        },
        {
            path: '/',
            component: Layout,
            redirect: '/dashboard',
            children: [
                {
                    path: 'dashboard',
                    component: () => import('@/views/dashboard/index.vue'),
                    name: 'Dashboard',
                    meta: { title: '仪表盘' }
                },
                // System
                {
                    path: '/system/users',
                    component: () => import('@/views/system/users/index.vue'),
                    name: 'Users',
                    meta: { title: '用户管理' }
                },
                {
                    path: '/system/roles',
                    component: () => import('@/views/system/roles/index.vue'),
                    name: 'Roles',
                    meta: { title: '角色管理' }
                },
                // HR
                {
                    path: '/hr/attendance',
                    component: () => import('@/views/hr/attendance/index.vue'),
                    name: 'Attendance',
                    meta: { title: '考勤打卡' }
                },
                {
                    path: '/hr/leaves',
                    component: () => import('@/views/hr/leaves/index.vue'),
                    name: 'Leaves',
                    meta: { title: '请假申请' }
                },
                {
                    path: '/hr/approvals',
                    component: () => import('@/views/hr/approvals/index.vue'),
                    name: 'LeaveApprovals',
                    meta: { title: '审批管理' }
                },
                // Finance
                {
                    path: '/finance/reimbursements',
                    component: () => import('@/views/finance/reimbursements/index.vue'),
                    name: 'Reimbursements',
                    meta: { title: '报销申请' }
                },
                {
                    path: '/finance/audit',
                    component: () => import('@/views/finance/audit/index.vue'),
                    name: 'FinanceAudit',
                    meta: { title: '财务审核' }
                },
                // CRM
                {
                    path: '/crm/customers',
                    component: () => import('@/views/crm/customers/index.vue'),
                    name: 'Customers',
                    meta: { title: '客户列表' }
                }
            ]
        }
    ]
})

import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

NProgress.configure({ showSpinner: false })

router.beforeEach((to, from, next) => {
    NProgress.start()
    const userStore = useUserStore()

    // Set page title
    if (to.meta.title) {
        document.title = `${to.meta.title} - ERP Lite`
    } else {
        document.title = 'ERP Lite'
    }

    if (to.path === '/login') {
        next()
    } else {
        if (userStore.token) {
            next()
        } else {
            next('/login')
        }
    }
})

router.afterEach(() => {
    NProgress.done()
})

export default router
