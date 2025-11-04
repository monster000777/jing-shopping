<!-- src/views/member/MemberList.vue -->
<template>
  <div class="member-list">
    <h1 class="text-2xl font-bold mb-4">会员管理</h1>
    
    <!-- 搜索和操作栏 -->
    <div class="flex justify-between items-center mb-4">
      <div class="flex space-x-2">
        <el-input 
          v-model="searchQuery" 
          placeholder="搜索会员名称或手机号" 
          clearable
          class="w-64"
        />
        <el-button type="primary" @click="searchMembers">搜索</el-button>
      </div>
    </div>
    
    <!-- 会员表格 -->
    <el-table 
      :data="members" 
      stripe 
      style="width: 100%"
      v-loading="loading"
    >
      <el-table-column prop="id" label="会员ID" width="80" />
      <el-table-column prop="name" label="会员名称" />
      <el-table-column prop="phone" label="手机号" />
      <el-table-column prop="email" label="邮箱" />
      <el-table-column prop="points" label="积分" width="100" />
      <el-table-column prop="level" label="会员等级" width="100">
        <template #default="scope">
          <el-tag>{{ getLevelName(scope.row.level) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="注册时间" width="180">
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
    
    <!-- 会员详情对话框 -->
    <el-dialog 
      title="会员详情" 
      v-model="showDetailDialog"
      width="600px"
    >
      <el-form :model="selectedMember" label-width="100px" v-if="selectedMember">
        <el-form-item label="会员ID">
          <span>{{ selectedMember.id }}</span>
        </el-form-item>
        <el-form-item label="会员名称">
          <span>{{ selectedMember.name }}</span>
        </el-form-item>
        <el-form-item label="手机号">
          <span>{{ selectedMember.phone }}</span>
        </el-form-item>
        <el-form-item label="邮箱">
          <span>{{ selectedMember.email }}</span>
        </el-form-item>
        <el-form-item label="积分">
          <span>{{ selectedMember.points }}</span>
        </el-form-item>
        <el-form-item label="成长值">
          <span>{{ selectedMember.growthValue }}</span>
        </el-form-item>
        <el-form-item label="会员等级">
          <el-tag>{{ getLevelName(selectedMember.level) }}</el-tag>
        </el-form-item>
        <el-form-item label="注册时间">
          <span>{{ formatDate(selectedMember.createTime) }}</span>
        </el-form-item>
        <el-form-item label="最后更新">
          <span>{{ formatDate(selectedMember.updateTime) }}</span>
        </el-form-item>
      </el-form>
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

interface Member {
  id: number
  name: string
  phone: string
  email: string
  points: number
  growthValue: number
  level: number
  createTime: string
  updateTime: string
}

// 响应式数据
const members = ref<Member[]>([])
const loading = ref(false)
const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const showDetailDialog = ref(false)
const selectedMember = ref<Member | null>(null)

// 会员等级映射
const levelMap: Record<number, string> = {
  1: '普通会员',
  2: '银卡会员',
  3: '金卡会员',
  4: '钻石会员'
}

// 获取等级名称
const getLevelName = (level: number): string => {
  return levelMap[level] || '未知等级'
}

// 格式化日期
const formatDate = (dateString: string): string => {
  const date = new Date(dateString)
  return date.toLocaleDateString() + ' ' + date.toLocaleTimeString()
}

// 获取会员列表
const fetchMembers = async () => {
  loading.value = true
  try {
    // 这里应该调用实际的API
    // const response = await api.get('/members', {
    //   params: {
    //     page: currentPage.value,
    //     size: pageSize.value,
    //     keyword: searchQuery.value
    //   }
    // })
    // members.value = response.data
    // total.value = response.total
    
    // 模拟数据
    members.value = [
      {
        id: 1,
        name: '张三',
        phone: '13800138000',
        email: 'zhangsan@example.com',
        points: 1500,
        growthValue: 2000,
        level: 2,
        createTime: '2023-01-15T10:30:00',
        updateTime: '2023-10-20T14:20:00'
      },
      {
        id: 2,
        name: '李四',
        phone: '13900139000',
        email: 'lisi@example.com',
        points: 3200,
        growthValue: 4500,
        level: 3,
        createTime: '2023-03-22T15:45:00',
        updateTime: '2023-10-25T09:15:00'
      }
    ]
    total.value = 2
  } catch (error) {
    ElMessage.error('获取会员列表失败')
  } finally {
    loading.value = false
  }
}

// 搜索会员
const searchMembers = () => {
  currentPage.value = 1
  fetchMembers()
}

// 处理分页变化
const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchMembers()
}

// 查看详情
const viewDetails = (member: Member) => {
  selectedMember.value = member
  showDetailDialog.value = true
}

// 组件挂载时获取数据
onMounted(() => {
  fetchMembers()
})
</script>

<style scoped>
.member-list {
  padding: 20px;
}
</style>