<template>
  <div class="common-layout">
    <el-container>
      <!-- Sidebar -->
      <el-aside :width="isCollapse ? '64px' : '240px'" class="aside hidden-md-and-down">
        <div class="logo">
            <el-icon class="logo-icon"><Monitor /></el-icon>
            <span class="logo-text" v-show="!isCollapse">ERP 精简版</span>
        </div>
        <el-menu
          router
          :default-active="$route.path"
          background-color="#172b4d"
          text-color="#b3bac5"
          active-text-color="#ffffff"
          class="el-menu-vertical"
          :collapse="isCollapse"
          :collapse-transition="false"
        >
          <el-menu-item index="/dashboard">
            <el-icon><Odometer /></el-icon>
            <template #title>仪表盘</template>
          </el-menu-item>
          
          <el-sub-menu index="/system">
            <template #title>
              <el-icon><Setting /></el-icon>
              <span>系统管理</span>
            </template>
            <el-menu-item index="/system/users">用户管理</el-menu-item>
            <el-menu-item index="/system/roles">角色管理</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="/hr">
            <template #title>
              <el-icon><User /></el-icon>
              <span>人资考勤</span>
            </template>
            <el-menu-item index="/hr/attendance">考勤打卡</el-menu-item>
            <el-menu-item index="/hr/leaves">请假申请</el-menu-item>
            <el-menu-item index="/hr/approvals">审批管理</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="/finance">
            <template #title>
              <el-icon><Money /></el-icon>
              <span>财务管理</span>
            </template>
            <el-menu-item index="/finance/reimbursements">报销申请</el-menu-item>
            <el-menu-item index="/finance/audit">财务审核</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="/crm">
            <template #title>
              <el-icon><Files /></el-icon>
              <span>客户管理</span>
            </template>
            <el-menu-item index="/crm/customers">客户列表</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-aside>
      
      <el-container>
        <el-header class="header">
          <div class="left-panel">
            <!-- Unified Nav Toggle -->
            <div class="nav-toggle" @click="toggleNav">
                <el-icon v-if="isMobile || isCollapse"><Expand /></el-icon>
                <el-icon v-else><Fold /></el-icon>
            </div>
            
            <div class="breadcrumb">
                <span>当前: {{ $route.meta.title }}</span>
            </div>
          </div>
          
          <div class="right-menu">
            <el-dropdown>
              <span class="el-dropdown-link">
                <el-avatar :size="30" class="user-avatar">{{ userStore.username.charAt(0).toUpperCase() }}</el-avatar>
                <span style="margin-left: 8px;">{{ userStore.username }}</span>
                <el-icon class="el-icon--right"><arrow-down /></el-icon>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="handleLogout">
                    退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>
        
        <el-main class="main-content">
          <router-view />
        </el-main>
      </el-container>

      <!-- Mobile Drawer -->
      <el-drawer
        v-model="drawerVisible"
        direction="ltr"
        size="240px"
        :with-header="false"
        class="mobile-drawer"
      >
         <div class="logo mobile-logo">
            <el-icon class="logo-icon"><Monitor /></el-icon>
            <span class="logo-text">ERP 精简版</span>
        </div>
        <el-menu
          router
          :default-active="$route.path"
          background-color="#172b4d"
          text-color="#b3bac5"
          active-text-color="#ffffff"
          class="el-menu-vertical"
          @select="drawerVisible = false"
        >
          <el-menu-item index="/dashboard">
            <el-icon><Odometer /></el-icon>
            <span>仪表盘</span>
          </el-menu-item>
          
          <el-sub-menu index="/system">
            <template #title>
              <el-icon><Setting /></el-icon>
              <span>系统管理</span>
            </template>
            <el-menu-item index="/system/users">用户管理</el-menu-item>
            <el-menu-item index="/system/roles">角色管理</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="/hr">
            <template #title>
              <el-icon><User /></el-icon>
              <span>人资考勤</span>
            </template>
            <el-menu-item index="/hr/attendance">考勤打卡</el-menu-item>
            <el-menu-item index="/hr/leaves">请假申请</el-menu-item>
            <el-menu-item index="/hr/approvals">审批管理</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="/finance">
            <template #title>
              <el-icon><Money /></el-icon>
              <span>财务管理</span>
            </template>
            <el-menu-item index="/finance/reimbursements">报销申请</el-menu-item>
            <el-menu-item index="/finance/audit">财务审核</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="/crm">
            <template #title>
              <el-icon><Files /></el-icon>
              <span>客户管理</span>
            </template>
            <el-menu-item index="/crm/customers">客户列表</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-drawer>
    </el-container>
  </div>
