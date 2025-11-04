<!-- src/views/statistics/Statistics.vue -->
<template>
  <div class="statistics">
    <h1 class="text-2xl font-bold mb-4">数据统计</h1>
    
    <!-- 统计概览 -->
    <el-row :gutter="20" class="mb-6">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon bg-blue-100 text-blue-500">
              <el-icon><ShoppingCart /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">¥{{ salesData.totalSales }}</div>
              <div class="stat-label">总销售额</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon bg-green-100 text-green-500">
              <el-icon><Document /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ salesData.orderCount }}</div>
              <div class="stat-label">订单总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon bg-purple-100 text-purple-500">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ memberData.totalMembers }}</div>
              <div class="stat-label">会员总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon bg-yellow-100 text-yellow-500">
              <el-icon><Goods /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ productData.totalProducts }}</div>
              <div class="stat-label">商品总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <!-- 图表区域 -->
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>销售趋势</span>
            </div>
          </template>
          <div ref="salesChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>会员增长</span>
            </div>
          </template>
          <div ref="memberChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" class="mt-6">
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>商品销售排行</span>
            </div>
          </template>
          <el-table :data="productRanking" stripe style="width: 100%">
            <el-table-column type="index" label="#" width="50" />
            <el-table-column prop="name" label="商品名称" />
            <el-table-column prop="sales" label="销量" width="100" />
            <el-table-column prop="revenue" label="销售额" width="120">
              <template #default="scope">
                ¥{{ scope.row.revenue }}
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>会员等级分布</span>
            </div>
          </template>
          <div ref="memberLevelChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'
import * as echarts from 'echarts'
// import api from '@/services/api' // 未使用，已注释

// 响应式数据
const salesData = ref({
  totalSales: 0,
  orderCount: 0,
  memberCount: 0
})

const memberData = ref({
  totalMembers: 0,
  newMembersToday: 0,
  activeMembers: 0
})

const productData = ref({
  totalProducts: 0,
  onSaleProducts: 0,
  outOfStockProducts: 0
})

const productRanking = ref([
  { name: '商品A', sales: 1200, revenue: 24000 },
  { name: '商品B', sales: 980, revenue: 19600 },
  { name: '商品C', sales: 750, revenue: 15000 },
  { name: '商品D', sales: 620, revenue: 12400 },
  { name: '商品E', sales: 540, revenue: 10800 }
])

// 图表引用
const salesChartRef = ref<HTMLElement | null>(null)
const memberChartRef = ref<HTMLElement | null>(null)
const memberLevelChartRef = ref<HTMLElement | null>(null)

let salesChart: echarts.ECharts | null = null
let memberChart: echarts.ECharts | null = null
let memberLevelChart: echarts.ECharts | null = null

// 获取销售统计数据
const fetchSalesData = async () => {
  try {
    // 这里应该调用实际的API
    // const response = await api.get('/statistics/sales')
    // salesData.value = response.data
    
    // 模拟数据
    salesData.value = {
      totalSales: 128560.50,
      orderCount: 1236,
      memberCount: 8560
    }
  } catch (error) {
    console.error('获取销售统计数据失败', error)
  }
}

// 获取会员统计数据
const fetchMemberData = async () => {
  try {
    // 这里应该调用实际的API
    // const response = await api.get('/statistics/members')
    // memberData.value = response.data
    
    // 模拟数据
    memberData.value = {
      totalMembers: 8560,
      newMembersToday: 25,
      activeMembers: 3420
    }
  } catch (error) {
    console.error('获取会员统计数据失败', error)
  }
}

// 获取商品统计数据
const fetchProductData = async () => {
  try {
    // 这里应该调用实际的API
    // const response = await api.get('/statistics/products')
    // productData.value = response.data
    
    // 模拟数据
    productData.value = {
      totalProducts: 128,
      onSaleProducts: 112,
      outOfStockProducts: 5
    }
  } catch (error) {
    console.error('获取商品统计数据失败', error)
  }
}

// 初始化销售趋势图表
const initSalesChart = () => {
  if (salesChartRef.value) {
    salesChart = echarts.init(salesChartRef.value)
    
    const option = {
      tooltip: {
        trigger: 'axis' as const
      },
      xAxis: {
        type: 'category' as const,
        data: ['10-20', '10-21', '10-22', '10-23', '10-24', '10-25', '10-26']
      },
      yAxis: {
        type: 'value' as const
      },
      series: [
        {
          data: [12000, 15000, 18000, 22000, 25000, 28000, 30000],
          type: 'line',
          smooth: true,
          itemStyle: { color: '#409EFF' }
        }
      ]
    }
    
    salesChart.setOption(option)
  }
}

// 初始化会员增长图表
const initMemberChart = () => {
  if (memberChartRef.value) {
    memberChart = echarts.init(memberChartRef.value)
    
    const option = {
      tooltip: {
        trigger: 'axis' as const
      },
      xAxis: {
        type: 'category' as const,
        data: ['10-20', '10-21', '10-22', '10-23', '10-24', '10-25', '10-26']
      },
      yAxis: {
        type: 'value' as const
      },
      series: [
        {
          data: [120, 150, 180, 220, 250, 280, 300],
          type: 'line',
          smooth: true,
          itemStyle: { color: '#67C23A' }
        }
      ]
    }
    
    memberChart.setOption(option)
  }
}

// 初始化会员等级分布图表
const initMemberLevelChart = () => {
  if (memberLevelChartRef.value) {
    memberLevelChart = echarts.init(memberLevelChartRef.value)
    
    const option = {
      tooltip: {
        trigger: 'item' as const
      },
      legend: {
        top: 'bottom' as const
      },
      series: [
        {
          name: '会员等级',
          type: 'pie',
          radius: ['40%', '70%'],
          avoidLabelOverlap: false,
          itemStyle: {
            borderRadius: 10,
            borderColor: '#fff',
            borderWidth: 2
          },
          label: {
            show: false,
            position: 'center' as const
          },
          emphasis: {
            label: {
              show: true,
              fontSize: 18,
              fontWeight: 'bold' as const
            }
          },
          labelLine: {
            show: false
          },
          data: [
            { value: 1048, name: '普通会员' },
            { value: 735, name: '银卡会员' },
            { value: 580, name: '金卡会员' },
            { value: 484, name: '钻石会员' }
          ]
        }
      ]
    }
    
    memberLevelChart.setOption(option)
  }
}

// 窗口大小改变时重置图表
const handleResize = () => {
  if (salesChart) salesChart.resize()
  if (memberChart) memberChart.resize()
  if (memberLevelChart) memberLevelChart.resize()
}

// 组件挂载时初始化
onMounted(() => {
  fetchSalesData()
  fetchMemberData()
  fetchProductData()
  
  // 使用 setTimeout 确保 DOM 已渲染
  setTimeout(() => {
    initSalesChart()
    initMemberChart()
    initMemberLevelChart()
  }, 100)
  
  window.addEventListener('resize', handleResize)
})

// 组件卸载前清理
onBeforeUnmount(() => {
  if (salesChart) salesChart.dispose()
  if (memberChart) memberChart.dispose()
  if (memberLevelChart) memberLevelChart.dispose()
  
  window.removeEventListener('resize', handleResize)
})
</script>

<style scoped>
.statistics {
  padding: 20px;
}

.stat-card {
  height: 120px;
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  margin-right: 20px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 5px;
}

.stat-label {
  color: #999;
  font-size: 14px;
}

.chart-container {
  width: 100%;
  height: 300px;
}

.card-header {
  font-weight: bold;
}
</style>