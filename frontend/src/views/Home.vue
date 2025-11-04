<template>
  <div class="home">
    <el-row :gutter="20" class="mb-6">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon bg-blue-100 text-blue-500">
              <el-icon><ShoppingCart /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">¥{{ overviewData.todaySales }}</div>
              <div class="stat-label">今日销售额</div>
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
              <div class="stat-value">{{ overviewData.todayOrders }}</div>
              <div class="stat-label">今日订单数</div>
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
              <div class="stat-value">{{ overviewData.todayMembers }}</div>
              <div class="stat-label">今日新增会员</div>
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
              <div class="stat-value">{{ overviewData.productsOnSale }}</div>
              <div class="stat-label">上架商品数</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20">
      <el-col :span="16">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>最近7天销售趋势</span>
            </div>
          </template>
          <div ref="salesChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>快捷操作</span>
            </div>
          </template>
          <div class="quick-actions">
            <el-button 
              v-for="action in quickActions" 
              :key="action.path"
              type="primary" 
              plain
              @click="goTo(action.path)"
              class="action-btn"
            >
              {{ action.title }}
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" class="mt-6">
      <el-col :span="16">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>最新订单</span>
            </div>
          </template>
          <el-table :data="latestOrders" stripe style="width: 100%">
            <el-table-column prop="orderSn" label="订单编号" width="180" />
            <el-table-column prop="memberName" label="会员名称" />
            <el-table-column prop="totalAmount" label="订单金额" width="120">
              <template #default="scope">
                ¥{{ scope.row.totalAmount }}
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="100">
              <template #default="scope">
                <el-tag :type="getStatusType(scope.row.status)">
                  {{ getStatusName(scope.row.status) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="createTime" label="下单时间" width="180" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>系统信息</span>
            </div>
          </template>
          <div class="system-info">
            <p><span class="info-label">系统版本：</span>{{ systemInfo.version }}</p>
            <p><span class="info-label">Vue版本：</span>{{ systemInfo.vueVersion }}</p>
            <p><span class="info-label">Element Plus版本：</span>{{ systemInfo.elementPlusVersion }}</p>
            <p><span class="info-label">服务器时间：</span>{{ systemInfo.serverTime }}</p>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'
import { useRouter } from 'vue-router'
import * as echarts from 'echarts'

// 路由实例
const router = useRouter()

// 响应式数据
const overviewData = ref({
  todaySales: 12856.50,
  todayOrders: 86,
  todayMembers: 25,
  productsOnSale: 112
})

const latestOrders = ref([
  {
    orderSn: '202310260001',
    memberName: '张三',
    totalAmount: 299.99,
    status: 1,
    createTime: '2023-10-26 14:30:25'
  },
  {
    orderSn: '202310260002',
    memberName: '李四',
    totalAmount: 199.99,
    status: 0,
    createTime: '2023-10-26 13:45:12'
  },
  {
    orderSn: '202310260003',
    memberName: '王五',
    totalAmount: 399.99,
    status: 2,
    createTime: '2023-10-26 12:20:45'
  },
  {
    orderSn: '202310260004',
    memberName: '赵六',
    totalAmount: 89.99,
    status: 3,
    createTime: '2023-10-26 11:15:33'
  },
  {
    orderSn: '202310260005',
    memberName: '孙七',
    totalAmount: 599.99,
    status: 1,
    createTime: '2023-10-26 10:05:18'
  }
])

const systemInfo = ref({
  version: '1.0.0',
  vueVersion: '3.3.4',
  elementPlusVersion: '2.3.8',
  serverTime: new Date().toLocaleString()
})

const quickActions = ref([
  { title: '新增商品', path: '/products' },
  { title: '处理订单', path: '/orders' },
  { title: '会员管理', path: '/members' },
  { title: '营销活动', path: '/promotions' },
  { title: '数据统计', path: '/statistics' }
])

// 图表引用
const salesChartRef = ref<HTMLElement | null>(null)
let salesChart: echarts.ECharts | null = null

// 订单状态映射
const statusMap: Record<number, string> = {
  0: '待支付',
  1: '待发货',
  2: '已发货',
  3: '已完成',
  4: '已关闭',
  5: '无效订单'
}

// 订单状态标签类型映射
const statusTypeMap: Record<number, string> = {
  0: 'info',
  1: 'warning',
  2: 'primary',
  3: 'success',
  4: 'danger',
  5: 'danger'
}

// 获取订单状态名称
const getStatusName = (status: number): string => {
  return statusMap[status] || '未知状态'
}

// 获取订单状态标签类型
const getStatusType = (status: number): string => {
  return statusTypeMap[status] || 'info'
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

// 窗口大小改变时重置图表
const handleResize = () => {
  if (salesChart) salesChart.resize()
}

// 跳转到指定页面
const goTo = (path: string) => {
  router.push(path)
}

// 组件挂载时初始化
onMounted(() => {
  // 使用 setTimeout 确保 DOM 已渲染
  setTimeout(() => {
    initSalesChart()
  }, 100)
  
  window.addEventListener('resize', handleResize)
})

// 组件卸载前清理
onBeforeUnmount(() => {
  if (salesChart) salesChart.dispose()
  window.removeEventListener('resize', handleResize)
})

// 初始化会员等级分布图表 (未使用，已注释)
// const initMemberLevelChart = () => {
//   const memberLevelChart = echarts.init(memberLevelChartRef.value)
//
//   const option = {
//     tooltip: {
//       trigger: 'item' as const
//     },
//     legend: {
//       top: 'bottom'
//     },
//     series: [
//       {
//         name: '会员等级',
//         type: 'pie',
//         radius: ['40%', '70%'],
//         avoidLabelOverlap: false,
//         itemStyle: {
//           borderRadius: 10,
//           borderColor: '#fff',
//           borderWidth: 2
//         },
//         label: {
//           show: false,
//           position: 'center'
//         },
//         emphasis: {
//           label: {
//             show: true,
//             fontSize: 18,
//             fontWeight: 'bold'
//           }
//         },
//         labelLine: {
//           show: false
//         },
//         data: [
//           { value: 1048, name: '普通会员' },
//           { value: 735, name: '银卡会员' },
//           { value: 580, name: '金卡会员' },
//           { value: 484, name: '钻石会员' }
//         ]
//       }
//     ]
//   }
//
//   memberLevelChart.setOption(option)
// }
</script>

<style scoped>
.home {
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

.quick-actions {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.action-btn {
  width: 100%;
}

.system-info {
  line-height: 1.8;
}

.info-label {
  font-weight: bold;
  color: #333;
}
</style>