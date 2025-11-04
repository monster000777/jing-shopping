// src/config/menu.ts
export interface MenuItem {
  index: string
  title: string
  icon?: string
  children?: MenuItem[]
}

const menuConfig: MenuItem[] = [
  {
    index: '/home',
    title: '首页',
    icon: 'House'
  },
  {
    index: '/products',
    title: '商品管理',
    icon: 'Goods'
  },
  {
    index: '/members',
    title: '会员管理',
    icon: 'User'
  },
  {
    index: '/orders',
    title: '订单管理',
    icon: 'Document'
  },
  {
    index: '/carts',
    title: '购物车',
    icon: 'ShoppingCart'
  },
  {
    index: '/promotions',
    title: '营销活动',
    icon: 'Discount'
  },
  {
    index: '/statistics',
    title: '数据统计',
    icon: 'DataAnalysis'
  }
]

export default menuConfig