</template>

<script setup lang="ts">
import { useUserStore } from '@/stores/user'
import { useRouter } from 'vue-router'
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Odometer, Setting, User, Money, Files, ArrowDown, Monitor, Expand, Fold } from '@element-plus/icons-vue'

const userStore = useUserStore()
const router = useRouter()
const isZh = ref(document.body.classList.contains('lang-zh'))
const drawerVisible = ref(false)
const isCollapse = ref(false)
const isMobile = ref(false)

const checkMobile = () => {
    isMobile.value = window.innerWidth < 768
}

// Initial check and event listener
checkMobile()
window.addEventListener('resize', checkMobile)

const handleLogout = () => {
  userStore.logout()
  router.push('/login')
  ElMessage.success('退出登录！')
}

const toggleLanguage = () => {
    isZh.value = !isZh.value
    if (isZh.value) {
        document.body.classList.add('lang-zh')
    } else {
        document.body.classList.remove('lang-zh')
    }
}

const toggleNav = () => {
  if (isMobile.value) {
    drawerVisible.value = true
  } else {
    isCollapse.value = !isCollapse.value
  }
}
</script>

<style scoped>
.common-layout,
.el-container {
  height: 100vh;
  overflow: hidden;
}

.aside {
  background-color: var(--bg-sidebar);
  color: white;
  transition: width 0.3s;
  overflow-y: auto;
  border-right: 1px solid rgba(255,255,255,0.1);
}

.logo {
  height: var(--header-height);
  line-height: var(--header-height);
  padding: 0 20px;
  font-size: 16px;
  font-weight: 600;
  color: #fff;
  background-color: rgba(0,0,0,0.1);
  display: flex;
  align-items: center;
  gap: 10px;
  overflow: hidden;
  white-space: nowrap;
}
.logo-icon { font-size: 20px; color: #36b37e; }

.el-menu {
  border-right: none;
}
.el-menu-item.is-active {
    background-color: rgba(255,255,255,0.1) !important;
    font-weight: 600;
}

.header {
  height: var(--header-height) !important;
  background-color: var(--bg-header);
  border-bottom: 1px solid var(--border-color);
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 24px;
  box-shadow: 0 1px 2px rgba(0,0,0,0.03);
  z-index: 10;
}

.main-content {
    background-color: var(--bg-body);
    padding: 0;
    overflow-y: auto;
}

.el-dropdown-link {
  cursor: pointer;
  display: flex;
  align-items: center;
  color: var(--text-primary);
}
.user-avatar {
    background: #0052cc;
    font-size: 14px;
}

/* Responsiveness */
@media (max-width: 768px) {
    .aside { width: 0 !important; overflow: hidden; padding: 0; }
    .header { padding: 0 12px; }
}

.left-panel {
    display: flex;
    align-items: center;
    gap: 10px;
}

.nav-toggle {
    cursor: pointer;
    font-size: 20px;
    display: flex;
    align-items: center;
    color: var(--text-primary);
    margin-right: 15px;
}
.nav-toggle:hover {
    color: var(--primary-color);
}
</style>

<style>
.mobile-drawer .el-drawer__body {
    padding: 0 !important;
    background-color: #172b4d !important;
}
.mobile-logo {
    color: white;
    background: #172b4d; 
    border-bottom: 1px solid rgba(255,255,255,0.1);
}
</style>
