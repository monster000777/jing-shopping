<!-- src/views/promotion/PromotionList.vue -->
<template>
  <div class="promotion-list">
    <h1 class="text-2xl font-bold mb-4">营销活动</h1>
    
    <!-- 操作栏 -->
    <div class="flex justify-between items-center mb-4">
      <div></div>
      <el-button type="success" @click="showCreateDialog = true">新增活动</el-button>
    </div>
    
    <!-- 营销活动表格 -->
    <el-table 
      :data="promotions" 
      stripe 
      style="width: 100%"
      v-loading="loading"
    >
      <el-table-column prop="id" label="活动ID" width="80" />
      <el-table-column prop="name" label="活动名称" />
      <el-table-column prop="type" label="活动类型" width="100">
        <template #default="scope">
          <el-tag :type="getTypeType(scope.row.type)">
            {{ getTypeName(scope.row.type) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="description" label="活动描述" />
      <el-table-column prop="startTime" label="开始时间" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.startTime) }}
        </template>
      </el-table-column>
      <el-table-column prop="endTime" label="结束时间" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.endTime) }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="活动状态" width="100">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">
            {{ getStatusName(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button size="small" @click="editPromotion(scope.row)">编辑</el-button>
          <el-button 
            size="small" 
            :type="scope.row.status === 1 ? 'warning' : 'success'"
            @click="toggleStatus(scope.row)"
          >
            {{ scope.row.status === 1 ? '结束' : '启用' }}
          </el-button>
          <el-button size="small" type="danger" @click="deletePromotion(scope.row)">删除</el-button>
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
    
    <!-- 新增/编辑营销活动对话框 -->
    <el-dialog 
      :title="editingPromotion ? '编辑活动' : '新增活动'" 
      v-model="showCreateDialog"
      width="600px"
    >
      <el-form :model="promotionForm" label-width="100px">
        <el-form-item label="活动名称" required>
          <el-input v-model="promotionForm.name" />
        </el-form-item>
        <el-form-item label="活动类型" required>
          <el-select v-model="promotionForm.type" placeholder="请选择活动类型">
            <el-option label="满减" :value="1" />
            <el-option label="折扣" :value="2" />
            <el-option label="赠品" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="活动描述">
          <el-input v-model="promotionForm.description" type="textarea" />
        </el-form-item>
        <el-form-item label="开始时间" required>
          <el-date-picker
            v-model="promotionForm.startTime"
            type="datetime"
            placeholder="选择开始时间"
            format="YYYY-MM-DD HH:mm:ss"
            value-format="YYYY-MM-DD HH:mm:ss"
          />
        </el-form-item>
        <el-form-item label="结束时间" required>
          <el-date-picker
            v-model="promotionForm.endTime"
            type="datetime"
            placeholder="选择结束时间"
            format="YYYY-MM-DD HH:mm:ss"
            value-format="YYYY-MM-DD HH:mm:ss"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="showCreateDialog = false">取消</el-button>
          <el-button type="primary" @click="savePromotion">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
// import api from '@/services/api' // 未使用，已注释

interface Promotion {
  id: number
  name: string
  type: number
  description: string
  startTime: string
  endTime: string
  status: number
  createTime: string
  updateTime: string
}

// 响应式数据
const promotions = ref<Promotion[]>([])
const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const showCreateDialog = ref(false)
const editingPromotion = ref<Promotion | null>(null)

const promotionForm = ref<{
  name: string
  type: number
  description: string
  startTime: string
  endTime: string
}>({
  name: '',
  type: 1,
  description: '',
  startTime: '',
  endTime: ''
})

// 活动类型映射
const typeMap: Record<number, string> = {
  1: '满减',
  2: '折扣',
  3: '赠品'
}

// 活动类型标签类型映射
const typeTypeMap: Record<number, string> = {
  1: 'primary',
  2: 'success',
  3: 'warning'
}

// 活动状态映射
const statusMap: Record<number, string> = {
  0: '未开始',
  1: '进行中',
  2: '已结束'
}

// 活动状态标签类型映射
const statusTypeMap: Record<number, string> = {
  0: 'info',
  1: 'success',
  2: 'danger'
}

// 获取活动类型名称
const getTypeName = (type: number): string => {
  return typeMap[type] || '未知类型'
}

// 获取活动类型标签类型
const getTypeType = (type: number): string => {
  return typeTypeMap[type] || 'info'
}

// 获取活动状态名称
const getStatusName = (status: number): string => {
  return statusMap[status] || '未知状态'
}

// 获取活动状态标签类型
const getStatusType = (status: number): string => {
  return statusTypeMap[status] || 'info'
}

// 格式化日期
const formatDate = (dateString: string): string => {
  const date = new Date(dateString)
  return date.toLocaleDateString() + ' ' + date.toLocaleTimeString()
}

// 获取营销活动列表
const fetchPromotions = async () => {
  loading.value = true
  try {
    // 这里应该调用实际的API
    // const response = await api.get('/promotions', {
    //   params: {
    //     page: currentPage.value,
    //     size: pageSize.value
    //   }
    // })
    // promotions.value = response.data
    // total.value = response.total
    
    // 模拟数据
    promotions.value = [
      {
        id: 1,
        name: '双11大促',
        type: 1,
        description: '满300减50',
        startTime: '2023-11-11T00:00:00',
        endTime: '2023-11-11T23:59:59',
        status: 1,
        createTime: '2023-11-01T10:00:00',
        updateTime: '2023-11-10T15:30:00'
      },
      {
        id: 2,
        name: '圣诞活动',
        type: 2,
        description: '全场9折',
        startTime: '2023-12-20T00:00:00',
        endTime: '2023-12-25T23:59:59',
        status: 0,
        createTime: '2023-12-01T09:00:00',
        updateTime: '2023-12-01T09:00:00'
      }
    ]
    total.value = 2
  } catch (error) {
    ElMessage.error('获取营销活动列表失败')
  } finally {
    loading.value = false
  }
}

// 处理分页变化
const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchPromotions()
}

// 编辑营销活动
const editPromotion = (promotion: Promotion) => {
  editingPromotion.value = promotion
  promotionForm.value = { ...promotion }
  showCreateDialog.value = true
}

// 切换营销活动状态
const toggleStatus = (promotion: Promotion) => {
  const action = promotion.status === 1 ? '结束' : '启用'
  ElMessageBox.confirm(
    `确定要${action}活动 "${promotion.name}" 吗？`,
    '确认操作',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      // 这里应该调用实际的API
      // await api.put(`/promotions/${promotion.id}/status`, {
      //   status: promotion.status === 1 ? 2 : 1
      // })
      
      // 模拟更新
      promotion.status = promotion.status === 1 ? 2 : 1
      ElMessage.success('操作成功')
    } catch (error) {
      ElMessage.error('操作失败')
      // 恢复状态
      promotion.status = promotion.status === 1 ? 1 : 2
    }
  })
}

