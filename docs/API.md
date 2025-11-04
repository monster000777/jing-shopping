# API 接口文档

## 基础信息

- 基础路径: `http://localhost:9090/api`
- 请求格式: `application/json`
- 响应格式: `application/json`
- 字符编码: `UTF-8`

## 通用响应格式

### 成功响应
```json
{
  "success": true,
  "message": "操作成功",
  "data": {
    // 具体数据
  }
}
```

### 失败响应
```json
{
  "success": false,
  "message": "错误信息"
}
```

---

## 认证相关接口

### 1. 用户注册

**请求**
- 方法: `POST`
- 路径: `/auth/register`
- 认证: 不需要

**请求参数**
```json
{
  "username": "string",    // 用户名，3-20字符
  "password": "string",    // 密码，6-20字符
  "nickname": "string",    // 昵称
  "phone": "string",       // 手机号，11位数字
  "email": "string"        // 邮箱
}
```

**成功响应**
```json
{
  "success": true,
  "message": "注册成功",
  "data": {
    "id": 1,
    "username": "testuser"
  }
}
```

**错误响应**
```json
{
  "success": false,
  "message": "用户名已存在"
}
```

---

### 2. 用户登录

**请求**
- 方法: `POST`
- 路径: `/auth/login`
- 认证: 不需要

**请求参数**
```json
{
  "username": "string",    // 用户名
  "password": "string"     // 密码
}
```

**成功响应**
```json
{
  "success": true,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "user": {
      "id": 1,
      "username": "testuser",
      "nickname": "测试用户",
      "phone": "13800138000",
      "email": "test@example.com",
      "avatar": null,
      "level": 1,
      "points": 0,
      "balance": 0.00,
      "status": 1
    }
  }
}
```

**错误响应**
```json
{
  "success": false,
  "message": "用户名或密码错误"
}
```

---

### 3. 验证Token

**请求**
- 方法: `POST`
- 路径: `/auth/verify`
- 认证: 需要

**请求头**
```
Authorization: Bearer {token}
```

**成功响应**
```json
{
  "success": true,
  "user": {
    "id": 1,
    "username": "testuser",
    "nickname": "测试用户"
  }
}
```

---

## 会员管理接口

### 1. 获取会员列表

**请求**
- 方法: `GET`
- 路径: `/members`
- 认证: 需要

**查询参数**
- `page`: 页码，默认1
- `size`: 每页数量，默认10

**成功响应**
```json
{
  "success": true,
  "data": {
    "total": 100,
    "list": [
      {
        "id": 1,
        "username": "user1",
        "nickname": "用户1",
        "phone": "13800138000",
        "email": "user1@example.com",
        "level": 1,
        "points": 100,
        "status": 1,
        "createdAt": "2024-01-01 10:00:00"
      }
    ]
  }
}
```

---

### 2. 获取会员详情

**请求**
- 方法: `GET`
- 路径: `/members/{id}`
- 认证: 需要

**成功响应**
```json
{
  "success": true,
  "data": {
    "id": 1,
    "username": "testuser",
    "nickname": "测试用户",
    "phone": "13800138000",
    "email": "test@example.com",
    "avatar": "http://example.com/avatar.jpg",
    "gender": 1,
    "birthday": "1990-01-01",
    "level": 2,
    "points": 500,
    "balance": 100.00,
    "status": 1,
    "lastLoginTime": "2024-01-01 10:00:00",
    "createdAt": "2024-01-01 10:00:00"
  }
}
```

---

## 商品管理接口

### 1. 获取商品列表

**请求**
- 方法: `GET`
- 路径: `/products`
- 认证: 需要

**查询参数**
- `page`: 页码
- `size`: 每页数量
- `keyword`: 搜索关键词
- `categoryId`: 分类ID
- `status`: 状态（0-下架，1-上架）

**成功响应**
```json
{
  "success": true,
  "data": {
    "total": 50,
    "list": [
      {
        "id": 1,
        "name": "商品名称",
        "description": "商品描述",
        "price": 99.00,
        "originalPrice": 199.00,
        "stock": 100,
        "sales": 50,
        "mainImage": "http://example.com/image.jpg",
        "status": 1,
        "isHot": 1,
        "isNew": 0
      }
    ]
  }
}
```

