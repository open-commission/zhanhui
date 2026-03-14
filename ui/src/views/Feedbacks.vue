<template>
  <div class="feedbacks">
    <h2>留言反馈</h2>
    <el-card>
      <el-table :data="tableData" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="userId" label="用户 ID" width="100" />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">
            <el-tag :type="getTypeType(row.type)">
              {{ getTypeText(row.type) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="content" label="内容" min-width="200" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button v-if="isAdmin" type="primary" link @click="handleReply(row)">回复</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog v-model="replyDialogVisible" title="回复反馈" width="500px">
      <el-input v-model="replyContent" type="textarea" :rows="4" placeholder="请输入回复内容" />
      <template #footer>
        <el-button @click="replyDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitReply">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { getFeedbacks, replyFeedback } from '@/api/feedback'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const userInfo = computed(() => userStore.userInfo)
const userId = computed(() => userInfo.value?.userId)
const userRole = computed(() => userInfo.value?.role)
const isAdmin = computed(() => userRole.value === 'ADMIN')

const loading = ref(false)
const replyDialogVisible = ref(false)
const replyContent = ref('')
const currentId = ref(null)
const tableData = ref([])

const getTypeType = (type) => {
  const map = { SUGGESTION: 'primary', COMPLAINT: 'danger', PRAISE: 'success' }
  return map[type] || 'info'
}

const getTypeText = (type) => {
  const map = { SUGGESTION: '建议', COMPLAINT: '投诉', PRAISE: '表扬' }
  return map[type] || type
}

const getStatusType = (status) => {
  const map = { PENDING: 'warning', PROCESSED: 'success', REPLIED: 'info' }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = { PENDING: '待处理', PROCESSED: '已处理', REPLIED: '已回复' }
  return map[status] || status
}

const loadData = async () => {
  loading.value = true
  try {
    const params = {}
    // 客户只能看到自己的反馈，管理员可以看到所有
    if (userRole.value === 'CUSTOMER') {
      params.userId = userId.value
    }
    const res = await getFeedbacks(params)
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleReply = (row) => {
  currentId.value = row.id
  replyContent.value = ''
  replyDialogVisible.value = true
}

const submitReply = async () => {
  try {
    await replyFeedback(currentId.value, { reply: replyContent.value })
    ElMessage.success('回复成功')
    replyDialogVisible.value = false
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
.feedbacks { padding: 20px; }
.feedbacks h2 { margin-bottom: 20px; color: #303133; }
</style>
