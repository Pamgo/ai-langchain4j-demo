# AI LangChain4j Demo

基于 Spring Boot 3 + LangChain4j 的 AI 智能助手应用，集成阿里云通义千问大模型，实现失物招领、法律咨询、商品查询等多个智能化场景。

## 📋 目录

- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [核心功能](#核心功能)
- [快速开始](#快速开始)
- [配置说明](#配置说明)
- [使用示例](#使用示例)
- [常见问题](#常见问题)

## 🛠️ 技术栈

### 基础框架
- **Java 17** - 编程语言
- **Spring Boot 3.5.3** - 应用框架
- **Maven** - 构建工具

### AI & LLM
- **LangChain4j 1.13.0** - Java 版 LangChain 框架
- **阿里云通义千问 (Qwen)** - 大语言模型
  - qwen-max (对话模型)
  - qwq-32b (流式对话模型)
  - text-embedding-v4 (嵌入模型)

### 数据持久化
- **MyBatis-Plus 3.5.15** - ORM 框架
- **MySQL 8.0** - 数据库

### 工具库
- **Hutool 5.8.20** - Java 工具类库
- **Lombok** - 代码简化
- **Spring AOP** - 面向切面编程
- **Spring WebFlux** - 响应式编程支持

## 📁 项目结构
ai-langchain4j-demo/
├── pom.xml                              # Maven 依赖配置
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/byterun/ailangchain4jdemo/
│       │       │
│       │       ├── common/              # 通用组件
│       │       │   ├── PageParam.java   # 分页参数
│       │       │   └── R.java           # 统一返回结果
│       │       │
│       │       ├── config/              # 配置类
│       │       ├── mapper/              # Mapper 接口
│       │       ├── model/               # 数据模型
│       │       │
│       │       ├── part1/               # Part 1: LangChain4j 基础示例
│       │       │   ├── datatype/        # 数据类型示例
│       │       │   ├── memory/          # 记忆管理示例
│       │       │   ├── prompt/          # Prompt 工程示例
│       │       │   │   ├── MemoryPromptAssistant.java
│       │       │   │   └── MySqlAssistantPromptProvider.java
│       │       │   └── tools/           # 工具调用示例
│       │       │
│       │       └── part2/               # Part 2: 实际应用场景
│       │           │
│       │           ├── lostsystem/      # 失物招领系统 ⭐核心模块
│       │           │   ├── LostController.java          # 控制器
│       │           │   ├── aop/                         # 切面处理
│       │           │   ├── assistant/                   # AI 助手接口
│       │           │   │   ├── LostIntentionAiAssistant.java  # 意图识别
│       │           │   │   ├── LostRegAiAssistant.java        # 失物登记
│       │           │   │   └── LostPropertyAssistant.java     # 失物查询
│       │           │   ├── bean/                        # 数据传输对象
│       │           │   ├── config/                      # 模块配置
│       │           │   ├── mapper/                      # 数据访问层
│       │           │   ├── model/                       # 实体类
│       │           │   ├── output/                      # AI 输出模型
│       │           │   ├── service/                     # 服务层
│       │           │   │   ├── AiChatService.java
│       │           │   │   └── LostChatMemoryService.java
│       │           │   └── tools/                       # AI 工具类
│       │           │       ├── LostRegChatHistoryTools.java  # 聊天历史查询
│       │           │       ├── LostRegTools.java             # 失物登记工具
│       │           │       └── LostPropertyTools.java        # 失物查询工具
│       │           │
│       │           ├── legal/            # 法律问答系统
│       │           │   ├── LegalByPromptAssistant.java
│       │           │   └── LegalParam.java
│       │           │
│       │           └── product/          # 商品查询系统
│       │               ├── ProductByToolsAssistant.java
│       │               ├── ProductInfo.java
│       │               └── ProductTools.java
│       │
│       └── resources/
│           ├── application.yml           # 应用配置文件
│           ├── intention-prompt.txt      # 意图识别 Prompt
│           ├── lostreg-prompt.txt        # 失物登记 Prompt
│           ├── lostproperty-prompt.txt   # 失物查询 Prompt
│           ├── part1-prompt.txt          # Part1 Prompt 模板
│           └── part1-prompt2.txt         # Part1 Prompt 模板2


## ✨ 核心功能

### 1. 失物招领系统 (Lost System)

#### 功能特性
- **智能意图识别**: 自动判断用户是丢失登记、找到失物登记还是失物查询
- **多轮对话登记**: 支持渐进式信息收集，引导用户完善失物信息
- **会话记忆管理**: 基于 session 的对话历史管理，支持上下文理解
- **流式响应**: SSE (Server-Sent Events) 实时推送 AI 回复
- **数据持久化**: 自动将登记的失物信息保存到数据库

#### 工作流程
用户输入
    │
    ▼
意图识别 (intention)
    │
    ├── case 1: 失物登记 (regLost)
    │       │
    │       ▼
    │   提取信息 (姓名、手机、物品名称、特征)
    │       │
    │       ▼
    │   查询历史记录
    │       │
    │       ▼
    │   完成登记并保存
    │
    ├── case 2: 找到失物登记 (findRegLostProperty)
    │       │
    │       ▼
    │   流式收集失物信息
    │       │
    │       ▼
    │   匹配已有记录
    │       │
    │       ▼
    │   更新数据库
    │
    ├── case 3: 失物查询
    │       │
    │       ▼
    │   查询匹配物品
    │       │
    │       ▼
    │   返回结果
    │
    └── case 4: 其他
            │
            ▼
        提示仅支持失物招领相关功能


