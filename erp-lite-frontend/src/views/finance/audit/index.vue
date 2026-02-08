<template>
  <div class="app-container">
    <el-card>
       <div style="margin-bottom: 20px;">
         <h3>报销审核</h3>
       </div>
       
       <el-table :data="list" stripe size="small">
         <el-table-column prop="id" label="ID" width="80" />
         <el-table-column prop="userId" label="申请人ID" width="120" />
         <el-table-column prop="title" label="标题" />
         <el-table-column prop="totalAmount" label="金额">
           <template #default="scope">
             ¥{{ scope.row.totalAmount }}
           </template>
         </el-table-column>
         <el-table-column prop="createTime" label="申请时间">
           <template #default="scope">{{ formatDate(scope.row.createTime) }}</template>
         </el-table-column>
         <el-table-column label="操作" width="300">
           <template #default="scope">
             <el-button type="success" size="small" @click="handleStatus(scope.row, 1)">通过</el-button>
             <el-button type="danger" size="small" @click="handleStatus(scope.row, 2)">驳回</el-button>
             <el-button type="primary" size="small" @click="handleStatus(scope.row, 3)">打款</el-button>
           </template>
         </el-table-column>
       </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getReimbursementApprovals, updateReimbursementStatus } from '@/api/finance'
import { ElMessage } from 'element-plus'

const list = ref([])

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  try {
    const res: any = await getReimbursementApprovals()
    list.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const handleStatus = async (row: any, status: number) => {
    try {
        await updateReimbursementStatus(row.id, { 
            status: status,
            remark: '网页端审核'
        })
        ElMessage.success('状态已更新')
        fetchData()
    } catch(e) { console.error(e) }
}

const formatDate = (dateStr: string) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleDateString()
}
</script>

<style scoped>
.app-container { padding: 20px; }
</style>
