# 个性化培养方案生成系统 - 项目分析与运行计划

## 项目概述

这是一个前后端分离的毕设项目，用于生成个性化培养方案。项目使用Vue 2.x作为前端框架，Spring Boot作为后端框架，实现了课程管理、学生管理、导师管理和培养方案管理等功能。

## 项目结构分析

### 前端结构 (`pyfa_front`)

- **技术栈**：Vue 2.x, Element UI, Vue Router, Vuex, Axios
- **核心文件**：
  - `package.json`：前端依赖配置
  - `src/router/index.js`：路由配置
  - `src/views/demo.vue`：主页面
  - `src/views/`：各个功能页面

### 后端结构 (`pyfa_parent`)

- **技术栈**：Spring Boot 2.2.1, Spring Cloud, MyBatis-Plus, MySQL
- **模块划分**：
  - `common`：公共工具模块
  - `model`：数据模型模块
  - `service`：业务服务模块
    - `service-course`：课程服务
    - `service-program`：培养方案服务
    - `service-user`：用户服务

## 功能模块分析

1. **课程管理**：
   - 课程查询
   - 课程管理
   - 上传课程（Excel导入）
   - 选择课程

2. **学生管理**：
   - 学生信息管理

3. **导师管理**：
   - 导师信息管理

4. **培养方案管理**：
   - 培养方案管理

## 运行步骤分析

### 前端运行步骤
1. 安装依赖
2. 启动开发服务器

### 后端运行步骤
1. 配置数据库
2. 安装依赖
3. 启动各个服务

### 数据库配置
1. 创建数据库（MySQL 8，localhost:3306，root/123456）
2. 导入数据

## 任务分解与优先级

### [ ] 任务1：前端依赖安装与运行
- **优先级**：P0
- **Depends On**：None
- **Description**：
  - 安装前端项目依赖
  - 启动前端开发服务器
- **Success Criteria**：
  - 前端项目能够正常启动
  - 登录页面能够正常显示
- **Test Requirements**：
  - `programmatic` TR-1.1：执行 `npm install` 无错误
  - `programmatic` TR-1.2：执行 `npm run serve` 成功启动
  - `human-judgement` TR-1.3：浏览器访问前端页面能够正常显示

### [ ] 任务2：数据库配置
- **优先级**：P0
- **Depends On**：None
- **Description**：
  - 创建MySQL数据库
  - 配置数据库连接信息
- **Success Criteria**：
  - 数据库能够正常连接
  - 数据库表结构能够正常创建
- **Test Requirements**：
  - `programmatic` TR-2.1：MySQL服务运行正常
  - `programmatic` TR-2.2：数据库创建成功
  - `programmatic` TR-2.3：数据库连接配置正确

### [ ] 任务3：后端依赖安装与运行
- **优先级**：P0
- **Depends On**：任务2
- **Description**：
  - 安装后端项目依赖
  - 启动后端各个服务
- **Success Criteria**：
  - 后端服务能够正常启动
  - 服务之间能够正常通信
- **Test Requirements**：
  - `programmatic` TR-3.1：执行 `mvn install` 无错误
  - `programmatic` TR-3.2：各个服务能够正常启动
  - `programmatic` TR-3.3：服务注册到Nacos成功

### [ ] 任务4：前后端联调测试
- **优先级**：P1
- **Depends On**：任务1, 任务3
- **Description**：
  - 测试前后端接口通信
  - 测试各个功能模块
- **Success Criteria**：
  - 前后端能够正常通信
  - 各个功能模块能够正常使用
- **Test Requirements**：
  - `programmatic` TR-4.1：登录功能正常
  - `programmatic` TR-4.2：课程管理功能正常
  - `programmatic` TR-4.3：学生管理功能正常
  - `programmatic` TR-4.4：导师管理功能正常
  - `programmatic` TR-4.5：培养方案管理功能正常

### [ ] 任务5：项目文档生成
- **优先级**：P2
- **Depends On**：任务1, 任务2, 任务3, 任务4
- **Description**：
  - 生成项目介绍文档
  - 生成运行指南
- **Success Criteria**：
  - 项目介绍文档完整
  - 运行指南详细清晰
- **Test Requirements**：
  - `human-judgement` TR-5.1：文档内容完整准确
  - `human-judgement` TR-5.2：运行指南步骤清晰

## 风险与注意事项

1. **依赖版本问题**：项目使用的依赖版本可能较旧，需要注意兼容性
2. **数据库配置**：需要确保MySQL服务正常运行，并且数据库连接信息正确
3. **Nacos配置**：后端服务使用了Nacos作为服务注册中心，需要确保Nacos服务可用
4. **网络问题**：前后端通信可能受到网络环境影响

## 预期结果

通过完成以上任务，项目应该能够正常运行，并且所有功能模块能够正常使用。用户可以通过前端界面进行课程管理、学生管理、导师管理和培养方案管理等操作。