<template>
  <div class="app-container">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>总用户数</span>
              <el-tag type="success">实时</el-tag>
            </div>
          </template>
          <div class="card-body">
            <h2>1,203</h2>
            <p style="color: green"><el-icon><Top /></el-icon> +5% 同比上周</p>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>今日考勤</span>
              <el-tag type="warning">异常: 2</el-tag>
            </div>
          </template>
           <div class="card-body">
            <h2>45 / 50</h2>
            <p>出勤率 90%</p>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>待审批事项</span>
              <el-tag type="danger">急</el-tag>
            </div>
          </template>
           <div class="card-body">
            <h2>3</h2>
            <p>请假: 1 | 报销: 2</p>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>本月销售额</span>
            </div>
          </template>
           <div class="card-body">
            <h2>¥ 124,500</h2>
            <p style="color: red"><el-icon><Bottom /></el-icon> -2% 同比上月</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-card style="margin-top: 20px;">
        <template #header>
            <div class="card-header">
                <span>系统公告</span>
            </div>
        </template>
        <div style="padding: 20px; text-align: center; color: #909399;">
            暂无公告
        </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { Top, Bottom } from '@element-plus/icons-vue'
</script>

<style scoped>
.app-container { padding: 20px; }
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.card-body h2 {
    margin: 10px 0;
    font-size: 24px;
    color: #303133;
}
.card-body p {
    font-size: 14px;
    color: #909399;
    display: flex;
    align-items: center;
    gap: 5px;
}
</style>