// 删除营销活动
const deletePromotion = (promotion: Promotion) => {
  ElMessageBox.confirm(
    `确定要删除活动 "${promotion.name}" 吗？`,
    '确认删除',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      // 这里应该调用实际的API
      // await api.delete(`/promotions/${promotion.id}`)
      
      // 模拟删除
      promotions.value = promotions.value.filter(p => p.id !== promotion.id)
      ElMessage.success('删除成功')
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 保存营销活动（新增或编辑）
const savePromotion = async () => {
  try {
    if (editingPromotion.value) {
      // 编辑营销活动
      // await api.put(`/promotions/${editingPromotion.value.id}`, promotionForm.value)
      // 模拟更新
      const index = promotions.value.findIndex(p => p.id === editingPromotion.value!.id)
      if (index !== -1) {
        promotions.value[index] = { 
          ...promotionForm.value, 
          id: editingPromotion.value.id,
          status: editingPromotion.value.status,
          createTime: editingPromotion.value.createTime,
          updateTime: new Date().toISOString()
        }
      }
      ElMessage.success('活动更新成功')
    } else {
      // 新增营销活动
      // const response = await api.post('/promotions', promotionForm.value)
      // promotions.value.push(response.data)
      // 模拟新增
      const newPromotion = {
        ...promotionForm.value,
        id: Date.now(), // 简单生成ID
        status: 0, // 默认未开始
        createTime: new Date().toISOString(),
        updateTime: new Date().toISOString()
      }
      promotions.value.push(newPromotion)
      ElMessage.success('活动新增成功')
    }
    showCreateDialog.value = false
    resetForm()
  } catch (error) {
    ElMessage.error(editingPromotion.value ? '活动更新失败' : '活动新增失败')
  }
}

// 重置表单
const resetForm = () => {
  promotionForm.value = {
    name: '',
    type: 1,
    description: '',
    startTime: '',
    endTime: ''
  }
  editingPromotion.value = null
}

// 组件挂载时获取数据
onMounted(() => {
  fetchPromotions()
})
</script>

<style scoped>
.promotion-list {
  padding: 20px;
}
</style>