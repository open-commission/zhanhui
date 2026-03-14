<template>
  <div class="appointments">
    <h2>预约管理</h2>
    <el-card>
      <el-table :data="tableData" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="customerId" label="客户 ID" width="100" />
        <el-table-column prop="exhibitorId" label="参展商 ID" width="100" />
        <el-table-column prop="appointmentTime" label="预约时间" width="180" />
        <el-table-column prop="purpose" label="目的" min-width="150" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button v-if="row.status === 'PENDING'" type="success" link @click="handleConfirm(row)">确认</el-button>
            <el-button v-if="row.status === 'PENDING'" type="danger" link @click="handleReject(row)">拒绝</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { getAppointments, confirmAppointment, rejectAppointment } from '@/api/appointment'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const userInfo = computed(() => userStore.userInfo)
const userId = computed(() => userInfo.value?.userId)
const userRole = computed(() => userInfo.value?.role)

const loading = ref(false)
const tableData = ref([])

const getStatusType = (status) => {
  const map = { PENDING: 'warning', CONFIRMED: 'success', REJECTED: 'danger', COMPLETED: 'info' }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = { PENDING: '待确认', CONFIRMED: '已确认', REJECTED: '已拒绝', COMPLETED: '已完成' }
  return map[status] || status
}

const loadData = async () => {
  loading.value = true
  try {
    const params = {}
    // 参展商只能看到作为参展商的预约，客户只能看到自己的预约
    if (userRole.value === 'EXHIBITOR') {
      params.exhibitorId = userId.value
    } else if (userRole.value === 'CUSTOMER') {
      params.customerId = userId.value
    }
    const res = await getAppointments(params)
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleConfirm = async (row) => {
  try {
    await confirmAppointment(row.id, { feedback: '' })
    ElMessage.success('已确认')
    loadData()
  } catch (error) {
    console.error(error)
  }
}

const handleReject = async (row) => {
  try {
    await rejectAppointment(row.id, { feedback: '抱歉，无法接受预约' })
    ElMessage.success('已拒绝')
    loadData()
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.appointments { padding: 20px; }
.appointments h2 { margin-bottom: 20px; color: #303133; }
</style>
