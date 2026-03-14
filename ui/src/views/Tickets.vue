<template>
  <div class="tickets">
    <h2>票务管理</h2>
    <el-card>
      <el-table :data="tableData" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="ticketNumber" label="票号" width="200" />
        <el-table-column prop="customerId" label="客户 ID" width="100" />
        <el-table-column prop="exhibitionId" label="展会 ID" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="issuedAt" label="发放时间" width="180" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { getTickets } from '@/api/ticket'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const userInfo = computed(() => userStore.userInfo)
const userId = computed(() => userInfo.value?.userId)
const userRole = computed(() => userInfo.value?.role)

const loading = ref(false)
const tableData = ref([])

const getStatusType = (status) => {
  const map = { UNUSED: 'success', USED: 'info', EXPIRED: 'danger' }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = { UNUSED: '未使用', USED: '已使用', EXPIRED: '已过期' }
  return map[status] || status
}

const loadData = async () => {
  loading.value = true
  try {
    const params = {}
    // 客户只能看到自己的门票，管理员可以看到所有
    if (userRole.value === 'CUSTOMER') {
      params.customerId = userId.value
    }
    const res = await getTickets(params)
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.tickets { padding: 20px; }
.tickets h2 { margin-bottom: 20px; color: #303133; }
</style>
