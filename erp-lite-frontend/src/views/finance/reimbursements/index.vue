<template>
  <div class="app-container">
    <div class="filter-container">
      <el-button type="primary" icon="Plus" @click="handleAdd" size="small">申请报销</el-button>
    </div>

    <el-table
      v-loading="loading"
      :data="list"
      stripe
      size="small"
      style="width: 100%; margin-top: 20px;"
    >
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="totalAmount" label="总金额">
        <template #default="scope">
          ¥{{ scope.row.totalAmount }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)" size="small">
             {{ getStatusText(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="申请时间" />
      <el-table-column label="操作" width="150" align="center">
        <template #default="scope">
          <el-button size="small" link type="primary" @click="handleDetail(scope.row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- Create Dialog -->
    <el-dialog v-model="dialogVisible" title="申请报销" width="500px">
      <el-form :model="form" label-width="100px" size="small">
        <el-form-item label="标题">
          <el-input v-model="form.title" placeholder="如：1月差旅费" />
        </el-form-item>
        <el-form-item label="总金额">
          <el-input-number v-model="form.totalAmount" :precision="2" :step="0.1" :min="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false" size="small">取消</el-button>
          <el-button type="primary" @click="handleSubmit" size="small">提交</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- Detail Dialog (Simplified) -->
    <el-dialog v-model="detailVisible" title="报销详情" width="600px">
        <el-descriptions :column="1" border size="small">
            <el-descriptions-item label="ID">{{ detailForm.id }}</el-descriptions-item>
            <el-descriptions-item label="标题">{{ detailForm.title }}</el-descriptions-item>
            <el-descriptions-item label="金额">¥{{ detailForm.totalAmount }}</el-descriptions-item>
            <el-descriptions-item label="状态">{{ getStatusText(detailForm.status) }}</el-descriptions-item>
            <el-descriptions-item label="申请时间">{{ detailForm.createTime }}</el-descriptions-item>
            <el-descriptions-item label="备注">{{ detailForm.remark }}</el-descriptions-item>
        </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getMyReimbursements, submitReimbursement } from '@/api/finance/reimbursement'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const list = ref([])
const dialogVisible = ref(false)
const detailVisible = ref(false)

const form = reactive({
  title: '',
  totalAmount: 0,
  remark: ''
})

const detailForm = ref<any>({})

onMounted(() => {
  fetchData()
})

const fetchData = async () => {
  loading.value = true
  try {
    const res: any = await getMyReimbursements()
    list.value = res.data
  } catch (e) {
    console.error(e)
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  form.title = ''
  form.totalAmount = 0
  form.remark = ''
  dialogVisible.value = true
}

const handleSubmit = async () => {
  try {
    await submitReimbursement(form)
    ElMessage.success('提交成功')
    dialogVisible.value = false
    fetchData()
  } catch (e) {
    console.error(e)
  }
}

const handleDetail = (row: any) => {
    detailForm.value = row
    detailVisible.value = true
}

const getStatusType = (status: number) => {
    const map: Record<number, string> = {
        0: 'warning',
        1: 'success',
        2: 'danger',
        3: 'info'
    }
    return map[status] || 'info'
}

const getStatusText = (status: number) => {
    const map: Record<number, string> = {
        0: '审核中',
        1: '已通过',
        2: '已驳回',
        3: '已打款'
    }
    return map[status] || '未知'
}
</script>

<style scoped>
.app-container {
  padding: 20px;
}
</style>
