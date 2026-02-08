<template>
  <div class="app-container">
    <el-card>
       <div style="margin-bottom: 20px;">
         <el-button type="primary" icon="Plus" @click="dialogVisible = true" size="small">
             申请请假
         </el-button>
       </div>
       
       <el-table :data="leaveList" stripe size="small">
         <el-table-column prop="type" label="请假类型">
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
         <el-table-column prop="status" label="状态">
           <template #default="scope">
             <el-tag :type="getStatusType(scope.row.status)" size="small">
                 {{ getStatusText(scope.row.status) }}
             </el-tag>
           </template>
         </el-table-column>
         <el-table-column prop="createTime" label="申请时间" width="180">
            <template #default="scope">{{ formatDate(scope.row.createTime) }}</template>
         </el-table-column>
       </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" title="申请请假" width="500px">
      <el-form :model="form" label-width="100px" size="small">
        <el-form-item label="类型">
          <el-select v-model="form.type" placeholder="请选择类型" style="width: 100%">
            <el-option :value="0" label="病假" />
            <el-option :value="1" label="事假" />
            <el-option :value="2" label="年假" />
          </el-select>
        </el-form-item>
        <el-form-item label="时间">
           <el-date-picker
            v-model="dateRange"
            type="datetimerange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="事由">
          <el-input v-model="form.reason" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false" size="small">取消</el-button>
          <el-button type="primary" @click="handleSubmit" size="small">提交</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getMyLeaves, applyLeave } from '@/api/hr'
import { ElMessage } from 'element-plus'

const leaveList = ref([])
const dialogVisible = ref(false)
const dateRange = ref([])
const form = reactive({
  type: 0,
  startTime: null,
  endTime: null,
  reason: ''
})

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  try {
    const res: any = await getMyLeaves()
    leaveList.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const handleSubmit = async () => {
  if (!dateRange.value || dateRange.value.length < 2) {
    ElMessage.error('请选择时间范围')
    return
  }
  
  const data = {
    ...form,
    startTime: dateRange.value[0],
    endTime: dateRange.value[1]
  }
  
  try {
    await applyLeave(data)
    ElMessage.success('申请已提交')
    dialogVisible.value = false
    fetchData()
  } catch (e) {
    console.error(e)
  }
}

const formatDate = (dateStr: string) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleString()
}

const getTypeText = (type: number) => {
  const map: any = { 0: '病假', 1: '事假', 2: '年假' }
  return map[type] || '其他'
}

const getStatusType = (status: number) => {
   // 0:Pending, 1:Approved, 2:Rejected
   const map: any = { 0: 'info', 1: 'success', 2: 'danger' }
   return map[status] 
}

const getStatusText = (status: number) => {
  const map: any = { 0: '待审批', 1: '已通过', 2: '已驳回' }
  return map[status] 
}
</script>

<style scoped>
.app-container {
  padding: 20px;
}
</style>
