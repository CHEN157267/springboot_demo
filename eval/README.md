# 评测说明（eval/）

> 起草：【小知】｜审：【小陈】｜日期：2026-12-25
> 语料：`docs/` 4 篇学习笔记（Task6 / Task8 / Task9 / Task11），174 块；向量库 `data/rag-store-test.json`

## 一、怎么测的

- 接口：`GET /rag/search?q=<问题>&topK=5`（**不是** `/rag/ask`——`/rag/ask` 有 0.5 阈值拒答，评测用 `search` 看排序）
- 判定：Top5 中有一条 `source` 与 `chunkIndex` **同时**等于期望块 → 命中
- `hit@1` = 第 1 条就是期望块；`hit@5` = 前 5 条内有期望块；`score` = Top1 相似度
- 为什么必须写期望块：`search` 没有阈值，Top5 永远返回 5 条——不定义「期望命中哪一块」就无法判对错

## 二、结果

**RAG 检索（2026-12-25 重建评测集，35 条）**

| 指标 | 数值 |
| --- | --- |
| Hit@5 | **35/35 = 100%** |
| Hit@1 | **30/35 = 85.7%** |
| Top1 平均 score | **0.694** |

（12-22 原始记录：Hit@5 35/35 = 100%、Hit@1 30/35 = 85.7%、Top1 平均 0.712——见回传《小知回传-2026-12-22-指标.md》。重建后命中率相同，Top1 平均分 0.694；题目不同，分数不可直接比较。）

**其他指标（12-22 实测，未改数字）**

| 指标 | 数值 | 怎么测的 |
| --- | --- | --- |
| 无答案拒答率 | **10/10 = 100%** | 10 条语料外问题走 `/rag/ask`，全部返回「笔记里没有相关内容」（score < 0.5 阈值） |
| Agent 工具调用正确率 | **20/20**：该调 10/10、误调 0/6、查不到 4/4 | 20 条 prompt，看 `[工具]` 日志与 `工具调用次数` |
| 缓存 SQL 次数 | **1 → 0 → 0**（3 次请求），TTL 30s | 清 `user:list` 后连续 3 次 `/user/list` 数 SQL 日志 |
| `/user/list` | P50 14.2 ms / P95 50.1 ms | 10 次（Redis 降级回源） |
| `/rag/search` | P50 109.2 ms / P95 384.4 ms | 10 次，q=「全局异常处理」 |
| `/ai/chat` | P50 504.5 ms / P95 936.1 ms | 10 次，q=「1+1 等于几？」（纯模型往返） |

## 三、怎么复现

1. 语料切到笔记库模式：`RagLoader` 用 `classpath*:docs/*.md` + `data/rag-store-test.json`（174 块）
2. 启动服务（8080）
3. 逐条请求：`curl "http://127.0.0.1:8080/rag/search?q=<urlencode>&topK=5"`，或写脚本读 `rag-eval.tsv` 批量跑
4. 核对：Top5 里是否出现 `expected_source` + `expected_chunk`

## 四、诚实声明（4 点）

1. **35 条题与语料同源**（都来自本人的学习笔记），**不构成独立测试集**；只能说明「笔记里的内容能按预期被检索到」，不能证明开放域泛化能力。
2. 另做了 **7 组边界探测**（+ 额外 4 组），发现的问题见 `boundary-test.md`（语料缺 Task11 导致 3 条失败；abc 被模型静默转成 0）。
3. **评测集为 2026-12-25 重建**：12-22 的临时脚本已删、原始题目丢失；重建按同样方法（4 篇笔记挑题 + `source`/`chunkIndex` 判命中）。12-22 的原始数字保留在回传里，未改动。
4. 数字口径：Hit@5 判定只认 `source + chunkIndex`；拒答另用 `/rag/ask` 测（score < 0.5 阈值）。

## 五、文件

| 文件 | 内容 |
| --- | --- |
| `rag-eval.tsv` | 35 条（机器读 / 复现用）：question / expected_source / expected_chunk / hit@1 / hit@5 / score |
| `rag-eval.md` | 同上，**Markdown 表格版**（给人读，由 tsv 转换；以 tsv 为准） |
| `agent-eval.tsv` | 20 条（机器读）：batch / prompt / type / actual_call / result / verdict |
| `agent-eval.md` | 同上，**Markdown 表格版**（给人读） |
| `boundary-test.md` | 边界测试 7 组 + 额外 4 组的结果与结论 |

> `.tsv` = 制表符（Tab）分隔的纯文本，给脚本读、Excel 也能打开；在编辑器里 tab 不对齐会显得乱，**人看请用同名 `.md` 表格版**。

## 六、已知注意点

- 同一 `source` 内 `chunkIndex` 有重复（如 Task11 有 2 组 0–3 的嵌套重切块）；本评测选的 35 条都避开重复 index 的块。
- 35 条中 5 条 `hit@1 = no`（期望块排第 2），属正常（同节相邻块）。
