# AI LangChain4j Demo

基于 Spring Boot 3 + LangChain4j 的 AI 智能助手应用，集成阿里云通义千问大模型，实现失物招领、法律咨询、商品查询等多个智能化场景。

## 📋 目录

- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [核心功能](#核心功能)
- [界面展示](#界面展示)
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
  - langchain4j-community-dashscope-spring-boot-starter (阿里云集成)
  - langchain4j-pinecone (向量数据库支持)
  - langchain4j-embeddings-all-minilm-l6-v2 (本地嵌入模型)
  - langchain4j-mcp (Model Context Protocol)
  - langchain4j-reactor (响应式编程)
- **阿里云通义千问 (Qwen)** - 大语言模型
  - qwen-max (对话模型)
  - qwq-32b (流式对话模型)
  - text-embedding-v4 (嵌入模型)
- **DJL (Deep Java Library)** - 深度学习引擎
  - Huggingface Tokenizers (分词器)
  - PyTorch Native CPU (macOS AMD64)

### 数据持久化
- **MyBatis-Plus 3.5.15** - ORM 框架
  - mybatis-plus-spring-boot3-starter
  - mybatis-plus-jsqlparser (SQL 解析器)
- **MySQL 8.0.12** - 关系型数据库
- **Pinecone** - 向量数据库 (RAG 支持)
  - protobuf-java 3.25.5 (数据序列化)

### 工具库
- **Hutool 5.8.20** - Java 工具类库
- **Lombok** - 代码简化
- **Spring AOP** - 面向切面编程
- **Spring WebFlux** - 响应式编程支持
- **Jsoup 1.20.1** - HTML 解析器

## 📁 项目结构
```
ai-langchain4j-demo/
├── pom.xml
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/byterun/ailangchain4jdemo/
│       │       │
│       │       ├── common/                      # 通用组件
│       │       │   ├── PageParam.java           # 分页参数
│       │       │   └── R.java                   # 统一返回结果
│       │       │
│       │       ├── config/                      # 配置类
│       │       │   ├── ChatModelConfig.java     # 聊天模型配置
│       │       │   └── MyMetaObjectHandler.java # MyBatis 元对象处理器
│       │       ├── mapper/                      # Mapper 接口
│       │       ├── model/                       # 数据模型
│       │       │
│       │       ├── part1/                       # Part 1: LangChain4j 基础示例
│       │       │   ├── datatype/                # 数据类型示例
│       │       │   │   ├── DefaultPromptAssistant.java
│       │       │   │   └── UserDataType.java
│       │       │   ├── memory/                  # 记忆管理示例
│       │       │   │   ├── MemoryAssistant.java
│       │       │   │   ├── MemoryAssistant2.java
│       │       │   │   ├── MemoryAssistantProvider.java
│       │       │   │   ├── MemoryChatConfig.java
│       │       │   │   ├── MySqlChatMemoryStore.java      # MySQL 记忆存储
│       │       │   │   └── MySqlMemoryAssistantProvider.java
│       │       │   ├── prompt/                  # Prompt 工程示例
│       │       │   │   ├── MemoryPromptAssistant.java
│       │       │   │   └── MySqlAssistantPromptProvider.java
│       │       │   ├── rag/                     # RAG (检索增强生成) 示例
│       │       │   │   ├── EmbeddingStoreConfig.java      # 向量存储配置
│       │       │   │   ├── MyAnswerSplit.java             # 自定义答案分割
│       │       │   │   └── PineconeProperties.java        # Pinecone 配置属性
│       │       │   └── tools/                   # 工具调用示例
│       │       │       ├── CalculatorTools.java           # 计算器工具
│       │       │       └── ToolsAssistant.java            # 工具助手
│       │       │
│       │       └── part2/                       # Part 2: 实际应用场景
│       │           │
│       │           ├── lostsystem/              # 失物招领系统 ⭐核心模块
│       │           │   ├── LostController.java              # REST API 控制器
│       │           │   ├── aop/                 # 切面处理
│       │           │   │   ├── ChatFlow.java                # 聊天流程注解
│       │           │   │   └── ChatFlowAop.java             # 聊天流程切面
│       │           │   ├── assistant/           # AI 助手接口
│       │           │   │   ├── LostIntentionAiAssistant.java   # 意图识别
│       │           │   │   ├── LostRegAiAssistant.java         # 失物登记
│       │           │   │   └── LostPropertyAssistant.java      # 失物查询
│       │           │   ├── bean/                # 数据传输对象
│       │           │   ├── config/              # 模块配置
│       │           │   ├── mapper/              # 数据访问层
│       │           │   │   ├── LostRegMapper.java
│       │           │   │   ├── LostPropertyMapper.java
│       │           │   │   └── LostRegChatHistoryMapper.java
│       │           │   ├── model/               # 实体类
│       │           │   │   ├── LostReg.java                 # 失物登记记录
│       │           │   │   ├── LostProperty.java            # 失物信息
│       │           │   │   └── LostRegChatHistory.java      # 聊天历史
│       │           │   ├── output/              # AI 输出模型
│       │           │   │   ├── IntentionOutput.java         # 意图识别输出
│       │           │   │   ├── LostRegOutput.java           # 失物登记输出
│       │           │   │   └── LostPropertyOutput.java      # 失物查询输出
│       │           │   ├── service/             # 服务层
│       │           │   │   ├── AiChatService.java           # AI 聊天服务
│       │           │   │   └── LostChatMemoryService.java   # 聊天记忆服务
│       │           │   └── tools/               # AI 工具类
│       │           │       ├── LostRegChatHistoryTools.java   # 聊天历史查询
│       │           │       ├── LostRegTools.java              # 失物登记工具
│       │           │       └── LostPropertyTools.java         # 失物查询工具
│       │           │
│       │           ├── legal/                    # 法律问答系统
│       │           │   ├── LegalByPromptAssistant.java
│       │           │   └── LegalParam.java
│       │           │
│       │           └── product/                  # 商品查询系统
│       │               ├── ProductByToolsAssistant.java
│       │               ├── ProductInfo.java
│       │               └── ProductTools.java
│       │
│       └── resources/
│           ├── application.yml
│           ├── intention-prompt.txt
│           ├── lostreg-prompt.txt
│           ├── lostproperty-prompt.txt
│           ├── part1-prompt.txt
│           └── part1-prompt2.txt
```

## ✨ 核心功能

### 1. 失物招领系统 (Lost System)
#### 前端项目
- **ai-lostsystem**

#### 功能特性
- ✅ **智能意图识别**: 自动判断用户是丢失登记、找到失物登记还是失物查询
- ✅ **多轮对话登记**: 支持渐进式信息收集，引导用户完善失物信息
- ✅ **会话记忆管理**: 基于 session 的对话历史管理，支持上下文理解
- ✅ **流式响应**: SSE (Server-Sent Events) 实时推送 AI 回复
- ✅ **数据持久化**: 自动将登记的失物信息保存到数据库
- ✅ **AOP 切面拦截**: 统一处理聊天流程，记录对话日志
- ✅ **工具调用**: AI 自主调用数据库查询和登记工具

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
    │   查询匹配物品
    │       │
    │       ▼
    │   返回结果
    │
    └── case 4: 其他
            │
            ▼
        提示仅支持失物招领相关功能
```

### 2. RAG (检索增强生成) 系统
#### 功能特性
- ✅ **文档加载**: 支持从 classpath 和文件系统加载文档
- ✅ **智能分割**: 
  - DocumentByParagraphSplitter (按段落分割)
  - DocumentByLineSplitter (按行分割)
  - 自定义 MyAnswerSplit (答案分割)
- ✅ **向量化存储**: 
  - Pinecone 向量数据库 (云端)
  - InMemoryEmbeddingStore (内存，测试用)
- ✅ **语义检索**: 基于向量相似度搜索相关文档片段
- ✅ **本地嵌入模型**: All-MiniLM-L6-v2 (支持中英文)

#### 工作流程
```
用户上传文档
    │
    ▼
文档加载 (ClassPathDocumentLoader / FileSystemDocumentLoader)
    │
    ▼
文档分割 (DocumentSplitter)
    │
    ├── 按段落分割 (maxSegmentSize=50, maxOverlap=30)
    ├── 按行分割
    └── 自定义分割策略
    │
    ▼
文本向量化 (Embedding Model)
    │
    ├── 阿里云 text-embedding-v4 (云端)
    └── All-MiniLM-L6-v2 (本地)
    │
    ▼
存储到向量数据库
    │
    ├── Pinecone (生产环境)
    └── InMemory (测试环境)
    │
    ▼
用户提问
    │
    ▼
问题向量化
    │
    ▼
相似度检索 (Top-K)
    │
    ▼
检索结果 + 问题 → LLM
    │
    ▼
生成带引用的回答
```

### 3. 法律问答系统 (Legal)
#### 功能特性
- ✅ **专业领域 Prompt**: 针对法律咨询的专用提示词
- ✅ **参数化查询**: LegalParam 封装法律问题参数
- ✅ **结构化输出**: 规范化的法律建议格式

### 4. 商品查询系统 (Product)
#### 功能特性
- ✅ **工具调用**: AI 自主调用商品查询工具
- ✅ **产品信息管理**: ProductInfo 数据模型
- ✅ **智能匹配**: 根据用户需求推荐商品

### 5. LangChain4j 基础示例 (Part 1)
#### 5.1 数据类型示例 (datatype)
- 默认 Prompt 助手 (DefaultPromptAssistant)
- 用户数据类型定义 (UserDataType)

#### 5.2 记忆管理 (memory)
- ✅ **MySQL 持久化记忆**: MySqlChatMemoryStore
- ✅ **多记忆提供者**: MemoryAssistantProvider, MySqlMemoryAssistantProvider
- ✅ **记忆配置**: MemoryChatConfig
- ✅ **多轮对话**: 支持上下文记忆的多轮对话

#### 5.3 Prompt 工程 (prompt)
- ✅ **记忆增强 Prompt**: MemoryPromptAssistant
- ✅ **MySQL 辅助 Prompt**: MySqlAssistantPromptProvider
- ✅ **资源文件管理**: part1-prompt.txt, part1-prompt2.txt

#### 5.4 工具调用 (tools)
- ✅ **计算器工具**: CalculatorTools (数学计算)
- ✅ **工具助手**: ToolsAssistant (AI 自主选择工具)

#### 5.5 RAG 示例 (rag)
- ✅ **向量存储配置**: EmbeddingStoreConfig
- ✅ **Pinecone 集成**: PineconeProperties
- ✅ **自定义分割**: MyAnswerSplit

## 🖼️ 界面展示

### 失物招领 AI 助手

#### 1. 欢迎界面
系统主界面提供三个核心功能入口，用户可以根据需求选择操作：

![失物招领欢迎界面](pic/img_3.png)

- **登记失物**: 丢失物品后进行登记
- **登记拾获**: 捡到物品后进行登记  
- **查询物品**: 查询失物或拾获物品信息

#### 2. 智能对话登记
通过多轮对话引导用户完善失物信息，AI 会自动提取关键信息并完成登记：

![失物登记对话流程](pic/img.png)

**对话示例流程**：
1. 用户输入：`我丢失了物品，需要登记，我就丢了一部手机iphone18,金色的`
2. AI 引导：请提供姓名、手机号码及丢失地点等详细信息
3. 用户补充：`在教学楼丢的，我是张三，手机号是1563332235`
4. AI 确认：登记成功，显示完整的失物信息
5. 用户查询：`我丢失的物品找到了吗`
6. AI 匹配：返回高度匹配的拾取记录及联系方式

#### 3. 对话历史管理
系统自动记录所有对话历史，支持查看和管理：

![对话历史面板](pic/img_1.png)

- 实时保存每轮对话记录
- 支持按时间排序查看
- 可删除单条或全部历史记录

#### 4. 我的登记
查看所有已登记的失物和拾获物品信息：

![我的登记列表](pic/img_2.png)

**登记卡片信息**：
- 物品名称及详细描述
- 登记时间
- 登记人信息
- 状态标签（待认领）
- 拾取地点

## 🚀 快速开始

### 前置要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- (可选) Pinecone API Key

### 安装步骤

1. **克隆项目**
```bash
git clone <repository-url>
cd ai-langchain4j-demo
```

2. **配置数据库**
```sql
CREATE DATABASE `ai-langchain4j-demo` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. **修改配置文件**
编辑 `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/ai-langchain4j-demo...
    username: your_username
    password: your_password

langchain4j:
  community:
    dashscope:
      chat-model:
        api-key: your-dashscope-api-key
```

4. **构建项目**
```bash
mvn clean install
```

5. **运行应用**
```bash
mvn spring-boot:run
```

6. **访问接口**
```
http://localhost:8081/api
```

### 测试用例

项目提供了完整的单元测试：

```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=RagTests
mvn test -Dtest=MemoryTests
mvn test -Dtest=ToolsTests
```

**测试类说明**：
- `RagTests.java`: RAG 文档分割和向量化测试
- `MemoryTests.java`: 对话记忆管理测试
- `ToolsTests.java`: 工具调用测试
- `PromptTests.java`: Prompt 工程测试
- `DatatypePromptTests.java`: 数据类型测试
- `LegalPromptTests.java`: 法律问答测试

## ⚙️ 配置说明

### 环境变量配置

| 配置项 | 说明 | 默认值 |
|--------|------|--------|
| `spring.datasource.url` | MySQL 连接地址 | `jdbc:mysql://127.0.0.1:3306/ai-langchain4j-demo` |
| `langchain4j.community.dashscope.chat-model.api-key` | 通义千问 API Key | 必填 |
| `pinecone.api-key` | Pinecone API Key | 必填 (使用 RAG 时) |
| `pinecone.index` | Pinecone 索引名称 | `my-chinese-answer` |

### Pinecone 向量数据库配置

```yaml
pinecone:
  api-key: your-pinecone-api-key
  cloud: AWS
  region: us-east-1
  name-space: chinese-answer-space
  index: my-chinese-answer
```

## 📝 使用示例

### 1. 失物招领 API

```bash
# 流式聊天接口
curl -X GET "http://localhost:8081/api/lost/chatStream?userId=user1&message=我丢了一个钱包"

# 意图识别会自动判断：
# 1 - 失物登记
# 2 - 找到失物登记  
# 3 - 失物查询
# 4 - 其他
```

### 2. RAG 文档检索

```java
@SpringBootTest
class RagTests {
    @Test
    void testRag() {
        // 加载文档
        Document document = ClassPathDocumentLoader.loadDocument("rag-chinese-answer.md");
        
        // 创建内存向量存储
        InMemoryEmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();
        
        // 文档分割 + 向量化 + 存储
        EmbeddingStoreIngestor.ingest(document, store);
        
        // 检索相关文档片段
        List<EmbeddingMatch<TextSegment>> matches = store.findRelevant(query, 5);
    }
}
```

### 3. 工具调用

```java
@AiService
public interface ToolsAssistant {
    @SystemMessage("你是一个智能助手，可以使用工具来帮助用户")
    String chat(@UserMessage String message);
}

// AI 会自动调用 CalculatorTools 进行数学计算
String response = assistant.chat("123 乘以 456 等于多少？");
```

### 4. 对话记忆

```java
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
           chatModel = "myQwenChatModel",
           chatMemoryProvider = "mysqlMemoryProvider")
public interface MemoryAssistant {
    String chat(@MemoryId String userId, @UserMessage String message);
}

// 对话历史会自动保存到 MySQL
String response1 = memoryAssistant.chat("user1", "我叫张三");
String response2 = memoryAssistant.chat("user1", "我叫什么名字？"); // AI 会记得
```

## 🔧 常见问题

### 1. Jackson 反序列化错误

**问题**: `UnrecognizedPropertyException: Unrecognized field "sessionId"`

**解决**: 在输出类上添加 `@JsonIgnoreProperties(ignoreUnknown = true)`

```java
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class IntentionOutput {
    private Integer intention;
    private String output;
}
```

### 2. DJL 原生库加载失败

**问题**: `Failed to load Huggingface native library` on macOS

**解决**: 添加 macOS AMD64 专用依赖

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

**问题**: `NoClassDefFoundError: com/google/protobuf/GeneratedMessageV3`

**解决**: 添加 Protobuf 依赖

```xml
<dependency>
    <groupId>com.google.protobuf</groupId>
    <artifactId>protobuf-java</artifactId>
    <version>3.25.5</version>
</dependency>
```

### 4. EmbeddingStoreIngestor 分割无效

**问题**: 配置的 DocumentSplitter 没有生效

**解决**: 检查 `ingest()` 方法调用方式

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

### 5. LangChain4j 工具名称匹配失败

**问题**: AI 无法正确调用工具

**解决**: 工具名称必须使用纯英文，避免中文命名

```java
@Tool("查询失物登记历史") // ❌ 不要这样
@Tool("Query lost registration history") // ✅ 使用英文
public String queryHistory(String userId) { ... }
```

### 6. SSE 流式响应中文乱码

**问题**: 前端接收到的中文显示为乱码

**解决**: 设置正确的 MediaType

```java
@GetMapping(value = "/chatStream", produces = MediaType.TEXT_EVENT_STREAM_VALUE + ";charset=UTF-8")
public Flux<String> chatStream(String userId, String message) {
    return assistant.chatStream(userId, message);
}
```

## 📚 学习资源

- [LangChain4j 官方文档](https://docs.langchain4j.dev/)
- [阿里云通义千问](https://help.aliyun.com/zh/dashscope/)
- [Pinecone 文档](https://docs.pinecone.io/)
- [Spring Boot 官方文档](https://spring.io/projects/spring-boot)

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

## 📄 许可证

本项目采用 MIT 许可证。