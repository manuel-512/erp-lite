<template>
  <div class="app-container">
    <div class="filter-container">
      <el-radio-group v-model="viewMode" @change="handleQuery" size="small">
        <el-radio-button :value="false">我的客户</el-radio-button>
        <el-radio-button :value="true">公海池</el-radio-button>
      </el-radio-group>
      <el-button type="primary" icon="Plus" style="margin-left: 20px;" @click="handleAdd" size="small">
          新增客户
      </el-button>
    </div>

    <el-table :data="list" stripe size="small" style="margin-top: 20px;">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="客户名称" />
      <el-table-column prop="level" label="等级">
        <template #default="scope">
          <el-tag size="small">
              {{ getLevelText(scope.row.level) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="contactPerson" label="联系人" />
      <el-table-column prop="phone" label="电话" />
      <el-table-column label="操作" width="250">
        <template #default="scope">
           <el-button v-if="viewMode" size="small" type="success" @click="handlePick(scope.row)">
               捞取
           </el-button>
           <el-button v-else size="small" type="primary" @click="handleFollowUp(scope.row)">
               跟进
           </el-button>
           
           <el-button size="small" v-if="!viewMode" type="warning" @click="handleRelease(scope.row)">
               退回公海
           </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- Add Dialog -->
    <el-dialog v-model="dialogVisible" title="新增客户" width="500px">
      <el-form :model="form" label-width="100px" size="small">
        <el-form-item label="客户名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="等级">
          <el-select v-model="form.level" style="width: 100%">
            <el-option :value="0" label="潜在" />
            <el-option :value="1" label="普通" />
            <el-option :value="2" label="VIP" />
          </el-select>
        </el-form-item>
        <el-form-item label="联系人">
          <el-input v-model="form.contactPerson" />
        </el-form-item>
        <el-form-item label="电话">
          <el-input v-model="form.phone" />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
           <el-button @click="dialogVisible = false" size="small">取消</el-button>
           <el-button type="primary" @click="handleSubmit" size="small">提交</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- Follow Up Dialog -->
    <el-dialog v-model="followUpVisible" title="新增跟进" width="500px">
      <el-form :model="followUpForm" label-width="100px" size="small">
        <el-form-item label="方式">
          <el-select v-model="followUpForm.method" style="width: 100%">
            <el-option :value="0" label="电话" />
            <el-option :value="1" label="拜访" />
            <el-option :value="2" label="邮件" />
          </el-select>
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="followUpForm.content" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="下次联系">
          <el-date-picker v-model="followUpForm.nextContactTime" type="datetime" style="width: 100%" />
        </el-form-item>
      </el-form>
      <template #footer>
         <span class="dialog-footer">
           <el-button @click="followUpVisible = false" size="small">取消</el-button>
           <el-button type="primary" @click="submitFollowUp" size="small">提交</el-button>
         </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getCustomers, createCustomer, assignCustomer, addFollowUp } from '@/api/crm'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const viewMode = ref(false) // false: My, true: Public
const list = ref([])
const dialogVisible = ref(false)
const followUpVisible = ref(false)

const form = reactive({
  name: '',
  level: 0,
  contactPerson: '',
  phone: ''
})

const followUpForm = reactive({
  customerId: undefined,
  method: 0,
  content: '',
  nextContactTime: null
})

onMounted(() => {
  handleQuery()
})

const handleQuery = async () => {
  try {
    const res: any = await getCustomers({ publicSea: viewMode.value })
    list.value = res.data
  } catch (e) {
    console.error(e)
  }
}

const handleAdd = () => {
  form.name = ''
  form.contactPerson = ''
  form.phone = ''
  dialogVisible.value = true
}

const handleSubmit = async () => {
  try {
    await createCustomer(form)
    ElMessage.success('创建成功')
    dialogVisible.value = false
    handleQuery()
  } catch(e) { console.error(e) }
}

const handlePick = async (row: any) => {
  try {
    const userId = userStore.userId
    if (!userId) {
        ElMessage.error('获取用户ID失败，请重新登录')
        return
    }

    await assignCustomer(row.id, { ownerId: Number(userId) }) 
    ElMessage.success('捞取成功')
    handleQuery()
  } catch(e) { console.error(e) }
}

const handleRelease = async (row: any) => {
  try {
    await assignCustomer(row.id, { ownerId: null })
    ElMessage.success('已退回公海')
    handleQuery()
  } catch(e) { console.error(e) }
}

const handleFollowUp = (row: any) => {
  followUpForm.customerId = row.id
  followUpForm.content = ''
  followUpVisible.value = true
}

const submitFollowUp = async () => {
  try {
    await addFollowUp(followUpForm)
    ElMessage.success('跟进记录添加成功')
    followUpVisible.value = false
  } catch(e) { console.error(e) }
}

const getLevelText = (level: number) => {
  const map: any = { 0: '潜在', 1: '普通', 2: 'VIP' }
  return map[level]
}
</script>

<style scoped>
.app-container { padding: 20px; }
.filter-container { margin-bottom: 20px; }
</style>
