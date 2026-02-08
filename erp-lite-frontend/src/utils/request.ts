import axios from 'axios'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const service = axios.create({
    baseURL: '/api',
    timeout: 5000
})

// Request interceptor
service.interceptors.request.use(
    (config) => {
        const userStore = useUserStore()
        if (userStore.token) {
            config.headers['Authorization'] = 'Bearer ' + userStore.token
        }
        return config
    },
    (error) => {
        return Promise.reject(error)
    }
)

// Response interceptor
service.interceptors.response.use(
    (response) => {
        // [Sliding Window] Check for auto-refreshed token
        const newToken = response.headers['new-token']
        if (newToken) {
            const userStore = useUserStore()
            userStore.setToken(newToken)
        }

        const res = response.data
        // Assuming backend returns { code: 200, data: ..., message: ... }
        if (res.code !== 200) {
            // Handle 401: Unauthorized (Token expired or invalid)
            if (res.code === 401) {
                const userStore = useUserStore()
                userStore.logout()
                location.reload() // Force reload to clear any state and go to login
            }

            ElMessage({
                message: res.message || 'Error',
                type: 'error',
                duration: 5 * 1000
            })
            return Promise.reject(new Error(res.message || 'Error'))
        } else {
            return res
        }
    },
    (error) => {
        console.log('err' + error)
        let message = error.message
        if (error.response && error.response.data) {
            message = error.response.data.message || message
            // Handle 401 from HTTP status
            if (error.response.status === 401) {
                const userStore = useUserStore()
                userStore.logout()
                location.reload()
            }
        }

        ElMessage({
            message: message,
            type: 'error',
            duration: 5 * 1000
        })
        return Promise.reject(error)
    }
)

export default service
