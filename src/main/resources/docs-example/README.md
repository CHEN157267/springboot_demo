# 示例语料说明

这个目录放的是**示例语料**，用于让项目在全新 clone 后可以直接运行 RAG 演示，不包含个人笔记。

## 目录内容

- `示例-1-用户管理模块.md`：用户增删改查、字段、缓存（TTL 与穿透/击穿/雪崩）、状态码
- `示例-2-RAG模块.md`：检索接口、问答接口、语料与向量库持久化
- `示例-3-Agent模块.md`：对话接口、工具调用、调用上限、参数与异常

## 怎么换成自己的语料

1. 把 `docs-example/` 里的 Markdown 文件替换成自己的文档（建议按 `##` / `###` 标题分节）。
2. 删除 `data/rag-store.json`（如果代码里改成了别的存档名，就删对应的文件）。
3. 重启应用，`RagLoader` 会自动重新切块、调用 Embedding 并生成新的向量库存档。

> 说明：`data/` 已加入 `.gitignore`，向量库存档不会提交到 git；首次启动需要联网调用 Embedding 接口。

## 切回自己的笔记库（本地练 RAG 用）

`RagLoader` 默认读 `classpath*:docs-example/*.md`，存档是 `data/rag-store.json`。代码里**已预留切回笔记库的两行注释**（`RagLoader.java`）：

- 第 25 行 `@Value("classpath*:docs/*.md")`（读 `docs/` 里的正式笔记）
- 第 29 行 `new File("data/rag-store-test.json")`（174 块的笔记库存档）

**要用笔记库**：把 25、29 行取消注释，同时把当前生效的第 26 行（docs-example 通配符）、第 30 行（`data/rag-store.json`）注释掉，重启即可——直接加载已有存档，不用重建。**平时保持示例语料模式**（现在这样），避免删来删去浪费 embedding token。

若没有存档、或改过语料：删掉对应存档文件重启，会自动重新切块、调 Embedding 重建（见上一节）。
