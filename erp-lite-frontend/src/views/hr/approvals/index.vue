<template>
  <div class="app-container">
    <el-card>
       <div style="margin-bottom: 20px;">
         <h3>请假审批</h3>
       </div>
       
       <el-table :data="list" stripe size="small">
         <el-table-column prop="userId" label="用户ID" width="100" />
         <el-table-column prop="type" label="类型">
           <template #default="scope">
             <span>{{ getTypeText(scope.row.type) }}</span>
           </template>
         </el-table-column>
         <el-table-column prop="startTime" label="开始时间" width="180">
            <template #default="scope">{{ formatDate(scope.row.startTime) }}</template>
         </el-table-column>
         <el-table-column prop="endTime" label="结束时间" width="180">
            <template #default="scope">{{ formatDate(scope.row.endTime) }}</template>
         </el-table-column>
         <el-table-column prop="reason" label="事由" />
         <el-table-column label="操作" width="200">
           <template #default="scope">
             <el-button type="success" size="small" @click="handleAudit(scope.row, 1)">通过</el-button>
             <el-button type="danger" size="small" @click="handleAudit(scope.row, 2)">驳回</el-button>
           </template>
         </el-table-column>
       </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getLeaveApprovals, auditLeave } from '@/api/hr'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const list = ref([])
const userStore = useUserStore()

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  try {
    const res: any = await getLeaveApprovals()
    list.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const handleAudit = async (row: any, status: number) => {
    try {
        await auditLeave(row.id, { 
            status: status,
            approverId: Number(userStore.userId) || 1
        })
        ElMessage.success('操作成功')
        fetchData()
    } catch(e) { console.error(e) }
}

const formatDate = (dateStr: string) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString()
}

const getTypeText = (type: number) => {
  const map: any = { 0: '病假', 1: '事假', 2: '年假' }
  return map[type] || '其他'
}
</script>

<style scoped>
.app-container { padding: 20px; }
</style>
