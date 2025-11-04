# 鲸灵私域商城系统 🛍️

基于 Spring Boot + Vue 3 的现代化商城管理系统

## 📋 项目简介

鲸灵商城是一个功能完善的私域电商管理系统，包含用户管理、商品管理、订单管理、购物车、促销活动等核心功能。

### 技术栈

**后端:**
- Spring Boot 2.x
- Spring Security (JWT认证)
- MyBatis-Flex (ORM)
- MySQL 8.0
- Maven

**前端:**
- Vue 3
- TypeScript
- Element Plus
- Vite
- Axios
- Pinia

## 🚀 快速开始

### 前置要求

- Java 8+
- Maven 3.6+
- Node.js 16+
- MySQL 5.7+ / 8.0+

### 1. 数据库初始化

```bash
# 使用MySQL客户端执行
mysql -u root -p
source backend/mall-core/init-database.sql
```

或者手动创建：
```sql
CREATE DATABASE IF NOT EXISTS jingling_mall DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

然后执行：`backend/mall-core/src/main/resources/db/schema.sql`

### 2. 配置后端

修改 `backend/mall-core/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/jingling_mall?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai
    username: root
    password: your_password  # 修改为你的MySQL密码
```

### 3. 启动后端服务

```bash
cd backend/mall-core
mvn spring-boot:run
```

后端服务将运行在: http://localhost:9090

### 4. 启动前端服务

```bash
cd frontend
npm install  # 首次运行需要安装依赖
npm run dev
```

前端服务将运行在: http://localhost:5173

## 📁 项目结构

```
jing-shopping/
├── backend/                 # 后端项目
│   └── mall-core/          
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/
│       │   │   │   └── com/jingling/mall/core/
│       │   │   │       ├── auth/          # 认证模块
│       │   │   │       ├── cart/          # 购物车模块
│       │   │   │       ├── config/        # 配置类
│       │   │   │       ├── filter/        # 过滤器
│       │   │   │       ├── member/        # 会员模块
│       │   │   │       ├── order/         # 订单模块
│       │   │   │       ├── product/       # 商品模块
│       │   │   │       ├── promotion/     # 促销模块
│       │   │   │       └── util/          # 工具类
│       │   │   └── resources/
│       │   │       ├── application.yml    # 应用配置
│       │   │       └── db/               # 数据库脚本
│       │   └── test/
│       ├── pom.xml
│       └── init-database.sql             # 快速初始化脚本
├── frontend/                # 前端项目
│   ├── src/
│   │   ├── components/      # 组件
│   │   ├── config/         # 配置
│   │   ├── router/         # 路由
│   │   ├── services/       # API服务
│   │   ├── views/          # 页面
│   │   ├── App.vue
│   │   └── main.ts
│   ├── package.json
│   └── vite.config.ts
├── docs/                    # 项目文档
├── SETUP-GUIDE.md          # 详细设置指南
└── README.md               # 本文件
```

## 🔐 默认账号

系统启动后可以自行注册账号，或使用测试数据中的账号。

注册要求：
- 用户名：3-20个字符
- 密码：6-20个字符
- 手机号：11位数字
- 邮箱：有效的邮箱格式

## 🎯 核心功能

### 已实现功能

- ✅ 用户注册/登录
- ✅ JWT身份认证
- ✅ 会员管理
- ✅ 商品管理
- ✅ 购物车功能
- ✅ 订单管理
- ✅ 促销活动管理
- ✅ 数据统计

### 功能模块

1. **认证模块** - 用户注册、登录、JWT token管理
2. **会员模块** - 会员信息管理、等级、积分
3. **商品模块** - 商品CRUD、分类管理、库存管理
4. **购物车模块** - 添加商品、修改数量、删除商品
5. **订单模块** - 订单创建、状态管理、订单详情
6. **促销模块** - 促销活动、优惠券管理

## 🔧 配置说明

### 后端配置

**数据库配置** (`application.yml`)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/jingling_mall
    username: root
    password: your_password
```

**JWT配置**
```yaml
jwt:
  secret: your-secret-key
  expiration: 86400000  # 24小时
```

**服务器配置**
```yaml
server:
  port: 9090
```

### 前端配置

**API代理** (`vite.config.ts`)
```typescript
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:9090',
      changeOrigin: true
    }
  }
}
```

## 🛠️ 开发指南

### 后端开发

```bash
cd backend/mall-core

# 编译项目
mvn clean compile

# 运行测试
mvn test

# 打包
mvn clean package

# 运行
mvn spring-boot:run
```

### 前端开发

```bash
cd frontend

# 安装依赖
npm install

# 开发模式
npm run dev

# 构建生产版本
npm run build

# 预览构建结果
npm run preview
```

## 📝 API文档

### 认证相关

- `POST /api/auth/register` - 用户注册
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/verify` - 验证token

### 会员相关

- `GET /api/members` - 获取会员列表
- `GET /api/members/{id}` - 获取会员详情
- `PUT /api/members/{id}` - 更新会员信息
- `DELETE /api/members/{id}` - 删除会员

### 商品相关

- `GET /api/products` - 获取商品列表
- `GET /api/products/{id}` - 获取商品详情
- `POST /api/products` - 创建商品
- `PUT /api/products/{id}` - 更新商品
- `DELETE /api/products/{id}` - 删除商品

### 购物车相关

- `GET /api/carts/list` - 获取购物车列表
- `POST /api/carts/add` - 添加商品到购物车
- `PUT /api/carts/update` - 更新购物车商品数量
- `DELETE /api/carts/remove` - 从购物车移除商品
- `DELETE /api/carts/clear` - 清空购物车

## 🐛 问题排查

### 常见问题

**1. 后端无法启动**
- 检查MySQL服务是否运行
- 检查数据库配置是否正确
- 检查端口9090是否被占用

**2. 前端无法连接后端**
- 检查后端服务是否启动
- 检查Vite代理配置
- 检查CORS配置

**3. 登录失败**
- 检查用户名密码是否正确
- 查看浏览器控制台错误信息
- 查看后端日志

详细的故障排查请参考 [SETUP-GUIDE.md](./SETUP-GUIDE.md)

## 📖 更多文档

- [详细设置指南](./SETUP-GUIDE.md) - 完整的安装和配置步骤
- [项目结构说明](./docs/project-structure.md) - 详细的项目结构文档

## 📄 许可证

MIT License

## 👥 贡献

欢迎提交 Issue 和 Pull Request！

## 📧 联系方式

如有问题，请创建 Issue 或联系项目维护者。

---

**Happy Coding! 🎉**
