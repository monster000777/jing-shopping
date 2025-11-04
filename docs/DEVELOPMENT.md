# 开发指南

## 开发环境设置

### 后端开发环境

1. **安装JDK**
   - 下载并安装 JDK 8 或更高版本
   - 配置 JAVA_HOME 环境变量

2. **安装Maven**
   - 下载并安装 Maven 3.6+
   - 配置 MAVEN_HOME 环境变量

3. **安装MySQL**
   - 安装 MySQL 5.7+ 或 8.0+
   - 创建数据库

4. **IDE推荐**
   - IntelliJ IDEA (推荐)
   - Eclipse
   - VS Code + Java Extension Pack

### 前端开发环境

1. **安装Node.js**
   - 下载并安装 Node.js 16+
   - npm 会随 Node.js 一起安装

2. **IDE推荐**
   - VS Code (推荐)
   - WebStorm

---

## 项目导入

### 导入后端项目

**IntelliJ IDEA:**
1. File -> Open
2. 选择 `backend/mall-core/pom.xml`
3. 选择 "Open as Project"
4. 等待Maven下载依赖

**VS Code:**
1. 安装 Java Extension Pack
2. File -> Open Folder
3. 选择 `backend/mall-core`

### 导入前端项目

**VS Code:**
1. File -> Open Folder
2. 选择 `frontend`
3. 打开终端运行 `npm install`

---

## 代码规范

### 后端代码规范

#### 命名规范

- **类名**: PascalCase (如: `MemberService`)
- **方法名**: camelCase (如: `getUserById`)
- **常量**: UPPER_SNAKE_CASE (如: `MAX_SIZE`)
- **包名**: 全小写 (如: `com.jingling.mall.core`)

#### 注释规范

```java
/**
 * 获取会员信息
 * 
 * @param id 会员ID
 * @return 会员对象
 */
public Member getMemberById(Long id) {
    // 实现代码
}
```

#### 代码结构

```
src/main/java/com/jingling/mall/core/
├── 模块名/
│   ├── Entity.java          // 实体类
│   ├── Mapper.java          // 数据访问层
│   ├── Service.java         // 服务接口
│   ├── ServiceImpl.java     // 服务实现
│   └── Controller.java      // 控制器
```

### 前端代码规范

#### 命名规范

- **组件名**: PascalCase (如: `UserList.vue`)
- **变量/函数**: camelCase (如: `getUserList`)
- **常量**: UPPER_SNAKE_CASE (如: `API_BASE_URL`)

#### Vue组件结构

```vue
<template>
  <!-- 模板 -->
</template>

<script setup lang="ts">
// 导入
import { ref } from 'vue'

// 类型定义
interface User {
  id: number
  name: string
}

// 响应式数据
const users = ref<User[]>([])

// 方法
const fetchUsers = async () => {
  // 实现
}

// 生命周期
onMounted(() => {
  fetchUsers()
})
</script>

<style scoped>
/* 样式 */
</style>
```

---

## 数据库开发

### 表设计规范

1. **表名**: 小写，下划线分隔 (如: `member`, `order_item`)
2. **主键**: 使用 `id`，BIGINT类型，自增
3. **时间字段**: 
   - `created_at` - 创建时间
   - `updated_at` - 更新时间
4. **软删除**: 使用 `deleted` 字段（0-未删除，1-已删除）
5. **状态字段**: 使用 `status` 字段

### 字段规范

```sql
CREATE TABLE `member` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='会员表';
```

---

## API开发

### 后端Controller开发

```java
@RestController
@RequestMapping("/api/members")
public class MemberController {
    
    @Autowired
    private MemberService memberService;
    
    /**
     * 获取会员列表
     */
    @GetMapping("")
    public Map<String, Object> list(
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 业务逻辑
            result.put("success", true);
            result.put("data", data);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }
}
```

### 前端Service开发

