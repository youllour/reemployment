<<<<<<< HEAD
# 就业服务平台系统使用说明
## 1. 系统环境安装与配置
### 1.1 Java环境配置
- 安装Java 17或更高版本
- 配置JAVA_HOME环境变量

### 1.2 MySQL数据库配置
- 安装MySQL 8.0或更高版本
- 启动MySQL服务

### 1.3 Maven配置
- 安装Maven 3.6.0或更高版本
- 配置MAVEN_HOME环境变量

### 1.4 项目配置
- 将项目导入IDE（如IntelliJ IDEA）

## 2. 数据库附加与初始化
### 2.1 创建数据库
- 启动MySQL服务

### 2.2 初始化数据库表结构和数据
- 使用Navicat Premium等类似的数据库处理软件，连接MySQL，创建employment数据库，使用软件打开压缩包中employment.sql，运行。

### 2.3 数据库表结构说明
系统包含以下主要表：
- job_seeker: 求职者表
- unit: 用人单位表
- unit_staff: 用人单位员工表
- job_position: 职位表
- resume: 简历表
- hire_record: 录用记录表
- bill: 账单表
- publish: 发布记录表
- admin: 管理员表

## 3. 系统启动方法
### 3.1 使用IDE启动
- 在IDE中打开项目
- 运行 employment/src/main/java/com/employment/EmploymentApplication.java 中的main方法

### 3.2 访问系统
- 系统启动后，默认访问地址：http://localhost:8080
- 首页会自动跳转到登录页面

## 4. 系统用户账号与密码
每个括号为一组，引号包围的内容是账号和密码。

### 4.1 管理员账号
- ('admin1', 'password123')
- ('admin2', 'admin456')
- ('system_admin', 'syspass789')
- ('main_admin', 'mainpass')
- ('super_admin', 'superpass123')

### 4.2 测试求职者账号
- ('liu', 'seeker123')
- ('chen', 'seeker456')
- ('yang', 'seeker789')
- ('huang', 'seeker321')
- ('zhou', 'seeker654')
- ('wu', 'seeker987')
- ('cheng', 'seeker147')
- ('lin', 'seeker258')
- ('he', 'seeker369')
- ('gao', 'seeker741')

### 4.3 用人单位员工账号
- ('staff_zhang', 'password123')
- ('staff_lin', 'password456')
- ('staff_wang', 'password789')
- ('staff_chen', 'password321')
- ('staff_yang', 'password654')
- ('staff_zhou', 'password987')
- ('staff_wu', 'password147')
- ('staff_cheng', 'password258')
- ('staff_liu', 'password369')
- ('staff_he', 'password741')
=======
# reemployment
一个简单的再就业服务中心项目
>>>>>>> f60d89a005ea96a653f03b84f8c3fba08d3bd1c3