---

### 2. 创建商品

**请求**
- 方法: `POST`
- 路径: `/products`
- 认证: 需要

**请求参数**
```json
{
  "categoryId": 1,
  "name": "商品名称",
  "description": "商品描述",
  "detail": "商品详情",
  "price": 99.00,
  "originalPrice": 199.00,
  "costPrice": 50.00,
  "stock": 100,
  "mainImage": "http://example.com/image.jpg",
  "images": "image1.jpg,image2.jpg",
  "status": 1
}
```

---

## 购物车接口

### 1. 获取购物车列表

**请求**
- 方法: `GET`
- 路径: `/carts/list`
- 认证: 需要

**查询参数**
- `memberId`: 会员ID

**成功响应**
```json
{
  "success": true,
  "data": [
    {
      "cart": {
        "id": 1,
        "memberId": 1,
        "productId": 1,
        "quantity": 2
      },
      "product": {
        "id": 1,
        "name": "商品名称",
        "price": 99.00,
        "mainImage": "http://example.com/image.jpg",
        "stock": 100
      }
    }
  ]
}
```

---

### 2. 添加商品到购物车

**请求**
- 方法: `POST`
- 路径: `/carts/add`
- 认证: 需要

**查询参数**
- `memberId`: 会员ID
- `productId`: 商品ID
- `quantity`: 数量，默认1

**成功响应**
```json
{
  "success": true,
  "message": "添加成功",
  "data": {
    "id": 1,
    "memberId": 1,
    "productId": 1,
    "quantity": 1
  }
}
```

---

### 3. 更新购物车商品数量

**请求**
- 方法: `PUT`
- 路径: `/carts/update`
- 认证: 需要

**查询参数**
- `memberId`: 会员ID
- `productId`: 商品ID
- `quantity`: 新数量

**成功响应**
```json
{
  "success": true,
  "message": "更新成功"
}
```

---

### 4. 从购物车移除商品

**请求**
- 方法: `DELETE`
- 路径: `/carts/remove`
- 认证: 需要

**查询参数**
- `memberId`: 会员ID
- `productId`: 商品ID

**成功响应**
```json
{
  "success": true,
  "message": "删除成功"
}
```

---

### 5. 清空购物车

**请求**
- 方法: `DELETE`
- 路径: `/carts/clear`
- 认证: 需要

**查询参数**
- `memberId`: 会员ID

**成功响应**
```json
{
  "success": true,
  "message": "清空成功"
}
```

---

## 订单管理接口

### 1. 创建订单

**请求**
- 方法: `POST`
- 路径: `/orders`
- 认证: 需要

**请求参数**
```json
{
  "memberId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2,
      "price": 99.00
    }
  ],
  "receiverName": "张三",
  "receiverPhone": "13800138000",
  "receiverProvince": "北京市",
  "receiverCity": "北京市",
  "receiverDistrict": "朝阳区",
  "receiverAddress": "xxx街道xxx号",
  "remark": "备注信息"
}
```

---

### 2. 获取订单列表

**请求**
- 方法: `GET`
- 路径: `/orders`
- 认证: 需要

**查询参数**
- `memberId`: 会员ID
- `status`: 订单状态
- `page`: 页码
- `size`: 每页数量

---

## 促销活动接口

### 1. 获取促销列表

**请求**
- 方法: `GET`
- 路径: `/promotions`
- 认证: 需要

**成功响应**
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "name": "满减活动",
      "description": "满100减20",
      "type": 1,
      "discountValue": 20.00,
      "minAmount": 100.00,
      "startTime": "2024-01-01 00:00:00",
      "endTime": "2024-12-31 23:59:59",
      "status": 1
    }
  ]
}
```

---

## 错误码说明

| 错误码 | 说明 |
|-------|------|
| 400 | 请求参数错误 |
| 401 | 未授权，需要登录 |
| 403 | 禁止访问 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

---

## 认证说明

需要认证的接口必须在请求头中携带JWT token：

```
Authorization: Bearer {your_token}
```

Token在登录成功后返回，有效期为24小时。