```typescript
// services/member.ts
import api from './api'

export interface Member {
  id: number
  username: string
  nickname: string
}

export const getMemberList = async (page: number, size: number) => {
  const response: any = await api.get('/members', {
    params: { page, size }
  })
  return response
}

export const getMemberById = async (id: number) => {
  const response: any = await api.get(`/members/${id}`)
  return response
}
```

---

## 测试

### 后端测试

```java
@SpringBootTest
public class MemberServiceTest {
    
    @Autowired
    private MemberService memberService;
    
    @Test
    public void testGetMemberById() {
        Member member = memberService.getById(1L);
        assertNotNull(member);
        assertEquals("testuser", member.getUsername());
    }
}
```

### 前端测试

使用浏览器开发者工具：
1. 打开 F12
2. 切换到 Network 标签
3. 测试功能，观察网络请求
4. 检查 Console 标签的错误

---

## 调试技巧

### 后端调试

1. **日志调试**
```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

private static final Logger logger = LoggerFactory.getLogger(MemberService.class);

logger.debug("Debug信息");
logger.info("Info信息");
logger.error("错误信息", exception);
```

2. **断点调试**
   - IntelliJ IDEA: 点击行号左侧设置断点
   - Debug模式运行程序

### 前端调试

1. **Console调试**
```typescript
console.log('变量值:', variable)
console.error('错误:', error)
console.table(arrayData)
```

2. **Vue Devtools**
   - 安装 Vue Devtools 浏览器插件
   - 查看组件状态和数据流

---

## Git工作流

### 分支策略

- `main` - 主分支，稳定版本
- `develop` - 开发分支
- `feature/xxx` - 功能分支
- `fix/xxx` - 修复分支

### 提交规范

```
<type>(<scope>): <subject>

<body>

<footer>
```

**Type类型:**
- `feat`: 新功能
- `fix`: 修复bug
- `docs`: 文档更新
- `style`: 代码格式调整
- `refactor`: 重构
- `test`: 测试
- `chore`: 构建/工具变动

**示例:**
```
feat(member): 添加会员积分功能

- 添加积分字段
- 实现积分增减接口
- 添加积分记录表

Closes #123
```

---

## 常见问题

### 后端常见问题

**Q: Maven依赖下载失败？**
A: 配置国内镜像源，修改 `~/.m2/settings.xml`

**Q: 数据库连接失败？**
A: 检查数据库配置和MySQL服务状态

**Q: 端口被占用？**
A: 修改 `application.yml` 中的端口号

### 前端常见问题

**Q: npm install 很慢？**
A: 使用淘宝镜像：`npm config set registry https://registry.npmmirror.com`

**Q: Vite启动失败？**
A: 删除 `node_modules` 和 `package-lock.json`，重新安装

**Q: 跨域问题？**
A: 检查 `vite.config.ts` 中的代理配置

---

## 性能优化建议

### 后端优化

1. **数据库优化**
   - 合理使用索引
   - 避免N+1查询
   - 使用连接池

2. **缓存策略**
   - Redis缓存热点数据
   - 本地缓存

3. **异步处理**
   - 使用 @Async 注解
   - 消息队列

### 前端优化

1. **组件优化**
   - 懒加载
   - 组件缓存
   - 虚拟滚动

2. **资源优化**
   - 图片压缩
   - 代码分割
   - CDN加速

3. **请求优化**
   - 请求合并
   - 防抖节流
   - 数据缓存

---

## 部署

### 后端部署

```bash
# 打包
mvn clean package

# 运行
java -jar target/mall-core-1.0.0.jar
```

### 前端部署

```bash
# 构建
npm run build

# 部署dist目录到Web服务器
```

---

## 参考资料

- [Spring Boot官方文档](https://spring.io/projects/spring-boot)
- [Vue 3官方文档](https://cn.vuejs.org/)
- [Element Plus文档](https://element-plus.org/)
- [MyBatis-Flex文档](https://mybatis-flex.com/)

