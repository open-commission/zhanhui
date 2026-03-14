<template>
  <div class="dashboard">
    <h2>数据看板</h2>
    
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon user">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.userCount || 0 }}</div>
              <div class="stat-label">用户总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon exhibition">
              <el-icon><Calendar /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.exhibitionCount || 0 }}</div>
              <div class="stat-label">展会数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon booth">
              <el-icon><Grid /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.boothCount || 0 }}</div>
              <div class="stat-label">展位总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon application">
              <el-icon><Document /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.applicationCount || 0 }}</div>
              <div class="stat-label">申请数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <!-- 图表区域 -->
    <el-row :gutter="20" class="charts-row">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>展位状态分布</span>
          </template>
          <div ref="boothChartRef" class="chart"></div>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>申请状态分布</span>
          </template>
          <div ref="applicationChartRef" class="chart"></div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" class="charts-row">
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>展会排期</span>
          </template>
          <el-table :data="exhibitions" style="width: 100%">
            <el-table-column prop="name" label="展会名称" />
            <el-table-column prop="theme" label="主题" />
            <el-table-column prop="startDate" label="开始日期" />
            <el-table-column prop="endDate" label="结束日期" />
            <el-table-column prop="location" label="地点" />
            <el-table-column prop="status" label="状态">
              <template #default="{ row }">
                <el-tag :type="getStatusType(row.status)">
                  {{ getStatusText(row.status) }}
                </el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getDashboardStats } from '@/api/dashboard'
import { getExhibitions } from '@/api/exhibition'

const stats = reactive({
  userCount: 0,
  exhibitionCount: 0,
  boothCount: 0,
  applicationCount: 0,
  appointmentCount: 0,
  ticketCount: 0,
  boothStatus: { available: 0, locked: 0, rented: 0 },
  applicationStatus: { pending: 0, approved: 0, rejected: 0 }
})

const exhibitions = ref([])
const boothChartRef = ref(null)
const applicationChartRef = ref(null)

const getStatusType = (status) => {
  const map = {
    UPCOMING: 'primary',
    ONGOING: 'success',
    ENDED: 'info'
  }
  return map[status] || 'info'
}

const getStatusText = (status) => {
  const map = {
    UPCOMING: '即将开始',
    ONGOING: '进行中',
    ENDED: '已结束'
  }
  return map[status] || status
}

const loadStats = async () => {
  try {
    const res = await getDashboardStats()
    Object.assign(stats, res.data)
    nextTick(() => {
      initBoothChart()
      initApplicationChart()
    })
  } catch (error) {
    console.error(error)
  }
}

const loadExhibitions = async () => {
  try {
    const res = await getExhibitions()
    exhibitions.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const initBoothChart = () => {
  if (!boothChartRef.value) return
  
  const chart = echarts.init(boothChartRef.value)
  const option = {
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: '展位状态',
        type: 'pie',
        radius: '50%',
        data: [
          { value: stats.boothStatus?.available || 0, name: '可用' },
          { value: stats.boothStatus?.locked || 0, name: '锁定' },
          { value: stats.boothStatus?.rented || 0, name: '已租' }
        ],
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  }
  chart.setOption(option)
}

const initApplicationChart = () => {
  if (!applicationChartRef.value) return
  
  const chart = echarts.init(applicationChartRef.value)
  const option = {
    tooltip: {
      trigger: 'item'
    },
    legend: {
      orient: 'vertical',
      left: 'left'
    },
    series: [
      {
        name: '申请状态',
        type: 'pie',
        radius: '50%',
        data: [
          { value: stats.applicationStatus?.pending || 0, name: '待审核' },
          { value: stats.applicationStatus?.approved || 0, name: '已通过' },
          { value: stats.applicationStatus?.rejected || 0, name: '已驳回' }
        ],
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        }
      }
    ]
  }
  chart.setOption(option)
}

onMounted(() => {
  loadStats()
  loadExhibitions()
})
</script>

<style scoped>
.dashboard h2 {
  margin-bottom: 20px;
  color: #303133;
}

.stats-row {
  margin-bottom: 20px;
}

.stat-card {
  border-radius: 8px;
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 15px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  color: #fff;
}

.stat-icon.user {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stat-icon.exhibition {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stat-icon.booth {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-icon.application {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 5px;
}

.charts-row {
  margin-bottom: 20px;
}

.chart {
  height: 300px;
}
</style>
