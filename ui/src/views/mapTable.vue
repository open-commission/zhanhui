<template>
  <div class="map-table">
    <div class="page-header">
      <h2>地图表格</h2>
    </div>

    <!-- 表格 -->
    <el-card class="table-card">
      <el-table :data="tableData" style="width: 100%" height="400px" v-loading="loading" @row-click="handleRowClick">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="名称" min-width="150" />
        <el-table-column prop="location" label="地点" min-width="150" />
        <el-table-column prop="latitude" label="纬度" width="120" />
        <el-table-column prop="longitude" label="经度" width="120" />
        <el-table-column prop="address" label="地址" min-width="200" />
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleJump(row)">
              跳转地图
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 百度地图 -->
    <el-card class="map-card" style="margin-top: 20px;">
      <div id="baidu-map" ref="mapRef" style="width: 100%; height: 500px;"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, watch } from 'vue'

const loading = ref(false)
const mapRef = ref(null)
const map = ref(null)
const marker = ref(null)

// 模拟数据
const tableData = ref([
  {
    id: 1,
    name: '北京国际会议中心',
    location: '北京市朝阳区',
    latitude: 39.9925,
    longitude: 116.3972,
    address: '北京市朝阳区北辰东路 8 号'
  },
  {
    id: 2,
    name: '上海世博展览馆',
    location: '上海市浦东新区',
    latitude: 31.1689,
    longitude: 121.4972,
    address: '上海市浦东新区国展路 1099 号'
  },
  {
    id: 3,
    name: '广州琶洲会展中心',
    location: '广州市海珠区',
    latitude: 23.0969,
    longitude: 113.3569,
    address: '广州市海珠区阅江中路 380 号'
  }
])

// 初始化百度地图
const initMap = () => {
  if (typeof BMap === 'undefined') {
    console.error('百度地图API未加载')
    return
  }

  // 创建地图实例
  map.value = new BMap.Map(mapRef.value)

  // 设置地图中心点和缩放级别
  const point = new BMap.Point(116.404, 39.915)
  map.value.centerAndZoom(point, 11)

  // 添加控件
  map.value.addControl(new BMap.NavigationControl())
  map.value.addControl(new BMap.ScaleControl())
  map.value.addControl(new BMap.OverviewMapControl())

  // 自动适应窗口大小
  map.value.enableScrollWheelZoom(true)
}

// 处理表格行点击事件
const handleRowClick = (row) => {
  if (!map.value) return

  // 创建点坐标
  const point = new BMap.Point(row.longitude, row.latitude)

  // 移动地图到该点
  map.value.centerAndZoom(point, 15)

  // 清除之前的标记
  if (marker.value) {
    map.value.removeOverlay(marker.value)
  }

  // 添加新标记
  marker.value = new BMap.Marker(point)
  map.value.addOverlay(marker.value)

  // 添加信息窗口
  const infoWindow = new BMap.InfoWindow(
    `<div style="padding: 10px;">
      <h3>${row.name}</h3>
      <p>地点: ${row.location}</p>
      <p>地址: ${row.address}</p>
      <p>经纬度: ${row.latitude}, ${row.longitude}</p>
    </div>`,
    {
      width: 250,
      height: 120,
      title: row.name
    }
  )
  marker.value.addEventListener('click', () => {
    map.value.openInfoWindow(infoWindow, point)
  })

  // 自动打开信息窗口
  map.value.openInfoWindow(infoWindow, point)
}

// 处理跳转按钮点击事件
const handleJump = (row) => {
  if (!map.value) return

  // 调用行点击事件处理函数，实现地图跳转
  handleRowClick(row)
}

// 加载百度地图API
const loadBaiduMapAPI = () => {
  return new Promise((resolve, reject) => {
    if (typeof BMap !== 'undefined') {
      resolve()
      return
    }

    const script = document.createElement('script')
    script.type = 'text/javascript'
    script.src = 'https://api.map.baidu.com/api?v=3.0&ak=0HfbdHbCgq95PndJapgLQqmARxNeSLfA&callback=init'
    script.onerror = reject
    document.head.appendChild(script)

    // 全局回调函数
    window.initMap = resolve
  })
}

onMounted(async () => {
  try {
    await loadBaiduMapAPI()
    initMap()
  } catch (error) {
    console.error('加载百度地图API失败:', error)
  }
})
</script>

<style scoped>
.map-table {
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h2 {
  color: #303133;
}

.table-card {
  margin-bottom: 20px;
}

/* 固定表格高度 */
.el-table {
  height: 400px !important;
}

/* 地图容器 */
#baidu-map {
  border: 1px solid #ebeef5;
  border-radius: 4px;
}
</style>