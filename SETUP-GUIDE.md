# 🚀 鲸灵商城系统 - 完整启动指南

## 📋 前置要求检查

在开始之前，请确保已安装：
- ✅ Java 8 或更高版本
- ✅ Maven 3.6+
- ✅ MySQL 5.7+ 或 8.0+
- ✅ Node.js 16+

---

## 第一步：启动并配置MySQL数据库

### 1.1 启动MySQL服务

**Windows系统：**
```bash
# 方法1：服务管理器
# Win+R 输入 services.msc，找到MySQL服务，点击启动

# 方法2：命令行
net start MySQL80
# 或
net start MySQL
```

### 1.2 创建数据库和表

打开MySQL命令行或者使用MySQL Workbench，执行以下操作：

```bash
# 方法1：使用命令行
mysql -u root -p

# 然后在MySQL命令行中执行：
source E:/jing-shopping/backend/mall-core/src/main/resources/db/schema.sql
```

**或者手动执行SQL：**

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS jingling_mall DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE jingling_mall;

-- 查看数据库是否创建成功
SHOW DATABASES LIKE 'jingling_mall';

-- 创建会员表
CREATE TABLE IF NOT EXISTS `member` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '会员ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码',
    `nickname` VARCHAR(50) COMMENT '昵称',
    `phone` VARCHAR(20) COMMENT '手机号',
    `email` VARCHAR(100) COMMENT '邮箱',
    `avatar` VARCHAR(255) COMMENT '头像URL',
    `gender` TINYINT DEFAULT 0 COMMENT '性别：0-未知 1-男 2-女',
    `birthday` DATE COMMENT '生日',
    `level` INT DEFAULT 1 COMMENT '会员等级',
    `points` INT DEFAULT 0 COMMENT '积分',
    `balance` DECIMAL(10,2) DEFAULT 0.00 COMMENT '余额',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    `last_login_time` DATETIME COMMENT '最后登录时间',
    `last_login_ip` VARCHAR(50) COMMENT '最后登录IP',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    UNIQUE KEY `uk_phone` (`phone`),
    KEY `idx_status` (`status`),
    KEY `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='会员表';

-- 验证表是否创建成功
SHOW TABLES;
DESC member;
```

---

## 第二步：检查并修改后端配置

### 2.1 检查 application.yml

打开文件：`backend/mall-core/src/main/resources/application.yml`

确保配置如下：

```yaml
server:
  port: 9090
  
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/jingling_mall?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai
    username: root
    password: root  # 改成你的MySQL密码
    driver-class-name: com.mysql.cj.jdbc.Driver
```

⚠️ **重要：** 将 `password: root` 改成你的MySQL实际密码！

---

## 第三步：启动后端服务

### 3.1 打开新的命令行窗口

```bash
# 进入后端目录
cd E:\jing-shopping\backend\mall-core

# 清理并编译
mvn clean compile

# 启动服务
mvn spring-boot:run
```

### 3.2 验证启动成功

看到类似以下输出表示启动成功：
```
Started MallCoreApplication in X seconds
```

⚠️ **常见问题：**

**问题1：端口被占用**
```
Error: Port 9090 is already in use
```
解决：更改application.yml中的端口号，或关闭占用9090端口的程序

**问题2：数据库连接失败**
```
Could not connect to database
```
解决：
- 检查MySQL是否启动
- 检查用户名密码是否正确
- 检查数据库名是否正确

**问题3：编译错误**
```
Compilation error
```
解决：
```bash
mvn clean install -DskipTests
```

---

## 第四步：启动前端服务

### 4.1 打开另一个命令行窗口

```bash
# 进入前端目录
cd E:\jing-shopping\frontend

# 如果是第一次运行，先安装依赖
npm install

# 启动开发服务器
npm run dev
```

### 4.2 验证启动成功

看到类似以下输出：
```
  ➜  Local:   http://localhost:5173/
  ➜  Network: use --host to expose
```

---

## 第五步：测试功能

### 5.1 使用诊断工具

在浏览器中打开：`E:\jing-shopping\diagnose-issue.html`

点击"开始诊断"，确保所有测试通过。

### 5.2 访问应用

打开浏览器访问：`http://localhost:5173`

### 5.3 测试注册

1. 点击"立即注册"
2. 填写信息：
   - 用户名：testuser
   - 密码：123456
   - 手机号：13800138000
   - 邮箱：test@example.com
3. 勾选协议
4. 点击"立即注册"

### 5.4 测试登录

1. 使用刚才注册的账号登录
2. 应该跳转到主页

---

## 🔧 故障排查

### 检查清单

- [ ] MySQL服务已启动
- [ ] jingling_mall数据库已创建
- [ ] member表已创建
- [ ] application.yml配置正确
- [ ] 后端服务已启动（9090端口）
- [ ] 前端服务已启动（5173端口）
- [ ] 没有防火墙阻止
- [ ] 浏览器控制台没有错误

### 查看日志

**后端日志：**
查看运行 `mvn spring-boot:run` 的命令行窗口

**前端日志：**
浏览器按F12，查看Console标签

**数据库日志：**
```sql
-- 查看是否有用户数据
USE jingling_mall;
SELECT * FROM member;
```

---

## 📞 需要帮助？

如果遇到问题，请提供：

1. 具体的错误信息（完整的错误堆栈）
2. 后端启动日志
3. 浏览器控制台截图
4. 数据库连接测试结果

---

## ✅ 成功标志

当你看到：

1. ✅ 后端启动无报错
2. ✅ 前端启动显示地址
3. ✅ 诊断工具所有测试通过
4. ✅ 能够成功注册新用户
5. ✅ 能够成功登录

恭喜！系统已经成功运行！ 🎉

