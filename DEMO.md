# 演示脚本（3 分钟）

> 前置：服务已启动（`http://localhost:8080`），`http/` 下的 `.http` 文件可在 IDEA 里直接点绿三角运行。
> 起草：【小知】｜审：【小陈】

## 动作 1 · RAG：问一个语料里有的问题（约 30 秒）

```http
GET http://localhost:8080/rag/ask?q=缓存穿透怎么防
```

**看什么**：回答带出处（`根据【资料1】…`），内容 = 缓存空值（短 TTL）/ 布隆过滤器 / 接口层参数校验与限流。

也可以看检索过程：

```http
GET http://localhost:8080/rag/search?q=缓存穿透&topK=5
```

**看什么**：返回 5 个块，每块有 `source` / `score` / `chunkIndex` / `preview`。

> 语料：clone 下来默认是 `docs-example/` 的 3 篇示例语料（15 块）。本地笔记库模式（174 块）见 `docs-example/README.md`。

## 动作 2 · Agent：让它调工具查数据（约 1 分钟）

```http
GET http://localhost:8080/ai/chat?q=查一下 id=1 的用户
```

**看什么**：

1. 响应：模型答出 `zhangsan` 和创建时间（`2026-09-10 19:05:31`）
2. IDEA 控制台：`[工具] getUserById 返回 1 条，参数[1]，耗时 x ms`
3. 控制台：`工具调用次数: 1 (成功: 1/拦截：0)`

再试一条**边界**（不调工具）：

```http
GET http://localhost:8080/ai/chat?q=id 是 abc 的用户
```

**看什么**：模型回「id 必须是正整数」，控制台 `工具调用次数: 0`（`@ToolParam` 描述让它自己拒绝调用）。

## 动作 3 · 登录：正确 vs 错误（约 30 秒）

```http
### 登录成功 → HTTP 200
POST http://localhost:8080/user/login
Content-Type: application/json

{ "username": "zhangsan", "password": "<正确密码>" }

### 登录失败 → HTTP 401，body 统一提示
POST http://localhost:8080/user/login
Content-Type: application/json

{ "username": "zhangsan", "password": "wrong" }
```

**看什么**：

- 成功：`{"data":{"id":1,"username":"zhangsan","createTime":"2026-09-10T19:05:31"},"code":200,"message":"success"}`（**不含 password**）
- 失败：**HTTP 状态码 401** + `{"data":null,"code":401,"message":"用户名或密码错误"}`——HTTP 码和 body code 一致

> 账号不存在的话先用 `POST /user/add` 建一个（见 `http/user.http`）。

## 附：命令行等价写法（curl）

```bash
curl "http://127.0.0.1:8080/rag/ask?q=%E7%BC%93%E5%AD%98%E7%A9%BF%E9%80%8F%E6%80%8E%E4%B9%88%E9%98%B2"
curl "http://127.0.0.1:8080/ai/chat?q=%E6%9F%A5%E4%B8%80%E4%B8%8B%20id%3D1%20%E7%9A%84%E7%94%A8%E6%88%B7"
curl -i -X POST "http://127.0.0.1:8080/user/login" -H "Content-Type: application/json" -d '{"username":"zhangsan","password":"wrong"}'
```
