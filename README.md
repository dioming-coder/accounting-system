# 个人智能记账系统 (Personal Accounting System)

基于 Spring Boot + H2 的 Web 后端项目，支持完整的记账 CRUD 操作和收支统计。

## 功能特性
- ✅ 账单管理：增删改查（POST/GET）
- ✅ 收支统计：自动计算总支出/总收入/结余
- ✅ 月度报表：查询本月账单
- ✅ 数据持久：H2 内存数据库（开发中），即将迁移 MySQL

## 技术架构
- **Controller**：接收 HTTP 请求，返回 JSON
- **Service**：业务逻辑层，处理统计计算
- **Repository**：数据访问层，JPA 自动 CRUD
- **Entity**：Bill 实体类（金额/分类/类型/时间）

## 如何运行
1. 克隆项目：`git clone https://github.com/dioming-coder/accounting-system.git`
2. 运行：`mvn spring-boot:run`
3. 测试：访问 `http://localhost:8080/bills/list`

## API 接口列表
- `POST /bills/add?category=餐饮&amount=50&type=支出&remark=午饭` - 新增账单
- `GET /bills/list` - 查询所有账单
- `POST /bills/delete/{id}` - 删除指定账单
- `POST /bills/update/{id}?amount=60` - 修改账单
- `GET /bills/statistics` - 统计收支（总支出/总收入/结余）
- `GET /bills/thisMonth` - 查询本月账单

## 技术栈
- Java 21
- Spring Boot 3.x
- Spring Data JPA
- H2 Database（开发环境）
- Maven

## 作者
- 开发者：[dioming]