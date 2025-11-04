<!-- src/views/product/ProductList.vue -->
<template>
  <div class="product-list">
    <h1 class="text-2xl font-bold mb-4">商品管理</h1>
    
    <!-- 搜索和操作栏 -->
    <div class="flex justify-between items-center mb-4">
      <div class="flex space-x-2">
        <el-input 
          v-model="searchQuery" 
          placeholder="搜索商品名称" 
          clearable
          class="w-64"
        />
        <el-button type="primary" @click="searchProducts">搜索</el-button>
      </div>
      <el-button type="success" @click="showCreateDialog = true">新增商品</el-button>
    </div>
    
    <!-- 商品表格 -->
    <el-table 
      :data="products" 
      stripe 
      style="width: 100%"
      v-loading="loading"
    >
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="商品名称" />
      <el-table-column prop="price" label="价格" width="120">
        <template #default="scope">
          ¥{{ scope.row.price }}
        </template>
      </el-table-column>
      <el-table-column prop="stock" label="库存" width="100" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
            {{ scope.row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="scope">
          <el-button size="small" @click="editProduct(scope.row)">编辑</el-button>
          <el-button 
            size="small" 
            :type="scope.row.status === 1 ? 'warning' : 'success'"
            @click="toggleStatus(scope.row)"
          >
            {{ scope.row.status === 1 ? '下架' : '上架' }}
          </el-button>
          <el-button size="small" type="danger" @click="deleteProduct(scope.row)">删除</el-button>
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
    
    <!-- 新增/编辑商品对话框 -->
    <el-dialog 
      :title="editingProduct ? '编辑商品' : '新增商品'" 
      v-model="showCreateDialog"
      width="500px"
    >
      <el-form :model="productForm" label-width="80px">
        <el-form-item label="商品名称">
          <el-input v-model="productForm.name" />
        </el-form-item>
        <el-form-item label="商品描述">
          <el-input v-model="productForm.description" type="textarea" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input v-model.number="productForm.price" type="number" />
        </el-form-item>
        <el-form-item label="库存">
          <el-input v-model.number="productForm.stock" type="number" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch
            v-model="productForm.status"
            :active-value="1"
            :inactive-value="0"
            active-text="上架"
            inactive-text="下架"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="showCreateDialog = false">取消</el-button>
          <el-button type="primary" @click="saveProduct">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
// import api from '@/services/api'  // 暂时注释未使用的导入

interface Product {
  id: number
  name: string
  description: string
  price: number
  stock: number
  status: number // 1: 上架, 0: 下架
}

// 响应式数据
const products = ref<Product[]>([])
const loading = ref(false)
const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const showCreateDialog = ref(false)
const editingProduct = ref<Product | null>(null)

const productForm = ref({
  name: '',
  description: '',
  price: 0,
  stock: 0,
  status: 1
})

// 获取商品列表
const fetchProducts = async () => {
  loading.value = true
  try {
    // 这里应该调用实际的API
    // const response = await api.get('/products', {
    //   params: {
    //     page: currentPage.value,
    //     size: pageSize.value,
    //     name: searchQuery.value
    //   }
    // })
    // products.value = response.data
    // total.value = response.total
    
    // 模拟数据
    products.value = [
      {
        id: 1,
        name: '示例商品1',
        description: '这是一个示例商品',
        price: 99.99,
        stock: 100,
        status: 1
      },
      {
        id: 2,
        name: '示例商品2',
        description: '这是另一个示例商品',
        price: 199.99,
        stock: 50,
        status: 0
      }
    ]
    total.value = 2
  } catch (error) {
    ElMessage.error('获取商品列表失败')
  } finally {
    loading.value = false
  }
}

// 搜索商品
const searchProducts = () => {
  currentPage.value = 1
  fetchProducts()
}

// 处理分页变化
const handlePageChange = (page: number) => {
  currentPage.value = page
  fetchProducts()
}

// 编辑商品
const editProduct = (product: Product) => {
  editingProduct.value = product
  productForm.value = { ...product }
  showCreateDialog.value = true
}

// 切换商品状态
const toggleStatus = (product: Product) => {
  ElMessageBox.confirm(
    `确定要${product.status === 1 ? '下架' : '上架'}商品 "${product.name}" 吗？`,
    '确认操作',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      // 这里应该调用实际的API
      // await api.put(`/products/${product.id}/status`, {
      //   status: product.status === 1 ? 0 : 1
      // })
      
      // 模拟更新
      product.status = product.status === 1 ? 0 : 1
      ElMessage.success('操作成功')
    } catch (error) {
      ElMessage.error('操作失败')
      // 恢复状态
      product.status = product.status === 1 ? 1 : 0
    }
  })
}

// 删除商品
const deleteProduct = (product: Product) => {
  ElMessageBox.confirm(
    `确定要删除商品 "${product.name}" 吗？`,
    '确认删除',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    try {
      // 这里应该调用实际的API
      // await api.delete(`/products/${product.id}`)
      
      // 模拟删除
      products.value = products.value.filter(p => p.id !== product.id)
      ElMessage.success('删除成功')
    } catch (error) {
      ElMessage.error('删除失败')
    }
  })
}

// 保存商品（新增或编辑）
const saveProduct = async () => {
  try {
    if (editingProduct.value) {
      // 编辑商品
      // await api.put(`/products/${editingProduct.value.id}`, productForm.value)
      // 模拟更新
      const index = products.value.findIndex(p => p.id === editingProduct.value!.id)
      if (index !== -1) {
        products.value[index] = { ...productForm.value, id: editingProduct.value.id }
      }
      ElMessage.success('商品更新成功')
    } else {
      // 新增商品
      // const response = await api.post('/products', productForm.value)
      // products.value.push(response.data)
      // 模拟新增
      const newProduct = {
        ...productForm.value,
        id: Date.now() // 简单生成ID
      }
      products.value.push(newProduct)
      ElMessage.success('商品新增成功')
    }
    showCreateDialog.value = false
    resetForm()
  } catch (error) {
    ElMessage.error(editingProduct.value ? '商品更新失败' : '商品新增失败')
  }
}

// 重置表单
const resetForm = () => {
  productForm.value = {
    name: '',
    description: '',
    price: 0,
    stock: 0,
    status: 1
  }
  editingProduct.value = null
}

// 组件挂载时获取数据
onMounted(() => {
  fetchProducts()
})
</script>

<style scoped>
.product-list {
  padding: 20px;
}
</style>