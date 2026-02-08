<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <h3>每日考勤</h3>
          <div>
            <el-button type="primary" @click="handleClockIn" size="small">上班打卡</el-button>
            <el-button type="warning" @click="handleClockOut" size="small">下班打卡</el-button>
          </div>
        </div>
      </template>
      
      <el-table :data="attendanceList" stripe size="small" style="width: 100%">
        <el-table-column prop="date" label="日期" width="180" />
        <el-table-column prop="clockInTime" label="上班时间" width="180">
          <template #default="scope">
            {{ formatTime(scope.row.clockInTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="clockOutTime" label="下班时间" width="180">
          <template #default="scope">
            {{ formatTime(scope.row.clockOutTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态">
          <template #default="scope">
             <el-tag :type="getStatusType(scope.row.status)" size="small">
                 {{ getStatusText(scope.row.status) }}
             </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getMyAttendance, clockIn, clockOut } from '@/api/hr'
import { ElMessage } from 'element-plus'

const attendanceList = ref([])

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  try {
    const res: any = await getMyAttendance()
    attendanceList.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const handleClockIn = async () => {
  try {
    await clockIn()
    ElMessage.success('上班打卡成功')
    fetchData()
  } catch (e) {
    console.error(e)
  }
}

const handleClockOut = async () => {
  try {
    await clockOut()
    ElMessage.success('下班打卡成功')
    fetchData()
  } catch (e) {
    console.error(e)
  }
}

const formatTime = (timeStr: string) => {
  if (!timeStr) return '--'
  return new Date(timeStr).toLocaleTimeString()
}

const getStatusType = (status: number) => {
  const map: any = { 0: 'success', 1: 'warning', 2: 'warning', 3: 'danger' }
  return map[status] || 'info'
}

const getStatusText = (status: number) => {
  // 0:正常, 1:迟到, 2:早退, 3:缺勤
  const map: any = { 0: '正常', 1: '迟到', 2: '早退', 3: '缺勤' }
  return map[status] || '未知'
}
</script>

<style scoped>
.app-container {
  padding: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
