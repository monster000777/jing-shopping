// src/services/cart.ts
import api from './api'

interface CartItem {
  id?: number
  memberId: number
  productId: number
  quantity: number
  createdAt?: string
  updatedAt?: string
}

// 添加商品到购物车
export const addToCart = (memberId: number, productId: number, quantity: number = 1) => {
  return api.post('/carts/add', null, {
    params: {
      memberId,
      productId,
      quantity
    }
  })
}

// 更新购物车商品数量
export const updateCartItem = (memberId: number, productId: number, quantity: number) => {
  return api.put('/carts/update', null, {
    params: {
      memberId,
      productId,
      quantity
    }
  })
}

// 从购物车移除商品
export const removeFromCart = (memberId: number, productId: number) => {
  return api.delete('/carts/remove', {
    params: {
      memberId,
      productId
    }
  })
}

// 获取购物车列表
export const getCartList = (memberId: number) => {
  return api.get(`/carts/list`, {
    params: {
      memberId
    }
  })
}

// 清空购物车
export const clearCart = (memberId: number) => {
  return api.delete('/carts/clear', {
    params: {
      memberId
    }
  })
}

// 获取购物车商品数量
export const getCartItemCount = (memberId: number) => {
  return api.get('/carts/count', {
    params: {
      memberId
    }
  })
}