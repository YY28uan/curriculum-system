# 课程培养方案查询系统
## 个人信息
_ **学号**：42411062
— **姓名**：袁媛

## 项目简介
基于Spring Boot和PostgreSQL实现的高校培养方案查询与跨校对比分析系统，整合西南财经大学和上海财经大学33个专业、约700门课程数据。

## 技术栈
- Spring Boot 3.2
- PostgreSQL 14
- Spring Data JPA
- Thymeleaf
- DeepSeek AI API

## 核心功能
- 必修课列表查询
- 课程信息查询
- 总学分要求查询
- 开课专业查询
- 关键词模糊搜索
- 跨校课程与学分对比
- 自然语言智能问答

## 快速开始

### 环境要求
- JDK 17+
- PostgreSQL 14+
- Maven 3.8+

### 运行步骤
```bash
# 1. 克隆项目
git clone https://github.com/YY28uan/curriculum-system.git

# 2. 创建数据库
CREATE DATABASE curriculum_db;

# 3. 修改数据库配置（application.properties）
spring.datasource.password=你的密码

# 4. 启动应用
mvn spring-boot:run