# AI LangChain4j Demo

基于 **Spring Boot 3** + **LangChain4j** 的企业级 AI 智能助手应用，集成阿里云通义千问大模型，实现失物招领、法律咨询、商品查询、RAG 知识库等多个智能化场景。

![失物招领欢迎界面](pic/img_3.png)

---

## 📋 目录

- [项目简介](#项目简介)
- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [核心功能](#核心功能)
- [界面展示](#界面展示)
- [快速开始](#快速开始)
- [API 接口文档](#api-接口文档)
- [配置说明](#配置说明)
- [测试指南](#测试指南)
- [常见问题](#常见问题)
- [学习资源](#学习资源)

---

##  项目简介

本项目是一个基于 LangChain4j 框架的 AI 应用演示项目，展示了如何将大语言模型（LLM）与企业级 Java 应用集成。项目包含多个实际应用场景：

- **失物招领系统**：多轮对话、意图识别、数据持久化
- **RAG 知识库**：文档检索增强生成、向量数据库
- **工具调用系统**：计算器、日期计算、商品查询
- **对话记忆管理**：MySQL 持久化、会话隔离
- **Prompt 工程**：模板化提示词、结构化输出

---

## 🛠️ 技术栈

### 基础框架
| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 17 | 编程语言 |
| Spring Boot | 3.5.3 | 应用框架 |
| Maven | 3.6+ | 构建工具 |

### AI & LLM 核心
| 技术 | 版本 | 说明 |
|------|------|------|
| LangChain4j | 1.13.0 | Java 版 LangChain 框架 |
| 阿里云通义千问 | qwen3.5-plus | 大语言模型 |
| text-embedding-v4 | - | 文本向量化模型 |
| All-MiniLM-L6-v2 | - | 本地嵌入模型 |

### LangChain4j 模块
- `langchain4j-community-dashscope-spring-boot-starter` - 阿里云集成
- `langchain4j-pinecone` - Pinecone 向量数据库
- `langchain4j-embeddings-all-minilm-l6-v2` - 本地嵌入模型
- `langchain4j-mcp` - Model Context Protocol
- `langchain4j-reactor` - 响应式编程（WebFlux）

### 数据持久化
| 技术 | 版本 | 说明 |
|------|------|------|
| MyBatis-Plus | 3.5.15 | ORM 框架 |
| MySQL | 8.0.12 | 关系型数据库 |
| Pinecone | - | 向量数据库 |

### 工具库
- **Hutool** 5.8.20 - Java 工具类库
- **Lombok** - 代码简化
- **Jsoup** 1.20.1 - HTML 解析器
- **Spring AOP** - 面向切面编程

### 深度学习引擎（DJL）
- `ai.djl.huggingface:tokenizers` 0.28.0 - Huggingface 分词器
- `ai.djl.pytorch:pytorch-native-cpu` 2.3.0 - PyTorch CPU 引擎 (macOS AMD64)

---

## 📁 项目结构

```
ai-langchain4j-demo/
├── pom.xml                          # Maven 依赖配置
├── README.md                        # 项目文档
│
├── src/main/
│   ├── java/com/byterun/ailangchain4jdemo/
│   │   ├── AiLangchain4jDemoApplication.java   # 启动类
│   │   │
│   │   ├── common/                               # 通用组件
│   │   │   ├── PageParam.java                    # 分页参数
│   │   │   └── R.java                            # 统一返回结果
│   │   │
│   │   ├── config/                               # 配置类
│   │   │   ├── ChatModelConfig.java              # 聊天模型配置
│   │   │   ├── MyMetaObjectHandler.java          # MyBatis 元对象处理器
│   │   │   └── RagConfig.java                    # RAG 配置（向量库、检索器）
│   │   │
│   │   ├── mapper/                               # 全局 Mapper
│   │   │   └── MemoryMessageMapper.java          # 记忆消息 Mapper
│   │   │
│   │   ├── model/                                # 全局数据模型
│   │   │   └── MemoryMessage.java                # 记忆消息实体
│   │   │
│   │   ├── part1/                                # Part 1: LangChain4j 基础示例
│   │   │   ├── datatype/                         # 数据类型示例
│   │   │   │   ├── DefaultPromptAssistant.java   # 默认 Prompt 助手
│   │   │   │   └── UserDataType.java             # 用户数据类型
│   │   │   │
│   │   │   ├── memory/                           # 记忆管理示例
│   │   │   │   ├── MemoryAssistant.java          # 记忆助手接口
│   │   │   │   ├── MemoryAssistant2.java         # 记忆助手接口 2
│   │   │   │   ├── MemoryAssistantProvider.java  # 记忆提供者
│   │   │   │   ├── MemoryChatConfig.java         # 记忆配置
│   │   │   │   ├── MySqlChatMemoryStore.java     # MySQL 记忆存储 ⭐
│   │   │   │   └── MySqlMemoryAssistantProvider.java # MySQL 记忆提供者
│   │   │   │
│   │   │   ├── prompt/                           # Prompt 工程
│   │   │   │   ├── MemoryPromptAssistant.java    # 记忆增强 Prompt
│   │   │   │   └── MySqlAssistantPromptProvider.java # MySQL Prompt 提供者
│   │   │   │
│   │   │   ├── rag/                              # RAG 示例
│   │   │   │   ├── MyAnswerSplit.java            # 自定义答案分割器
│   │   │   │   └── PineconeProperties.java       # Pinecone 配置属性
│   │   │   │
│   │   │   └── tools/                            # 工具调用示例
│   │   │       ├── CalculatorTools.java          # 计算器工具
│   │   │       └── ToolsAssistant.java           # 工具助手
│   │   │
│   │   └── part2/                                # Part 2: 实际应用场景
│   │       │
│   │       ├── lostsystem/                       # 失物招领系统 ⭐核心模块
│   │       │   ├── LostController.java           # REST API 控制器
│   │       │   ├── aop/                          # 切面处理
│   │       │   │   ├── ChatFlow.java             # 聊天流程注解
│   │       │   │   └── ChatFlowAop.java          # 聊天流程切面
│   │       │   ├── assistant/                    # AI 助手接口
│   │       │   │   ├── LostIntentionAiAssistant.java  # 意图识别助手
│   │       │   │   ├── LostRegAiAssistant.java      # 失物登记助手
│   │       │   │   └── LostPropertyAssistant.java   # 失物查询助手
│   │       │   ├── bean/                         # 数据传输对象
│   │       │   │   └── ChatHistory.java          # 聊天历史 Bean
│   │       │   ├── config/                       # 模块配置
│   │       │   │   ├── ChatConfig.java           # 聊天配置
│   │       │   │   └── ChatMemoryConfig.java     # 记忆配置
│   │       │   ├── mapper/                       # 数据访问层
│   │       │   │   ├── LostPropertyMapper.java   # 失物信息 Mapper
│   │       │   │   ├── LostRegMapper.java        # 失物登记 Mapper
│   │       │   │   └── LostRegChatHistoryMapper.java # 聊天历史 Mapper
│   │       │   ├── model/                        # 实体类
│   │       │   │   ├── BaseModel.java            # 基础模型
│   │       │   │   ├── LostProperty.java         # 失物信息实体
│   │       │   │   ├── LostReg.java              # 失物登记实体
│   │       │   │   └── LostRegChatHistory.java   # 聊天历史实体
│   │       │   ├── output/                       # AI 输出模型
│   │       │   │   ├── IntentionOutput.java      # 意图识别输出
│   │       │   │   ├── LostPropertyOutput.java   # 失物查询输出
│   │       │   │   └── LostRegOutput.java        # 失物登记输出
│   │       │   ├── service/                      # 服务层
│   │       │   │   ├── AiChatService.java        # AI 聊天服务 ⭐
│   │       │   │   ├── LostChatMemoryService.java   # 聊天记忆服务
│   │       │   │   └── LostChatPropertyService.java # 失物查询服务
│   │       │   └── tools/                        # AI 工具类
│   │       │       ├── LostPropertyTools.java    # 失物查询工具
│   │       │       ├── LostRegChatHistoryTools.java # 聊天历史工具
│   │       │       ├── LostRegTools.java         # 失物登记工具
│   │       │       └── QueryLostItemTools.java   # 查询失物工具
│   │       │
│   │       ├── legal/                            # 法律问答系统
│   │       │   ├── LegalByPromptAssistant.java   # 法律问答助手
│   │       │   └── LegalParam.java               # 法律参数
│   │       │
│   │       ├── product/                          # 商品查询系统
│   │       │   ├── ProductByToolsAssistant.java  # 商品查询助手
│   │       │   ├── ProductInfo.java              # 商品信息
│   │       │   └── ProductTools.java             # 商品工具
│   │       │
│   │       └── taobao/                           # 淘宝客服示例
│   │           ├── EmsDateCalculatorTools.java   # EMS 日期计算工具
│   │           └── TaobaoAssistant.java          # 淘宝客服助手
│   │
│   └── resources/
│       ├── static/
│       │   └── index.html                        # 前端静态页面
│       ├── application.yml                       # 应用配置
│       ├── intention-prompt.txt                  # 意图识别提示词
│       ├── lostreg-prompt.txt                    # 失物登记提示词
│       ├── lostproperty-prompt.txt               # 失物查询提示词
│       ├── lostproperty-query-prompt.txt         # 失物查询（带 RAG）提示词
│       ├── part1-prompt.txt                      # Part1 提示词模板
│       ├── part1-prompt2.txt                     # Part1 提示词模板 2
│       ├── rag-chinese-answer.md                 # RAG 中文问答示例文档
│       └── rag-taobao.md                         # RAG 淘宝客服示例文档
│
└── src/test/java/com/byterun/ailangchain4jdemo/  # 单元测试
    ├── DatatypePromptTests.java                  # 数据类型测试
    ├── LegalPromptTests.java                     # 法律问答测试
    ├── MemoryTests.java                          # 记忆管理测试
    ├── McpTests.java                             # MCP 测试
    ├── PromptTests.java                          # Prompt 工程测试
    ├── RagTests.java                             # RAG 测试
    └── ToolsTests.java                           # 工具调用测试
```

---

## ✨ 核心功能

### 1. 失物招领系统 (Lost System) ⭐

#### 功能特性
- ✅ **智能意图识别**：自动判断用户是丢失登记、找到失物登记还是失物查询
- ✅ **多轮对话登记**：支持渐进式信息收集，引导用户完善失物信息
- ✅ **会话记忆管理**：基于 session 的对话历史管理，支持上下文理解
- ✅ **流式响应**：SSE (Server-Sent Events) 实时推送 AI 回复
- ✅ **数据持久化**：自动将登记的失物信息保存到数据库
- ✅ **AOP 切面拦截**：统一处理聊天流程，记录对话日志
- ✅ **工具调用**：AI 自主调用数据库查询和登记工具
- ✅ **RAG 增强检索**：基于向量相似度匹配拾取记录

#### 工作流程
```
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
    │   RAG 向量检索 + 数据库查询
    │       │
    │       ▼
    │   返回匹配结果
    │
    └── case 4: 其他
            │
            ▼
        提示仅支持失物招领相关功能
```

### 2. RAG (检索增强生成) 系统

#### 功能特性
- ✅ **文档加载**：支持从 classpath 加载文档
- ✅ **智能分割**：
  - `DocumentByParagraphSplitter` - 按段落分割
  - `DocumentByLineSplitter` - 按行分割
  - `MyAnswerSplit` - 自定义答案分割（按"答案："关键字）
- ✅ **向量化存储**：
  - **Pinecone** - 云端向量数据库（生产环境）
  - `InMemoryEmbeddingStore` - 内存存储（测试环境）
- ✅ **语义检索**：基于向量相似度搜索相关文档片段（minScore=0.5）
- ✅ **双嵌入模型**：
  - 阿里云 `text-embedding-v4` - 云端向量化
  - `All-MiniLM-L6-v2` - 本地向量化

#### RAG 工作流程
```
文档加载
    │
    ▼
文档分割 (按段落/行/自定义)
    │
    ▼
文本向量化 (Embedding Model)
    │
    ▼
存储到向量数据库 (Pinecone / InMemory)
    │
    ▼
用户提问
    │
    ▼
问题向量化
    │
    ▼
相似度检索 (Top-K, minScore=0.5)
    │
    ▼
检索结果 + 问题 → LLM
    │
    ▼
生成带引用的回答
```

### 3. 工具调用系统 (Tools)

#### 内置工具
| 工具 | 功能 | 示例 |
|------|------|------|
| `CalculatorTools.sum()` | 计算两数之和 | "123 加 456 等于多少" |
| `EmsDateCalculatorTools.date()` | 计算工作日日期 | "3 天后是哪天" |
| `LostRegTools` | 失物登记 | AI 自动调用保存失物信息 |
| `LostPropertyTools` | 失物查询 | AI 自动查询匹配物品 |

#### 工具调用机制
```java
@Tool(name = "sum", value = "计算两个数字的和")
double sum(@ToolMemoryId String memoryId,
           @P(value = "加数1", required = true) double a,
           @P(value = "加数2", required = true) double b) {
    return a + b;
}
```

### 4. 对话记忆系统 (Memory)

#### 记忆存储方案
- **MySQL 持久化**：`MySqlChatMemoryStore` 实现 `ChatMemoryStore` 接口
- **会话隔离**：通过 `@MemoryId` 区分不同用户的对话历史
- **序列化存储**：使用 `ChatMessageSerializer/Deserializer` 进行 JSON 序列化

#### 记忆管理 API
```java
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
           chatModel = "myQwenChatModel",
           chatMemoryProvider = "mysqlMemoryProvider")
public interface MemoryAssistant {
    String chat(@MemoryId String userId, @UserMessage String message);
}
```

### 5. 法律问答系统 (Legal)

- 专用 Prompt 模板 (`legal-prompt.txt`)
- 参数化查询 (`LegalParam`)
- 结构化输出法律建议

### 6. 商品查询系统 (Product)

- 工具调用商品查询
- 产品信息管理 (`ProductInfo`)
- 智能匹配推荐

---

## 🖼️ 界面展示

### 1. 欢迎界面
系统主界面提供三个核心功能入口：

![失物招领欢迎界面](pic/img_3.png)

- **登记失物**：丢失物品后进行登记
- **登记拾获**：捡到物品后进行登记  
- **查询物品**：查询失物或拾获物品信息

### 2. 智能对话登记
通过多轮对话引导用户完善失物信息：

![失物登记对话流程](pic/img.png)

**对话示例**：
1. 用户：`我丢失了物品，需要登记，我就丢了一部手机iphone18,金色的`
2. AI：请提供姓名、手机号码及丢失地点等详细信息
3. 用户：`在教学楼丢的，我是张三，手机号是1563332235`
4. AI：登记成功，显示完整的失物信息
5. 用户：`我丢失的物品找到了吗`
6. AI：返回高度匹配的拾取记录及联系方式

### 3. 对话历史管理
自动记录所有对话历史，支持查看和管理：

![对话历史面板](pic/img_1.png)

- 实时保存每轮对话记录
- 支持按时间排序查看
- 可删除单条或全部历史记录

### 4. 我的登记
查看所有已登记的失物和拾获物品：

![我的登记列表](pic/img_2.png)

**登记卡片信息**：
- 物品名称及详细描述
- 登记时间
- 登记人信息
- 状态标签（待认领）
- 拾取地点

---

## 🚀 快速开始

### 前置要求
- **JDK** 17+
- **Maven** 3.6+
- **MySQL** 8.0+
- **(可选) Pinecone API Key** - 用于 RAG 功能

### 安装步骤

#### 1. 克隆项目
```bash
git clone <repository-url>
cd ai-langchain4j-demo
```

#### 2. 创建数据库
```sql
CREATE DATABASE `ai-langchain4j-demo` 
  CHARACTER SET utf8mb4 
  COLLATE utf8mb4_unicode_ci;
```

#### 3. 修改配置文件
编辑 `src/main/resources/application.yml`：

```yaml
# MySQL 数据库配置
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/ai-langchain4j-demo?...
    username: your_username
    password: your_password

# 阿里云通义千问配置
langchain4j:
  community:
    dashscope:
      chat-model:
        model-name: qwen3.5-plus
        api-key: your-dashscope-api-key
      embedding-model:
        model-name: text-embedding-v4
        api-key: your-dashscope-api-key

# Pinecone 向量数据库（可选）
pinecone:
  api-key: your-pinecone-api-key
  cloud: AWS
  region: us-east-1
  name-space: lost-space
  index: my-lost-index
```

#### 4. 构建项目
```bash
mvn clean install
```

#### 5. 运行应用
```bash
mvn spring-boot:run
```

#### 6. 访问服务
```
http://localhost:8081/api
```

---

## 📡 API 接口文档

### 失物招领接口

#### 1. 普通对话
```http
GET /api/lost/chat?userId={userId}&message={message}
```

#### 2. 流式对话 (SSE)
```http
GET /api/lost/chatStream?userId={userId}&message={message}
```
**Content-Type**: `text/event-stream;charset=utf-8`

#### 3. 获取聊天历史
```http
GET /api/lost/getChatHistory?sessionId={sessionId}&pageIndex=1&pageSize=10
```

#### 4. 清除聊天历史
```http
DELETE /api/lost/clearChatHistory?sessionId={sessionId}&historyId={historyId}
```
- `historyId` 可选，不传则清除该 session 所有历史

#### 5. 获取失物列表
```http
GET /api/lost/getLostPropertyPagelist?sessionId={sessionId}&pageIndex=1&pageSize=10
```

#### 6. RAG 索引构建
```http
GET /api/lost/embeddingIndex
```
将数据库中的失物信息向量化并存储到 Pinecone

#### 7. RAG 向量检索
```http
GET /api/lost/embeddingQuery?message={message}
```
返回相似度 > 0.7 的 Top-2 匹配结果

---

## ⚙️ 配置说明

### 环境变量配置

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| `server.port` | 服务端口 | `8081` |
| `server.servlet.context-path` | 上下文路径 | `/api` |
| `spring.datasource.url` | MySQL 连接地址 | `jdbc:mysql://127.0.0.1:3306/ai-langchain4j-demo` |
| `langchain4j.community.dashscope.chat-model.model-name` | 聊天模型 | `qwen3.5-plus` |
| `langchain4j.community.dashscope.chat-model.api-key` | 通义千问 API Key | **必填** |
| `langchain4j.community.dashscope.embedding-model.model-name` | 嵌入模型 | `text-embedding-v4` |
| `pinecone.api-key` | Pinecone API Key | **必填** (使用 RAG 时) |
| `pinecone.index` | Pinecone 索引名称 | `my-lost-index` |
| `pinecone.name-space` | Pinecone 命名空间 | `lost-space` |

### MyBatis-Plus 配置
```yaml
mybatis-plus:
  configuration:
    map-underscore-to-camel-case: true  # 下划线转驼峰
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # SQL 日志
  global-config:
    db-config:
      id-type: auto  # 主键自增
```

---

## 🧪 测试指南

### 运行所有测试
```bash
mvn test
```

### 运行特定测试类
```bash
# RAG 测试
mvn test -Dtest=RagTests

# 记忆管理测试
mvn test -Dtest=MemoryTests

# 工具调用测试
mvn test -Dtest=ToolsTests

# Prompt 工程测试
mvn test -Dtest=PromptTests

# 法律问答测试
mvn test -Dtest=LegalPromptTests

# 数据类型测试
mvn test -Dtest=DatatypePromptTests

# MCP 测试
mvn test -Dtest=McpTests
```

### 测试类说明
| 测试类 | 测试内容 |
|--------|----------|
| `RagTests.java` | RAG 文档分割、向量化、相似度检索、淘宝客服示例 |
| `MemoryTests.java` | 对话记忆管理、MySQL 持久化 |
| `ToolsTests.java` | 工具调用、计算器工具 |
| `PromptTests.java` | Prompt 工程、模板化提示词 |
| `DatatypePromptTests.java` | 数据类型处理、结构化输出 |
| `LegalPromptTests.java` | 法律问答、专业领域 Prompt |
| `McpTests.java` | Model Context Protocol 集成 |

---

## 🔧 常见问题

### 1. Jackson 反序列化错误
**问题**：`UnrecognizedPropertyException: Unrecognized field "sessionId"`

**解决**：在输出类上添加 `@JsonIgnoreProperties(ignoreUnknown = true)`
```java
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class IntentionOutput {
    private Integer intention;
    private String output;
}
```

### 2. DJL 原生库加载失败 (macOS)
**问题**：`Failed to load Huggingface native library` on macOS

**解决**：添加 macOS AMD64 专用依赖
```xml
<dependency>
    <groupId>ai.djl.huggingface</groupId>
    <artifactId>tokenizers</artifactId>
    <version>0.28.0</version>
</dependency>
<dependency>
    <groupId>ai.djl.pytorch</groupId>
    <artifactId>pytorch-native-cpu</artifactId>
    <version>2.3.0</version>
    <classifier>osx-x86_64</classifier>
</dependency>
```

### 3. Pinecone Protobuf 缺失
**问题**：`NoClassDefFoundError: com/google/protobuf/GeneratedMessageV3`

**解决**：添加 Protobuf 依赖
```xml
<dependency>
    <groupId>com.google.protobuf</groupId>
    <artifactId>protobuf-java</artifactId>
    <version>3.25.5</version>
</dependency>
```

### 4. EmbeddingStoreIngestor 分割无效
**问题**：配置的 `DocumentSplitter` 没有生效

**解决**：检查 `ingest()` 方法调用方式
```java
// ❌ 错误：重复传入 embeddingStore
EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
    .documentSplitter(splitter)
    .embeddingStore(store)
    .build();
ingestor.ingest(document, store); // 错误！

// ✅ 正确：只传入 document
ingestor.ingest(document);
```

### 5. 流式对话泄露内部标记
**问题**：使用推理模型时，流式响应包含 `<thought>` 等内部标记

**解决**：流式对话避免使用推理模型（如 `qwq-32b`），改用对话模型（如 `qwen3.5-plus`）
```yaml
langchain4j:
  community:
    dashscope:
      streaming-chat-model:
        model-name: qwen3.5-plus  # ✅ 使用对话模型
        # model-name: qwq-32b     # ❌ 避免推理模型
```

### 6. SSE 流式响应中文乱码
**问题**：前端接收到的中文显示为乱码

**解决**：设置正确的 MediaType
```java
@GetMapping(value = "/chatStream", 
            produces = MediaType.TEXT_EVENT_STREAM_VALUE + ";charset=UTF-8")
public Flux<String> chatStream(String userId, String message) {
    return assistant.chatStream(userId, message);
}
```

### 7. LangChain4j 工具名称匹配失败
**问题**：AI 无法正确调用工具

**解决**：工具名称必须使用纯英文，避免中文命名
```java
@Tool("查询失物登记历史") // ❌ 不要这样
@Tool("Query lost registration history") // ✅ 使用英文
public String queryHistory(String userId) { ... }
```

---

## 📚 学习资源

### 官方文档
- [LangChain4j 官方文档](https://docs.langchain4j.dev/)
- [阿里云通义千问](https://help.aliyun.com/zh/dashscope/)
- [Pinecone 文档](https://docs.pinecone.io/)
- [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
- [MyBatis-Plus 官方文档](https://baomidou.com/)

### 相关技术
- [React 官方文档](https://react.dev/) - 前端框架
- [Server-Sent Events (SSE)](https://developer.mozilla.org/zh-CN/docs/Web/API/Server-sent_events)
- [向量数据库原理](https://www.pinecone.io/learn/vector-database/)

---

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

### 贡献步骤
1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 打开 Pull Request

---

## 📄 许可证

本项目采用 MIT 许可证。

---

## 📞 联系方式

如有问题或建议，欢迎通过以下方式联系：

- 提交 Issue
- 发送邮件至项目维护者

---

**⭐ 如果这个项目对您有帮助，请给个 Star 支持一下！**
