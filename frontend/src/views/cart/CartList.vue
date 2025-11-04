<template>
  <div class="cart-container">
    <el-card class="cart-card">
      <template #header>
        <div class="card-header">
          <span>购物车</span>
          <el-button type="danger" @click="handleClearCart" :disabled="cartItems.length === 0">清空购物车</el-button>
        </div>
      </template>
      
      <div v-if="cartItems.length === 0" class="empty-cart">
        <el-empty description="购物车为空" />
      </div>
      
      <div v-else>
        <el-table :data="cartItems" style="width: 100%" @selection-change="handleSelectionChange">
          <el-table-column type="selection" width="55" />
          <el-table-column prop="product.name" label="商品名称" />
          <el-table-column prop="product.price" label="单价" width="120">
            <template #default="scope">
              ¥{{ scope.row.product.price }}
            </template>
          </el-table-column>
          <el-table-column label="数量" width="150">
            <template #default="scope">
              <el-input-number 
                v-model="scope.row.cart.quantity" 
                :min="1" 
                :max="99" 
                @change="updateQuantity(scope.row.cart)" 
              />
            </template>
          </el-table-column>
          <el-table-column label="小计" width="120">
            <template #default="scope">
              ¥{{ (scope.row.product.price * scope.row.cart.quantity).toFixed(2) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="120">
            <template #default="scope">
              <el-button type="danger" @click="handleRemoveFromCart(scope.row.cart)" size="small">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        
        <div class="cart-footer">
          <div class="cart-summary">
            <span>已选择 {{ selectedItems.length }} 件商品</span>
            <span class="total-price">总价：¥{{ totalPrice.toFixed(2) }}</span>
          </div>
          <el-button type="primary" size="large" @click="checkout">去结算</el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getCartList, updateCartItem, removeFromCart, clearCart } from '@/services/cart'
import { getCurrentUser } from '@/services/auth'

// 定义接口类型
interface Product {
  id: number
  name: string
  price: number
  stock?: number
}

interface Cart {
  id: number
  memberId: number
  productId: number
  quantity: number
}

interface CartItemData {
  cart: Cart
  product: Product
}

// 购物车数据
const cartItems = ref<CartItemData[]>([])
const selectedItems = ref<number[]>([])

// 当前用户ID（从认证信息中获取）
const currentUser = getCurrentUser()
const memberId = currentUser ? currentUser.id : null

// 计算总价
const totalPrice = computed(() => {
  return selectedItems.value.reduce((total, itemId) => {
    const cartItem = cartItems.value.find(ci => ci.cart.id === itemId)
    return total + (cartItem ? cartItem.product.price * cartItem.cart.quantity : 0)
  }, 0)
})

// 获取购物车列表
const fetchCartList = async () => {
  try {
    const response: any = await getCartList(memberId!)
    // 后端返回的数据格式为 { success: true, data: [...], message: "success" }
    if (response.success) {
      cartItems.value = response.data.map((item: any) => ({
        cart: item.cart,
        product: item.product
      }))
    } else {
      ElMessage.error(response.message || '获取购物车列表失败')
    }
  } catch (error: any) {
    ElMessage.error('获取购物车列表失败: ' + (error?.message || '未知错误'))
  }
}

// 更新商品数量
const updateQuantity = async (cart: Cart) => {
  try {
    const response: any = await updateCartItem(cart.memberId, cart.productId, cart.quantity)
    
    if (response.success) {
      ElMessage.success('数量更新成功')
    } else {
      ElMessage.error(response.message || '数量更新失败')
    }
  } catch (error: any) {
    ElMessage.error('数量更新失败: ' + (error?.message || '未知错误'))
  }
}

// 从购物车移除商品
const handleRemoveFromCart = async (cart: Cart) => {
  try {
    const response: any = await removeFromCart(cart.memberId, cart.productId)
    
    if (response.success) {
      ElMessage.success('商品已从购物车移除')
      // 重新获取购物车列表
      fetchCartList()
    } else {
      ElMessage.error(response.message || '移除商品失败')
    }
  } catch (error: any) {
    ElMessage.error('移除商品失败: ' + (error?.message || '未知错误'))
  }
}

// 清空购物车
const handleClearCart = async () => {
  ElMessageBox.confirm('确定要清空购物车吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const response: any = await clearCart(memberId!)
      
      if (response.success) {
        ElMessage.success('购物车已清空')
        cartItems.value = []
      } else {
        ElMessage.error(response.message || '清空购物车失败')
      }
    } catch (error: any) {
      ElMessage.error('清空购物车失败: ' + (error?.message || '未知错误'))
    }
  }).catch(() => {
    // 取消操作
  })
}

// 处理选择变化
const handleSelectionChange = (selection: CartItemData[]) => {
  selectedItems.value = selection.map((item: CartItemData) => item.cart.id)
}

// 去结算
const checkout = () => {
  if (selectedItems.value.length === 0) {
    ElMessage.warning('请至少选择一件商品')
    return
  }
  
  ElMessage.success('跳转到结算页面')
  // 这里可以跳转到结算页面
}

// 组件挂载时获取购物车列表
onMounted(() => {
  if (!memberId) {
    ElMessage.warning('请先登录后再查看购物车')
    return
  }
  fetchCartList()
})
</script>

<style scoped>
.cart-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.empty-cart {
  text-align: center;
  padding: 40px 0;
}

.cart-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #eee;
}

.cart-summary {
  display: flex;
  align-items: center;
  gap: 20px;
}

.total-price {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
}
</style>