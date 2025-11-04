// src/services/auth.ts
import api from './api'

// 登录请求接口
export interface LoginRequest {
  username: string
  password: string
}

// 注册请求接口
export interface RegisterRequest {
  username: string
  password: string
  nickname: string
  phone?: string
  email?: string
}

// 登录响应接口
export interface LoginResponse {
  success: boolean
  message: string
  data?: {
    token: string
    user: {
      id: number
      username: string
      nickname: string
      avatar?: string
    }
  }
}

// 注册响应接口
export interface RegisterResponse {
  success: boolean
  message: string
  data?: {
    id: number
    username: string
  }
}

/**
 * 用户登录
 */
export const login = async (data: LoginRequest): Promise<LoginResponse> => {
  try {
    const response: any = await api.post('/auth/login', data)
    
    // 保存token到localStorage
    // 注意：api拦截器已经返回了response.data，所以response就是后端返回的数据
    if (response.success && response.data && response.data.token) {
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('user', JSON.stringify(response.data.user))
      localStorage.setItem('isAuthenticated', 'true')
    }
    
    return response
  } catch (error: any) {
    console.error('Login error:', error)
    return {
      success: false,
      message: error.response?.data?.message || '登录失败，请稍后重试'
    }
  }
}

/**
 * 用户注册
 */
export const register = async (data: RegisterRequest): Promise<RegisterResponse> => {
  try {
    const response: any = await api.post('/auth/register', data)
    // 注意：api拦截器已经返回了response.data，所以response就是后端返回的数据
    return response
  } catch (error: any) {
    console.error('Register error:', error)
    return {
      success: false,
      message: error.response?.data?.message || '注册失败，请稍后重试'
    }
  }
}

/**
 * 用户注销
 */
export const logout = (): void => {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  localStorage.removeItem('isAuthenticated')
}

/**
 * 获取当前用户信息
 */
export const getCurrentUser = () => {
  const userStr = localStorage.getItem('user')
  if (userStr) {
    try {
      return JSON.parse(userStr)
    } catch (error) {
      console.error('Parse user error:', error)
      return null
    }
  }
  return null
}

/**
 * 获取认证token
 */
export const getToken = (): string | null => {
  return localStorage.getItem('token')
}

/**
 * 检查用户是否已登录
 */
export const isLoggedIn = (): boolean => {
  return !!getToken()
}