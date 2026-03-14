<template>
  <div class="booths">
    <div class="page-header">
      <h2>展位资源</h2>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增展位
      </el-button>
    </div>
    
    <!-- 搜索栏 -->
    <el-card class="search-card">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="展会">
          <el-select
            v-model="searchForm.exhibitionId"
            placeholder="请选择展会"
            clearable
            style="width: 200px"
          >
            <el-option
              v-for="item in exhibitions"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="可用" value="AVAILABLE" />
            <el-option label="锁定" value="LOCKED" />
            <el-option label="已租" value="RENTED" />
          </el-select>
        </el-form-item>
        <el-form-item label="区域">
          <el-input v-model="searchForm.region" placeholder="请输入区域" clearable />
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
        <el-table-column prop="boothNumber" label="展位号" width="100" />
        <el-table-column prop="area" label="面积 (㎡)" width="100" />
        <el-table-column prop="region" label="区域" width="100" />
        <el-table-column prop="price" label="价格 (元)" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑展位' : '新增展位'"
      width="500px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="80px"
      >
        <el-form-item label="展会" prop="exhibitionId">
          <el-select
            v-model="form.exhibitionId"
            placeholder="请选择展会"
            style="width: 100%"
          >
            <el-option
              v-for="item in exhibitions"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="展位号" prop="boothNumber">
          <el-input v-model="form.boothNumber" placeholder="请输入展位号" />
        </el-form-item>
        <el-form-item label="面积" prop="area">
          <el-input-number v-model="form.area" :min="0" :precision="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="区域" prop="region">
          <el-input v-model="form.region" placeholder="请输入区域" />
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number v-model="form.price" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态" style="width: 100%">
            <el-option label="可用" value="AVAILABLE" />
            <el-option label="锁定" value="LOCKED" />
            <el-option label="已租" value="RENTED" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitLoading">
          确定
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBooths, createBooth, updateBooth, deleteBooth } from '@/api/booth'
import { getExhibitions } from '@/api/exhibition'

const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref()

const exhibitions = ref([])
const searchForm = reactive({
  exhibitionId: null,
  status: '',
  region: ''
})

const tableData = ref([])

const form = reactive({
  id: null,
  exhibitionId: null,
  boothNumber: '',
  area: 0,
  region: '',
  price: 0,
  status: 'AVAILABLE'
})

const rules = reactive({
  exhibitionId: [{ required: true, message: '请选择展会', trigger: 'change' }],
  boothNumber: [{ required: true, message: '请输入展位号', trigger: 'blur' }],
  area: [{ required: true, message: '请输入面积', trigger: 'blur' }]
})

const getStatusType = (status) => {
  const map = { AVAILABLE: 'success', LOCKED: 'warning', RENTED: 'danger' }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = { AVAILABLE: '可用', LOCKED: '锁定', RENTED: '已租' }
  return map[status] || status
}

const loadExhibitions = async () => {
  try {
    const res = await getExhibitions()
    exhibitions.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await getBooths(searchForm)
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleReset = () => {
  searchForm.exhibitionId = null
  searchForm.status = ''
  searchForm.region = ''
  loadData()
}

const handleAdd = () => {
  isEdit.value = false
  Object.assign(form, {
    id: null,
    exhibitionId: null,
    boothNumber: '',
    area: 0,
    region: '',
    price: 0,
    status: 'AVAILABLE'
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该展位吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await deleteBooth(row.id)
      ElMessage.success('删除成功')
      loadData()
    } catch (error) {
      console.error(error)
    }
  })
}

const handleSubmit = async () => {
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (isEdit.value) {
          await updateBooth(form.id, form)
          ElMessage.success('更新成功')
        } else {
          await createBooth(form)
          ElMessage.success('创建成功')
        }
        dialogVisible.value = false
        loadData()
      } catch (error) {
        console.error(error)
      } finally {
        submitLoading.value = false
      }
    }
  })
}

onMounted(() => {
  loadExhibitions()
  loadData()
})
</script>

<style scoped>
.booths {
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
