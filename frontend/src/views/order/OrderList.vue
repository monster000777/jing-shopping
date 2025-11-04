<!-- src/views/order/OrderList.vue -->
<template>
  <div class="order-list">
    <h1 class="text-2xl font-bold mb-4">订单管理</h1>
    
    <!-- 搜索和筛选栏 -->
    <div class="flex justify-between items-center mb-4">
      <div class="flex space-x-2">
        <el-input 
          v-model="searchQuery" 
          placeholder="搜索订单编号" 
          clearable
          class="w-64"
        />
        <el-select v-model="statusFilter" placeholder="订单状态" clearable class="w-32">
          <el-option label="全部" value="" />
          <el-option label="待支付" value="0" />
          <el-option label="待发货" value="1" />
          <el-option label="已发货" value="2" />
          <el-option label="已完成" value="3" />
          <el-option label="已关闭" value="4" />
        </el-select>
        <el-button type="primary" @click="searchOrders">搜索</el-button>
      </div>
    </div>
    
    <!-- 订单表格 -->
    <el-table 
      :data="orders" 
      stripe 
      style="width: 100%"
      v-loading="loading"
    >
      <el-table-column prop="id" label="订单ID" width="80" />
      <el-table-column prop="orderSn" label="订单编号" width="180" />
      <el-table-column prop="memberName" label="会员名称" />
      <el-table-column prop="totalAmount" label="订单总额" width="120">
        <template #default="scope">
          ¥{{ scope.row.totalAmount }}
        </template>
      </el-table-column>
      <el-table-column prop="payAmount" label="实付金额" width="120">
        <template #default="scope">
          ¥{{ scope.row.payAmount }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="订单状态" width="100">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">
            {{ getStatusName(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="下单时间" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button size="small" @click="viewDetails(scope.row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <!-- 分页 -->
    <div class="mt-4 flex justify-end">
      <el-pagination
        v-model:current-page="currentPage"
        :page-size="pageSize"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="handlePageChange"
      />
    </div>
    
    <!-- 订单详情对话框 -->
    <el-dialog 
      title="订单详情" 
      v-model="showDetailDialog"
      width="800px"
    >
      <div v-if="selectedOrder" class="order-details">
        <el-descriptions title="订单信息" :column="2" border>
          <el-descriptions-item label="订单编号">{{ selectedOrder.orderSn }}</el-descriptions-item>
          <el-descriptions-item label="订单状态">
            <el-tag :type="getStatusType(selectedOrder.status)">
              {{ getStatusName(selectedOrder.status) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="订单总额">¥{{ selectedOrder.totalAmount }}</el-descriptions-item>
          <el-descriptions-item label="实付金额">¥{{ selectedOrder.payAmount }}</el-descriptions-item>
          <el-descriptions-item label="运费">¥{{ selectedOrder.freightAmount }}</el-descriptions-item>
          <el-descriptions-item label="优惠券抵扣">¥{{ selectedOrder.couponAmount }}</el-descriptions-item>
          <el-descriptions-item label="下单时间">{{ formatDate(selectedOrder.createTime) }}</el-descriptions-item>
          <el-descriptions-item label="更新时间">{{ formatDate(selectedOrder.updateTime) }}</el-descriptions-item>
        </el-descriptions>
        
        <el-descriptions title="收货信息" :column="1" border class="mt-4">
          <el-descriptions-item label="收货人">{{ selectedOrder.receiverName }}</el-descriptions-item>
          <el-descriptions-item label="联系电话">{{ selectedOrder.receiverPhone }}</el-descriptions-item>
          <el-descriptions-item label="收货地址">{{ selectedOrder.receiverAddress }}</el-descriptions-item>
        </el-descriptions>
        
        <!-- 订单商品列表 -->
        <el-table :data="orderItems" class="mt-4" border>
          <el-table-column prop="productName" label="商品名称" />
          <el-table-column prop="price" label="单价" width="120">
            <template #default="scope">
              ¥{{ scope.row.price }}
            </template>
          </el-table-column>
          <el-table-column prop="quantity" label="数量" width="80" />
          <el-table-column prop="subtotal" label="小计" width="120">
            <template #default="scope">
              ¥{{ scope.row.subtotal }}
            </template>
          </el-table-column>
        </el-table>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="showDetailDialog = false">关闭</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
// import api from '@/services/api'  // 暂时注释未使用的导入

interface Order {
  id: number
  memberId: number
  memberName: string
  orderSn: string
  totalAmount: number
  payAmount: number
  freightAmount: number
  couponAmount: number
  status: number
  receiverName: string
  receiverPhone: string
  receiverAddress: string
  createTime: string
  updateTime: string
}

interface OrderItem {
  id: number
  orderId: number
  productName: string
  price: number
  quantity: number
  subtotal: number
}

// 响应式数据
const orders = ref<Order[]>([])
const loading = ref(false)
const searchQuery = ref('')
const statusFilter = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const showDetailDialog = ref(false)
const selectedOrder = ref<Order | null>(null)
const orderItems = ref<OrderItem[]>([])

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

// 格式化日期
const formatDate = (dateString: string): string => {
  const date = new Date(dateString)
  return date.toLocaleDateString() + ' ' + date.toLocaleTimeString()
}

// 获取订单列表
const fetchOrders = async () => {
  loading.value = true
  try {
    // 这里应该调用实际的API
    // const response = await api.get('/orders', {
    //   params: {
    //     page: currentPage.value,
    //     size: pageSize.value,
    //     orderSn: searchQuery.value,
    //     status: statusFilter.value
    //   }
    // })
    // orders.value = response.data
    // total.value = response.total
    
    // 模拟数据
    orders.value = [
      {
        id: 1,
        memberId: 1,
        memberName: '张三',
        orderSn: 'ORD202310250001',
        totalAmount: 299.99,
        payAmount: 299.99,
        freightAmount: 0,
        couponAmount: 0,
        status: 3,
        receiverName: '张三',
        receiverPhone: '13800138000',
        receiverAddress: '北京市朝阳区某某街道123号',
        createTime: '2023-10-25T10:30:00',
        updateTime: '2023-10-26T14:20:00'
      },
      {
        id: 2,
        memberId: 2,
        memberName: '李四',
        orderSn: 'ORD202310260002',
        totalAmount: 599.99,
        payAmount: 599.99,
        freightAmount: 0,
        couponAmount: 0,
        status: 1,
        receiverName: '李四',
        receiverPhone: '13900139000',
        receiverAddress: '上海市浦东新区某某路456号',
        createTime: '2023-10-26T15:45:00',
        updateTime: '2023-10-26T15:45:00'
      }
    ]
    total.value = 2
  } catch (error) {
    ElMessage.error('获取订单列表失败')
  } finally {
    loading.value = false
  }
}

// 搜索订单
const searchOrders = () => {
  currentPage.value = 1
  fetchOrders()
}

// 处理分页变化
const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchOrders()
}

// 查看详情
const viewDetails = (order: Order) => {
  selectedOrder.value = order
  // 模拟获取订单商品列表
  orderItems.value = [
    {
      id: 1,
      orderId: order.id,
      productName: '示例商品1',
      price: 99.99,
      quantity: 2,
      subtotal: 199.98
    },
    {
      id: 2,
      orderId: order.id,
      productName: '示例商品2',
      price: 199.99,
      quantity: 1,
      subtotal: 199.99
    }
  ]
  showDetailDialog.value = true
}

// 组件挂载时获取数据
onMounted(() => {
  fetchOrders()
})
</script>

<style scoped>
.order-list {
  padding: 20px;
}

.order-details {
  max-height: 60vh;
  overflow-y: auto;
}
</style>