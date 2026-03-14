<template>
  <div class="applications">
    <div class="page-header">
      <h2>入驻审批</h2>
    </div>
    
    <!-- 搜索栏 -->
    <el-card class="search-card">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="待审核" value="PENDING" />
            <el-option label="已通过" value="APPROVED" />
            <el-option label="已驳回" value="REJECTED" />
            <el-option label="已取消" value="CANCELLED" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    
    <!-- 表格 -->
    <el-card>
      <el-table :data="tableData" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="exhibitorId" label="参展商 ID" width="100" />
        <el-table-column prop="companyName" label="公司名称" min-width="150" />
        <el-table-column prop="boothId" label="展位 ID" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="appliedAt" label="申请时间" width="180" />
        <el-table-column prop="feedback" label="反馈" min-width="150" />
        <el-table-column label="操作" width="250" fixed="right">
          <template #default="{ row }">
            <el-button
              v-if="isAdmin && row.status === 'PENDING'"
              type="success"
              link
              @click="handleApprove(row)"
            >
              通过
            </el-button>
            <el-button
              v-if="isAdmin && row.status === 'PENDING'"
              type="danger"
              link
              @click="handleReject(row)"
            >
              驳回
            </el-button>
            <el-button type="primary" link @click="handleView(row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 审批对话框 -->
    <el-dialog v-model="approveDialogVisible" title="审批申请" width="500px">
      <el-form :model="approveForm" label-width="80px">
        <el-form-item label="展位">
          <el-select
            v-model="approveForm.boothId"
            placeholder="请选择展位"
            style="width: 100%"
          >
            <el-option
              v-for="item in availableBooths"
              :key="item.id"
              :label="item.boothNumber"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="反馈">
          <el-input v-model="approveForm.feedback" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="approveDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitApprove">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 驳回对话框 -->
    <el-dialog v-model="rejectDialogVisible" title="驳回申请" width="500px">
      <el-form :model="rejectForm" label-width="80px">
        <el-form-item label="反馈">
          <el-input v-model="rejectForm.feedback" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="rejectDialogVisible = false">取消</el-button>
        <el-button type="danger" @click="submitReject">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 详情对话框 -->
    <el-dialog v-model="viewDialogVisible" title="申请详情" width="600px">
      <el-descriptions :column="2" border v-if="currentRow">
        <el-descriptions-item label="申请人 ID">{{ currentRow.exhibitorId }}</el-descriptions-item>
        <el-descriptions-item label="公司名称">{{ currentRow.companyName }}</el-descriptions-item>
        <el-descriptions-item label="展位 ID">{{ currentRow.boothId }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="getStatusType(currentRow.status)">
            {{ getStatusText(currentRow.status) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="申请时间" :span="2">{{ currentRow.appliedAt }}</el-descriptions-item>
        <el-descriptions-item label="介绍" :span="2">{{ currentRow.introduction }}</el-descriptions-item>
        <el-descriptions-item label="反馈" :span="2">{{ currentRow.feedback || '-' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { getApplications, approveApplication, rejectApplication } from '@/api/application'
import { getBooths } from '@/api/booth'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const isAdmin = computed(() => userStore.userInfo?.role === 'ADMIN')

const loading = ref(false)
const approveDialogVisible = ref(false)
const rejectDialogVisible = ref(false)
const viewDialogVisible = ref(false)
const currentRow = ref(null)
const currentAppId = ref(null)

const searchForm = reactive({
  status: ''
})

const tableData = ref([])
const availableBooths = ref([])

const approveForm = reactive({
  boothId: null,
  feedback: ''
})

const rejectForm = reactive({
  feedback: ''
})

const getStatusType = (status) => {
  const map = { PENDING: 'warning', APPROVED: 'success', REJECTED: 'danger', CANCELLED: 'info' }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = { PENDING: '待审核', APPROVED: '已通过', REJECTED: '已驳回', CANCELLED: '已取消' }
  return map[status] || status
}

const loadData = async () => {
  loading.value = true
  try {
    const params = { ...searchForm }
    
    // 参展商只能看到自己的申请
    if (!isAdmin.value) {
      params.exhibitorId = userStore.userInfo.userId
    }
    
    const res = await getApplications(params)
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const loadAvailableBooths = async () => {
  try {
    const res = await getBooths({ status: 'AVAILABLE' })
    availableBooths.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleReset = () => {
  searchForm.status = ''
  loadData()
}

const handleApprove = (row) => {
  currentAppId.value = row.id
  approveForm.boothId = null
  approveForm.feedback = ''
  approveDialogVisible.value = true
}

const handleReject = (row) => {
  currentAppId.value = row.id
  rejectForm.feedback = ''
  rejectDialogVisible.value = true
}

const handleView = (row) => {
  currentRow.value = row
  viewDialogVisible.value = true
}

const submitApprove = async () => {
  try {
    await approveApplication(currentAppId.value, {
      reviewedBy: 1,
      boothId: approveForm.boothId,
      feedback: approveForm.feedback
    })
    ElMessage.success('审批通过')
    approveDialogVisible.value = false
    loadData()
  } catch (error) {
    console.error(error)
  }
}

const submitReject = async () => {
  try {
    await rejectApplication(currentAppId.value, {
      reviewedBy: 1,
      feedback: rejectForm.feedback
    })
    ElMessage.success('已驳回')
    rejectDialogVisible.value = false
    loadData()
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  loadData()
  loadAvailableBooths()
})
</script>

<style scoped>
.applications {
  padding: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  color: #303133;
}

.search-card {
  margin-bottom: 20px;
}
</style>
