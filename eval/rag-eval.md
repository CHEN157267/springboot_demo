# RAG 评测明细（35 条）

> 由 `rag-eval.tsv` 生成的表格版（给人读）；复现/脚本请用 `rag-eval.tsv`（以它为准）。
> 期望块 = `expected_source` 的 chunkIndex `expected_chunk`；命中 = Top5 内出现该块。

| # | 问题 | 期望命中块 | hit@1 | hit@5 | Top1 score |
| --- | --- | --- | --- | --- | --- |
| 1 | Task4 做完之后，为什么说全局异常处理这块还只是半成品？ | `学习笔记-Task6-全局异常处理.md` #34 | yes | yes | 0.5422 |
| 2 | Spring MVC 内部有哪些异常解析器在抢着处理异常？ | `学习笔记-Task6-全局异常处理.md` #35 | yes | yes | 0.6729 |
| 3 | @ExceptionHandler 是按方法顺序还是按异常类型来挑的？ | `学习笔记-Task6-全局异常处理.md` #38 | yes | yes | 0.8117 |
| 4 | MethodArgumentNotValidException 这个名字拆开是什么意思？ | `学习笔记-Task6-全局异常处理.md` #39 | yes | yes | 0.7758 |
| 5 | 怎么从异常对象里取出校验失败的 message？ | `学习笔记-Task6-全局异常处理.md` #40 | yes | yes | 0.7107 |
| 6 | 为什么兜底方法不能把 e.getMessage() 直接返回给前端？ | `学习笔记-Task6-全局异常处理.md` #42 | yes | yes | 0.6237 |
| 7 | 日志级别 WARN 和 ERROR 怎么选？ | `学习笔记-Task6-全局异常处理.md` #44 | yes | yes | 0.7406 |
| 8 | 怎么修响应体里泄漏的 password 字段？ | `学习笔记-Task6-全局异常处理.md` #51 | no | yes | 0.6479 |
| 9 | 为什么说返回码是值、异常是控制流？ | `学习笔记-Task8-业务异常重构.md` #69 | yes | yes | 0.7681 |
| 10 | BusinessException 是怎么设计的？它带 code 吗？ | `学习笔记-Task8-业务异常重构.md` #71 | yes | yes | 0.7396 |
| 11 | throw 和 throws 有什么区别？checked 和 unchecked 呢？ | `学习笔记-Task8-业务异常重构.md` #72 | yes | yes | 0.6853 |
| 12 | 同一个异常有多个 handler 时按什么挑？ | `学习笔记-Task8-业务异常重构.md` #77 | no | yes | 0.7067 |
| 13 | 为什么以前项目的 HTTP 状态码恒为 200？ | `学习笔记-Task8-业务异常重构.md` #79 | yes | yes | 0.6055 |
| 14 | updateById 返回 0 代表匹配行数还是影响行数？ | `学习笔记-Task8-业务异常重构.md` #86 | yes | yes | 0.8639 |
| 15 | updateById 末尾那个 != 0 判断为什么不是废话？ | `学习笔记-Task8-业务异常重构.md` #89 | yes | yes | 0.7274 |
| 16 | 业务异常和系统异常怎么区分？ | `学习笔记-Task8-业务异常重构.md` #97 | yes | yes | 0.7456 |
| 17 | throws 声明了异常就一定会抛吗？ | `学习笔记-Task8-业务异常重构.md` #108 | no | yes | 0.6174 |
| 18 | 三种状态码方案各是什么？ | `学习笔记-Task8-业务异常重构.md` #110 | yes | yes | 0.5981 |
| 19 | Maven 的 BOM 是什么？ | `学习笔记-Task9-AI接入.md` #120 | yes | yes | 0.7170 |
| 20 | 配置来源的优先级从高到低是什么？ | `学习笔记-Task9-AI接入.md` #125 | yes | yes | 0.6324 |
| 21 | 环境变量的名字带尾随空格会怎样？ | `学习笔记-Task9-AI接入.md` #129 | yes | yes | 0.6430 |
| 22 | 为什么注入 ChatClient.Builder 而不是直接注入 ChatClient？ | `学习笔记-Task9-AI接入.md` #135 | yes | yes | 0.7687 |
| 23 | deepseek-chat 和 deepseek-flash 实测有什么区别？ | `学习笔记-Task9-AI接入.md` #137 | no | yes | 0.7025 |
| 24 | 为什么 AI 不可用不能用 BusinessException？ | `学习笔记-Task9-AI接入.md` #144 | yes | yes | 0.7486 |
| 25 | 重试为什么要等一会儿再试？ | `学习笔记-Task9-AI接入.md` #149 | yes | yes | 0.6805 |
| 26 | Embedding 是什么？ | `学习笔记-Task9-AI接入.md` #160 | yes | yes | 0.5526 |
| 27 | Spring Boot 3 的 Redis 配置前缀是什么？ | `学习笔记-Task11-Redis缓存.md` #10 | yes | yes | 0.7675 |
| 28 | 配置里两个 data 有什么区别？ | `学习笔记-Task11-Redis缓存.md` #11 | yes | yes | 0.5911 |
| 29 | 缓存 key 为什么叫 user:list？ | `学习笔记-Task11-Redis缓存.md` #14 | yes | yes | 0.7394 |
| 30 | 序列化和反序列化分别是什么方向？ | `学习笔记-Task11-Redis缓存.md` #15 | no | yes | 0.5322 |
| 31 | 有了 TTL 为什么还要主动删缓存？ | `学习笔记-Task11-Redis缓存.md` #19 | yes | yes | 0.6916 |
| 32 | 删缓存的时机为什么必须在写操作成功之后？ | `学习笔记-Task11-Redis缓存.md` #20 | yes | yes | 0.7312 |
| 33 | Redis 过期 key 是怎么删的？惰性删除和定期删除 | `学习笔记-Task11-Redis缓存.md` #21 | yes | yes | 0.8287 |
| 34 | 缓存穿透、击穿、雪崩分别是什么，怎么解决？ | `学习笔记-Task11-Redis缓存.md` #23 | yes | yes | 0.6880 |
| 35 | 用 SETNX 实现互斥锁的代码怎么写？ | `学习笔记-Task11-Redis缓存.md` #25 | yes | yes | 0.6831 |

## 汇总

- 条数：35（Task6 8 / Task8 10 / Task9 8 / Task11 9）
- Hit@5：**35/35 = 100%**
- Hit@1：**30/35 = 85.7%**
- Top1 平均 score：**0.694**
