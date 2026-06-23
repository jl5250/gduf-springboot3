<div align="center">

# 🏫 GDUF SmartAdmin Backend

### ✨ 广东金融学院成绩管理系统后端服务 ✨

<br>

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.4-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-7.0-DC382D?style=for-the-badge&logo=redis&logoColor=white)
![MyBatis-Plus](https://img.shields.io/badge/MyBatis_Plus-3.5.12-0099E5?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

<br>

📖 **成绩数据管理** · 📊 **班级专业维护** · 🔐 **权限角色管控** · 📈 **操作日志审计**

---

⚠️ **免责声明：本项目仅供个人学习交流使用，严禁用于商业用途！** ⚠️

使用本项目产生的一切后果由使用者自行承担，与开发者无关。

---

</div>

## 功能特性

- **成绩导出记录管理**：记录成绩导出历史，支持分页查询、批量删除
- **班级专业信息维护**：管理班级和专业信息，支持批量导入（去重）、年级排序
- **权限角色管控**：基于 Sa-Token 的 RBAC 权限体系，支持菜单/按钮级权限
- **部门员工管理**：组织架构树、员工账号管理、角色分配
- **操作日志审计**：记录所有关键操作，支持按模块/人员/时间检索
- **数据字典**：支持自定义字典项，灵活配置业务枚举
- **文件管理**：支持本地存储和云存储（OSS），文件上传/下载
- **定时任务**：内置分布式定时任务框架，支持动态配置
- **代码生成器**：基于 MyBatis-Plus 的代码生成，快速生成 CRUD

## 技术栈

### 核心框架
- **Java 17** - 运行环境
- **Spring Boot 3.5.4** - 应用框架
- **Sa-Token** 1.40+ - 权限认证框架（JWT 模式）
- **MyBatis-Plus** 3.5.12 - ORM 框架
- **P6Spy** 3.9.1 - SQL 日志打印

### 数据存储
- **MySQL 8.0** - 主数据库
- **Redis** - 缓存（Lettuce 客户端）
- **Druid** 1.2.25 - 数据库连接池 + 监控

### API 文档
- **SpringDoc OpenAPI** 2.8.9 - API 文档生成
- **Knife4j** 4.6.0 - Swagger 增强 UI

### 工具库
- **FastJSON** 2.0.57 - JSON 序列化
- **Hutool** - Java 工具集
- **MapStruct** - 对象映射
- **Lombok** - 代码简化

## 项目结构

```
gduf-springboot3/
├── sa-admin/                         # 管理后台模块
│   └── src/main/java/net/lab1024/sa/admin/
│       ├── AdminApplication.java      # 应用启动入口
│       ├── config/                    # 项目配置（MVC、AOP、跨域等）
│       ├── interceptor/               # 请求拦截器（AdminInterceptor）
│       ├── module/
│       │   ├── business/              # 业务模块
│       │   │   ├── category/          # 分类管理（Controller/Service/Dao/Entity）
│       │   │   ├── goods/             # 商品管理
│       │   │   ├── major/             # ✅ 班级专业管理（GDUF 定制）
│       │   │   ├── score/             # ✅ 成绩导出记录（GDUF 定制）
│       │   │   └── oa/                # OA 模块（公告/发票/企业/银行）
│       │   └── system/                # 系统管理模块
│       │       ├── department/        # 部门管理
│       │       ├── employee/          # 员工管理
│       │       ├── login/             # 登录认证
│       │       ├── menu/              # 菜单管理
│       │       ├── role/              # 角色权限
│       │       ├── position/          # 岗位管理
│       │       └── support/           # 系统支持（配置/缓存/字典/日志等）
│       └── util/                      # 管理端工具类
├── sa-base/                           # 公共基础模块
│   └── src/main/java/net/lab1024/sa/base/
│       ├── common/                    # 通用组件（响应DTO、异常、常量等）
│       ├── config/                    # 全局配置（数据源、缓存、序列化等）
│       ├── handler/                   # 全局异常处理器
│       └── module/support/            # 支持模块（文件/字典/配置/验证码/定时任务等）
├── 数据库SQL脚本/                      # 数据库初始化脚本
│   └── mysql/
│       └── smart_admin_v3.sql         # 完整建表 + 初始数据 SQL
├── pom.xml                            # 项目构建配置（Maven）
└── .gitignore
```

## 安装部署

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+

### 安装步骤

```bash
# 1. 克隆项目
git clone <repository-url>
cd gduf-springboot3

# 2. 导入数据库
mysql -u root -p < 数据库SQL脚本/mysql/smart_admin_v3.sql

# 3. 配置环境
# 编辑 sa-base/src/main/resources/[dev|prod]/sa-base.yaml
# - MySQL 连接信息（url/username/password）
# - Redis 连接信息（host/port/password）
# - 文件上传路径

# 4. 打包
mvn clean package -DskipTests

# 5. 运行
java -jar sa-admin/target/sa-admin-prod-3.0.0.jar --spring.profiles.active=dev
```

### 运行命令

```bash
# 开发模式（IDE 中直接运行 AdminApplication.java）

# Maven 打包（跳过测试）
mvn clean package -DskipTests

# 指定 profile 运行
java -jar sa-admin/target/sa-admin-prod-3.0.0.jar --spring.profiles.active=prod

# 后台运行（Linux）
nohup java -jar sa-admin/target/sa-admin-prod-3.0.0.jar \
  --spring.profiles.active=prod \
  > /dev/null 2>&1 &
```

## API 文档

### 基础信息

- **Base URL**: `http://localhost:1024`
- **Content-Type**: `application/json`
- **认证方式**: Bearer Token（通过登录接口获取）

### 接口列表

#### 1. 用户登录

```http
POST /login
Content-Type: application/json

{
  "loginName": "admin",
  "password": "123456",
  "captchaId": "uuid-xxx",
  "captchaCode": "a1b2"
}
```

**响应**:
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "token": "eyJhbGciOiJIUzUxMi...",
    "employee": {
      "employeeId": 1,
      "actualName": "管理员",
      "loginName": "admin"
    }
  }
}
```

#### 2. 获取验证码

```http
GET /login/getCaptcha
```

**响应**:
```json
{
  "code": 200,
  "data": {
    "captchaId": "uuid-xxx",
    "captchaBase64": "data:image/png;base64,..."
  }
}
```

#### 3. 班级专业分页查询

```http
POST /major/queryPage
Content-Type: application/json
Authorization: Bearer <token>

