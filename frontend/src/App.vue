<template>
  <div id="app">
    <!-- 登录/注册页面不显示布局 -->
    <div v-if="isAuthPage" class="auth-layout">
      <RouterView />
    </div>
    
    <!-- 主应用布局 -->
    <el-container v-else class="app-container">
      <!-- 侧边栏 -->
      <el-aside width="200px" class="sidebar">
        <div class="logo">
          <el-icon class="logo-icon"><Goods /></el-icon>
          <span>鲸灵商城</span>
        </div>
        <el-menu
          :default-active="currentRoute"
          class="menu"
          router
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409eff"
        >
          <template v-for="item in menuItems" :key="item.index">
            <el-menu-item 
              v-if="!item.children" 
              :index="item.index" 
              :route="item.index"
            >
              <el-icon v-if="item.icon"><component :is="item.icon.replace('el-icon-', '')" /></el-icon>
              <template #title>{{ item.title }}</template>
            </el-menu-item>
            
            <el-sub-menu v-else :index="item.index">
              <template #title>
                <el-icon v-if="item.icon"><component :is="item.icon.replace('el-icon-', '')" /></el-icon>
                <span>{{ item.title }}</span>
              </template>
              <el-menu-item 
                v-for="child in item.children" 
                :key="child.index" 
                :index="child.index"
                :route="child.index"
              >
                {{ child.title }}
              </el-menu-item>
            </el-sub-menu>
          </template>
        </el-menu>
      </el-aside>
      
      <!-- 主内容区 -->
      <el-container>
        <!-- 头部 -->
        <el-header class="header">
          <div class="header-content">
            <h2 class="page-title">{{ currentPageTitle }}</h2>
            <div class="user-info">
              <el-dropdown>
                <span class="el-dropdown-link">
                  <el-avatar :size="32" :src="userInfo.avatar" />
                  <span class="username">{{ userInfo.username }}</span>
                  <el-icon><ArrowDown /></el-icon>
                </span>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="goToProfile">
                      <el-icon><User /></el-icon>
                      个人中心
                    </el-dropdown-item>
                    <el-dropdown-item divided @click="handleLogout">
                      <el-icon><SwitchButton /></el-icon>
                      退出登录
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </div>
          </div>
        </el-header>
        
        <!-- 主体内容 -->
        <el-main class="main">
          <RouterView />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import menuConfig from '@/config/menu'

// 获取当前路由和路由器
const route = useRoute()
const router = useRouter()

// 当前激活的菜单项
const currentRoute = computed(() => route.path)

// 菜单配置
const menuItems = ref(menuConfig)

// 用户信息
const userInfo = ref({
  username: '管理员',
  avatar: ''
})

// 检查是否为认证页面（登录/注册）
const isAuthPage = computed(() => {
  return route.path === '/login' || route.path === '/register'
})

// 当前页面标题
const currentPageTitle = computed(() => {
  const matchedItem = findMenuItem(menuConfig, route.path)
  return matchedItem ? matchedItem.title : '首页'
})

// 递归查找匹配的菜单项
const findMenuItem = (items: any[], path: string): any => {
  for (const item of items) {
    if (item.index === path) {
      return item
    }
    if (item.children) {
      const found = findMenuItem(item.children, path)
      if (found) {
        return found
      }
    }
  }
  // 默认返回首页
  return items[0]
}

// 检查登录状态
const checkLoginStatus = () => {
  const isAuthenticated = localStorage.getItem('isAuthenticated') === 'true'
  
  // 如果未登录且不在认证页面，跳转到登录页面
  if (!isAuthenticated && !isAuthPage.value) {
    router.push('/login')
  }
}

// 跳转到个人中心
const goToProfile = () => {
  ElMessage.info('个人中心功能开发中...')
}

// 处理退出登录
const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    // 清除登录状态
    localStorage.removeItem('isAuthenticated')
    localStorage.removeItem('userInfo')
    
    ElMessage.success('退出登录成功')
    
    // 跳转到登录页面
    router.push('/login')
    
  } catch (error) {
    // 用户取消操作
  }
}

// 组件挂载时检查登录状态
onMounted(() => {
  checkLoginStatus()
  
  // 从本地存储加载用户信息
  const savedUserInfo = localStorage.getItem('userInfo')
  if (savedUserInfo) {
    userInfo.value = JSON.parse(savedUserInfo)
  }
})
</script>

<style scoped>
#app {
  height: 100vh;
}

.auth-layout {
  height: 100vh;
  width: 100vw;
}

.app-container {
  height: 100%;
}

.sidebar {
  background-color: #304156;
  box-shadow: 2px 0 6px rgba(0, 21, 41, 0.35);
  transition: all 0.3s ease;
}

.logo {
  height: 64px;
  line-height: 64px;
  text-align: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  background-color: #2c3e50;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  transition: all 0.3s ease;
}

.logo-icon {
  font-size: 24px;
  color: #409EFF;
}

.menu {
  border: none;
  height: calc(100% - 64px);
  transition: all 0.3s ease;
}

.header {
  background-color: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  padding: 0;
  height: 64px;
  transition: all 0.3s ease;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
  padding: 0 20px;
}

.page-title {
  margin: 0;
  color: #333;
  font-size: 18px;
  font-weight: 600;
}

.user-info {
  display: flex;
  align-items: center;
}

.el-dropdown-link {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 6px;
  transition: all 0.3s ease;
}

.el-dropdown-link:hover {
  background-color: #f5f7fa;
}

.username {
  font-weight: 500;
  color: #303133;
}

.main {
  background-color: #f0f2f5;
  padding: 20px;
  height: calc(100% - 64px);
  overflow-y: auto;
  transition: all 0.3s ease;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .sidebar {
    width: 64px !important;
  }
  
  .logo span {
    display: none;
  }
  
  .logo {
    justify-content: center;
  }
  
  .username {
    display: none;
  }
  
  .main {
    padding: 15px;
  }
}

/* 动画效果 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* 滚动条样式 */
.main::-webkit-scrollbar {
  width: 6px;
}

.main::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

.main::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

.main::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>