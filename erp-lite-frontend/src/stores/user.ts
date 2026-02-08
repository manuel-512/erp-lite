import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
    const token = ref(localStorage.getItem('token') || '')
    const username = ref(localStorage.getItem('username') || '')
    const userId = ref(localStorage.getItem('userId') || '')
    const role = ref(localStorage.getItem('role') || '')

    function setToken(newToken: string) {
        token.value = newToken
        localStorage.setItem('token', newToken)
    }

    function setUserInfo(newUsername: string, newUserId: string, newRole: string) {
        username.value = newUsername
        userId.value = newUserId
        role.value = newRole
        localStorage.setItem('username', newUsername)
        localStorage.setItem('userId', newUserId)
        localStorage.setItem('role', newRole)
    }

    function logout() {
        token.value = ''
        username.value = ''
        userId.value = ''
        role.value = ''
        localStorage.removeItem('token')
        localStorage.removeItem('username')
        localStorage.removeItem('userId')
        localStorage.removeItem('role')
    }

    return { token, username, userId, role, setToken, setUserInfo, logout }
})