{
  "pageNo": 1,
  "pageSize": 20,
  "majorName": "",
  "grade": ""
}
```

**响应**:
```json
{
  "code": 200,
  "data": {
    "list": [
      {
        "majorId": 1,
        "majorName": "计算机科学与技术",
        "grade": "2022",
        "className": "计算机类一班"
      }
    ],
    "total": 50,
    "pageNo": 1,
    "pageSize": 20
  }
}
```

#### 4. 查询所有班级（含年级）

```http
GET /major/listAllWithGrade
Authorization: Bearer <token>
```

**响应**:
```json
{
  "code": 200,
  "data": [
    {
      "majorId": 1,
      "majorName": "计算机科学与技术",
      "grade": "2022",
      "className": "计算机类一班"
    }
  ]
}
```

#### 5. 批量新增班级（去重）

```http
POST /major/addBatch
Content-Type: application/json

[
  {
    "majorName": "软件工程",
    "grade": "2023",
    "className": "软件一班",
    "courseAttributes": ["必修", "选修"]
  }
]
```

#### 6. 内部批量新增（免鉴权，供爬虫调用）

```http
POST /major/internal/addBatch
Content-Type: application/json

[
  {
    "majorName": "软件工程",
    "grade": "2023",
    "className": "软件一班"
  }
]
```

#### 7. 成绩导出记录分页查询

```http
POST /score/queryPage
Content-Type: application/json
Authorization: Bearer <token>

{
  "pageNo": 1,
  "pageSize": 20,
  "majorId": 1,
  "startTime": "2024-01-01 00:00:00",
  "endTime": "2024-12-31 23:59:59"
}
```

#### 8. 添加成绩导出记录

```http
POST /score/add
Content-Type: application/json

