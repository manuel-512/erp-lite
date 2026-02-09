<template>
  <div class="login-container">
    <div class="login-box">
      <h2><span class="label-en">ERP Lite System</span><span class="label-zh">ERP 精简版系统</span></h2>
      <el-form :model="loginForm" :rules="rules" ref="loginFormRef" label-width="0">
        <el-form-item prop="username">
          <el-input v-model="loginForm.username"  placeholder="用户名">
             <template #prefix><el-icon class="el-input__icon"><User /></el-icon></template>
          </el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="loginForm.password"  type="password" placeholder="密码" show-password @keyup.enter="handleLogin">
             <template #prefix><el-icon class="el-input__icon"><Lock /></el-icon></template>
          </el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="loading" class="login-btn" @click="handleLogin">
              <span class="label-en">Login</span><span class="label-zh">登录</span>
          </el-button>
        </el-form-item>
        <el-form-item>
          <div class="auth-links">
            <el-link type="primary" @click="showRegisterDialog">注册新账号</el-link>
            <el-link type="primary" @click="showResetPasswordDialog">忘记密码?</el-link>
          </div>
        </el-form-item>
      </el-form>
    </div>

    <!-- 注册对话框 -->
    <el-dialog v-model="registerDialogVisible" title="用户注册" width="400px">
      <el-form :model="registerForm" :rules="registerRules" ref="registerFormRef" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="registerForm.username" placeholder="请输入用户名(3-50个字符)" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="registerForm.password" type="password" placeholder="请输入密码(6-20个字符)" show-password />
        </el-form-item>
        <el-form-item label="真实姓名" prop="realName">
          <el-input v-model="registerForm.realName" placeholder="请输入真实姓名(可选)" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="registerDialogVisible = false">取消</el-button>
          <el-button type="primary" :loading="registerLoading" @click="handleRegister">注册</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 密码重置对话框 -->
    <el-dialog v-model="resetPasswordDialogVisible" title="重置密码" width="400px">
      <el-form :model="resetPasswordForm" :rules="resetPasswordRules" ref="resetPasswordFormRef" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="resetPasswordForm.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <el-input v-model="resetPasswordForm.newPassword" type="password" placeholder="请输入新密码(6-20个字符)" show-password />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="resetPasswordDialogVisible = false">取消</el-button>
          <el-button type="primary" :loading="resetPasswordLoading" @click="handleResetPassword">重置密码</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { login, register, resetPassword } from '@/api/auth'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()
const loading = ref(false)
const loginFormRef = ref()

const loginForm = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [{ required: true, message: 'Please input username', trigger: 'blur' }],
  password: [{ required: true, message: 'Please input password', trigger: 'blur' }]
}

const handleLogin = async () => {
  if (!loginFormRef.value) return
  
  await loginFormRef.value.validate(async (valid: boolean) => {
    if (valid) {
      loading.value = true
      try {
        const res: any = await login(loginForm)
        // res.data -> { token, username, userId, role }
        const { token, username, userId, role } = res.data
        userStore.setToken(token)
        userStore.setUserInfo(username, userId, role)
        
        ElMessage.success('登录成功！')
        router.push('/')
      } catch (error) {
        console.error(error)
      } finally {
        loading.value = false
      }
    }
  })
}

// 注册功能
const registerDialogVisible = ref(false)
const registerLoading = ref(false)
const registerFormRef = ref()
const registerForm = reactive({
  username: '',
  password: '',
  realName: ''
})

const registerRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 50, message: '用户名长度在3-50个字符之间', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在6-20个字符之间', trigger: 'blur' }
  ]
}

const showRegisterDialog = () => {
  registerDialogVisible.value = true
  // 清空表单
  registerForm.username = ''
  registerForm.password = ''
  registerForm.realName = ''
}

const handleRegister = async () => {
  if (!registerFormRef.value) return
  
  await registerFormRef.value.validate(async (valid: boolean) => {
    if (valid) {
      registerLoading.value = true
      try {
        await register(registerForm)
        ElMessage.success('注册成功!请使用新账号登录')
        registerDialogVisible.value = false
        // 自动填充用户名
        loginForm.username = registerForm.username
        loginForm.password = ''
      } catch (error: any) {
        ElMessage.error(error.message || '注册失败')
      } finally {
        registerLoading.value = false
      }
    }
  })
}

// 密码重置功能
const resetPasswordDialogVisible = ref(false)
const resetPasswordLoading = ref(false)
const resetPasswordFormRef = ref()
const resetPasswordForm = reactive({
  username: '',
  newPassword: ''
})

const resetPasswordRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在6-20个字符之间', trigger: 'blur' }
  ]
}

const showResetPasswordDialog = () => {
  resetPasswordDialogVisible.value = true
  // 清空表单
  resetPasswordForm.username = ''
  resetPasswordForm.newPassword = ''
}

const handleResetPassword = async () => {
  if (!resetPasswordFormRef.value) return
  
  await resetPasswordFormRef.value.validate(async (valid: boolean) => {
    if (valid) {
      resetPasswordLoading.value = true
      try {
        await resetPassword(resetPasswordForm)
        ElMessage.success('密码重置成功!请使用新密码登录')
        resetPasswordDialogVisible.value = false
        // 自动填充用户名
        loginForm.username = resetPasswordForm.username
        loginForm.password = ''
      } catch (error: any) {
        ElMessage.error(error.message || '密码重置失败')
      } finally {
        resetPasswordLoading.value = false
      }
    }
  })
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f0f2f5;
  background-image: url('https://gw.alipayobjects.com/zos/rmsportal/TVYTbAXWheQpRcWDaDMu.svg'); /* Example bg */
}

.login-box {
  width: 400px;
  padding: 40px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  text-align: center;
}

h2 {
  margin-bottom: 30px;
  color: #333;
}

.login-btn {
  width: 100%;
}

.auth-links {
  display: flex;
  justify-content: space-between;
  width: 100%;
  margin-top: -10px;
}
</style>
