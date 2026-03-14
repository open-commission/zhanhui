<template>
  <div class="favorites">
    <h2>我的收藏</h2>
    <el-card>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="收藏的展商" name="exhibitor">
          <el-table :data="exhibitors" v-loading="loading">
            <el-table-column prop="companyName" label="公司名称" />
            <el-table-column prop="contactPerson" label="联系人" />
            <el-table-column prop="phone" label="联系电话" />
            <el-table-column label="操作" width="120">
              <template #default="{ row }">
                <el-button size="small" @click="viewDetail(row)">查看详情</el-button>
                <el-button size="small" type="danger" @click="removeFavorite(row.id)">取消收藏</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="收藏的展品" name="product">
          <el-table :data="products" v-loading="loading">
            <el-table-column prop="name" label="展品名称" />
            <el-table-column prop="category" label="分类" />
            <el-table-column prop="exhibitorName" label="参展商" />
            <el-table-column label="操作" width="120">
              <template #default="{ row }">
                <el-button size="small" @click="viewDetail(row)">查看详情</el-button>
                <el-button size="small" type="danger" @click="removeFavorite(row.id)">取消收藏</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const activeTab = ref('exhibitor')
const exhibitors = ref([])
const products = ref([])

const loadData = async () => {
  loading.value = true
  try {
    // TODO: 调用 API 加载收藏数据
    exhibitors.value = []
    products.value = []
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const viewDetail = (item) => {
  ElMessage.info('查看详情功能开发中')
}

const removeFavorite = async (id) => {
  try {
    // TODO: 调用 API 取消收藏
    ElMessage.success('取消收藏成功')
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
.favorites { padding: 20px; }
.favorites h2 { margin-bottom: 20px; color: #303133; }
</style>