{
  "majorId": 1,
  "majorName": "计算机科学与技术",
  "exportTime": "2024-01-15 10:30:00",
  "exportCount": 45
}
```

## 配置说明

### Profile 配置

项目支持多环境配置，通过 `--spring.profiles.active` 指定：

| Profile | 配置文件位置 | 适用场景 |
|---------|-------------|---------|
| `dev` | `src/main/resources/dev/` | 本地开发 |
| `test` | `src/main/resources/test/` | 测试环境 |
| `pre` | `src/main/resources/pre/` | 预发布 |
| `prod` | `src/main/resources/prod/` | 生产环境 |

### 核心配置项

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| `server.port` | 服务端口 | 1024 |
| `spring.datasource.url` | MySQL 连接地址 | jdbc:mysql://127.0.0.1:3306/smart_admin_v3 |
| `spring.datasource.username` | 数据库用户名 | root |
| `spring.datasource.password` | 数据库密码 | |
| `spring.data.redis.host` | Redis 地址 | 127.0.0.1 |
| `spring.data.redis.port` | Redis 端口 | 6379 |
| `spring.data.redis.password` | Redis 密码 | |
| `spring.data.redis.database` | Redis 数据库编号 | 1 |
| `sa-token.timeout` | Token 有效期（秒） | 2592000（30天） |
| `file.storage.mode` | 文件存储模式 | local |
| `file.storage.local.upload-path` | 本地文件上传路径 | /home/smart_admin_v3/upload/ |

## 架构设计

### 分层架构

```
Controller（控制层）→ Service（服务层）→ Dao（数据访问层）→ MySQL
                                ↕
                            Manager（缓存管理层）
```

### 核心设计特点

1. **统一响应格式**
   - 所有接口返回 `ResponseDTO<T>` 统一封装
   - 全局异常拦截器统一处理异常
   - 业务异常 `BusinessException` 自动转为友好提示

2. **权限控制**
   - 基于 Sa-Token 的 JWT 无状态认证
   - 注解式权限校验：`@SaCheckPermission("major:query")`
   - 免鉴权注解：`@NoNeedLogin`（供内部爬虫调用）

3. **多环境配置**
   - 通过 Maven Profile + Spring Profile 组合切换
   - 各环境配置隔离（数据库/Redis/日志等）

4. **数据权限**
   - 基于 MyBatis 插件的数据权限拦截
   - 支持部门级数据隔离
   - 超级管理员免校验

5. **SQL 审计**
   - P6Spy 拦截 SQL 执行日志
   - Druid 连接池监控面板
   - 操作日志记录关键变更

## 数据库

### 表结构概览

主要业务表（GDUF 定制）：

| 表名 | 说明 |
|------|------|
| `t_major` | 班级专业信息表 |
| `t_score` | 成绩导出记录表 |
| `t_employee` | 员工（用户）表 |
| `t_department` | 部门表 |
| `t_role` | 角色表 |
| `t_menu` | 菜单权限表 |

### 初始化

```bash
# 首次部署需导入
mysql -u root -p < 数据库SQL脚本/mysql/smart_admin_v3.sql
```

## 常见问题

### Q: 启动报数据库连接失败？

A: 检查以下配置：
1. MySQL 服务是否启动
2. `application.yaml` / `sa-base.yaml` 中的 `spring.datasource` 连接信息
3. 数据库 `smart_admin_v3` 是否已创建
4. 是否已执行初始化 SQL

### Q: 启动报 Redis 连接失败？

A: 检查以下配置：
1. Redis 服务是否启动
2. `sa-base.yaml` 中的 `spring.data.redis` 配置
3. Redis 密码是否正确

### Q: 登录提示"登录状态无效"？

A: 可能原因：
1. Token 已过期（默认 30 天）
2. 未正确传递 `Authorization` 请求头
3. Redis 中 Token 数据被清除

### Q: 如何切换环境？

A: 修改 `application.yaml` 中的 `spring.profiles.active` 或在启动时指定：
```bash
java -jar sa-admin.jar --spring.profiles.active=prod
```

## 许可证

MIT License

## 贡献

欢迎提交 Issue 和 Pull Request！

## 联系方式

如有问题，请通过以下方式联系：
- 提交 GitHub Issue
- 邮件联系：[your-email@example.com]
