# demo · Spring Boot 学习项目

一个「能对话式查数据、查文档」的用户管理后台：CRUD + 登录 + Redis 缓存 + AI 对话 + Agent 工具调用 + RAG 检索问答。

循序渐进的练习项目，每步一个可验收的小目标：
CRUD → 统一返回 → 参数校验 → 密码哈希 → 全局异常 → 接口文档 → 业务异常重构 → Spring AI 接入 → RAG 检索问答 → Redis 缓存 → Agent 工具调用 → 工程加固。

## 快速开始（Quick Start）

### 1. 环境要求

| 组件 | 要求 |
| --- | --- |
| JDK | 21 |
| Maven | 3.9+（IDEA 自带即可） |
| MySQL | 8.0，端口 **3307**，库 `demo_db` |
| Redis | 6379（可选：未启动时缓存自动降级回源，功能不受影响） |

### 2. 环境变量（代码里不写明文）

| 变量 | 用途 |
| --- | --- |
| `DB_PASSWORD` | MySQL root 密码 |
| `DEEPSEEK_API_KEY` | DeepSeek 对话模型 |
| `DASHSCOPE_API_KEY` | 阿里百炼 Embedding（RAG 建库/检索用） |

设置方式：Windows「系统属性 → 环境变量 → 用户变量」；或在 IDEA Run Configuration 的 Environment variables 里填 `KEY=值;KEY=值`。**改完要重启 IDEA / 终端**。

### 3. 建库建表

```bash
mysql -h 127.0.0.1 -P 3307 -u root -p < schema.sql
```

（`schema.sql` 在仓库根目录：建库 `demo_db` + 建表 `user`，含 `uk_username` 唯一索引。）

### 4. 启动

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8080
```

命令行启动**必须显式指定端口** —— 本机有 `SERVER__PORT` 干扰。IDEA 里直接点绿色三角也行（运行配置里已有 `-Djava.net.useSystemProxies=false -Djava.net.preferIPv4Stack=true`）。

### 5. 首次启动会自动建向量库

`RagLoader` 读 `src/main/resources/docs-example/` 的 3 篇示例语料 → 切 **15 块** → 调 Embedding → 写 `data/rag-store.json`（约 210 KB）。之后再启动直接 `load`，不再调 Embedding。

> 需要联网 + 有效的 `DASHSCOPE_API_KEY`。`data/` 已 `.gitignore`，不会提交。

### 6. 演示

三个动作（RAG / Agent / 登录）见 **[DEMO.md](DEMO.md)**。评测集与复现见 **[eval/README.md](eval/README.md)**。

## 版本速查

| 组件 | 版本 |
| --- | --- |
| JDK | 21.0.6 |
| Maven | 3.9.11 |
| Spring Boot | 3.5.16 |
| Spring AI | 1.1.8 |
| MyBatis-Plus | 3.5.12 |
| MySQL | 8.0（端口 3307，库 demo_db） |
| springdoc / Knife4j | 2.8.15 / 4.5.0 |
| MySQL Connector/J | 9.7.0 |

## 接口

| 路径 | 说明 |
| --- | --- |
| `/user/*` | 用户 CRUD（`/list` `/add` `/update` `/delete/{id}` `/login`） |
| `/ai/chat?q=` | 调 DeepSeek + 工具调用（Agent） |
| `/rag/search?q=&topK=` | 向量检索，返回命中块（source / score / chunkIndex / preview / content） |
| `/rag/ask?q=&topK=` | 检索 + 拼 prompt 问答 |
| `/doc.html` | Knife4j 接口文档 |

## RAG 语料目录

| 目录 | 内容 | 进 git？ |
| --- | --- | --- |
| `src/main/resources/docs-example/` | 3 篇示例语料（用户管理 / RAG / Agent）+ README | ✅ 进 git（clone 后自动建 15 块） |
| `src/main/resources/docs/` | 本人学习笔记（4 篇，174 块，被 `.gitignore` 的 `学习笔记-*.md` 拦住） | ❌ 不进 git |

**本地想切回笔记库**（174 块）：见 `docs-example/README.md` 的「切回自己的笔记库」——`RagLoader` 里已预留注释行（第 25/29 行），放开即可。
