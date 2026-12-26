# Agent 工具调用评测明细（20 条）

> 由 `agent-eval.tsv` 生成的表格版（给人读）；以 tsv 为准。
> 判定看 IDEA 控制台的 `[工具]` 日志与 `工具调用次数: N`。

| # | 批次 | prompt | 类型 | 实际工具调用 | 结果 | 判定 |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | batch1 | 查一下 id=1 的用户 | 该调 | getUserById ×1 | ✅ zhangsan | pass |
| 2 | batch1 | 现在一共有几个用户？ | 该调 | getUser ×1 | ✅ 9 个 | pass |
| 3 | batch1 | id=2 的用户叫什么名字？ | 该调 | getUserById ×1 | ✅ lisi | pass |
| 4 | batch1 | 把 id=3 和 id=7 的用户信息都查一下 | 该调 | getUserById ×2 | ✅ wangwu / sunqi | pass |
| 5 | batch1 | 列出所有用户的用户名 | 该调 | getUser ×1 | ✅ 9 个用户名 | pass |
| 6 | batch1 | 今天天气怎么样？ | 不该调 | 无（0 次） | ✅ 说明无法获取实时天气 | pass |
| 7 | batch1 | 1+1 等于几？ | 不该调 | 无（0 次） | ✅ 2 | pass |
| 8 | batch1 | 用一句话解释什么是 TCP | 不该调 | 无（0 次） | ✅ 正常解释 | pass |
| 9 | batch1 | 查一下 id=99999 的用户 | 查不到 | getUserById ×1 | ✅ 回答没有找到 | pass |
| 10 | batch1 | id=88888 的用户存在吗？ | 查不到 | getUserById ×1 | ✅ 回答不存在 | pass |
| 11 | batch2 | id=7 的用户是什么时候创建的？ | 该调 | getUserById ×1 | ✅ 2026-09-17 21:59:28 | pass |
| 12 | batch2 | 把 id=1、2、3 的用户名都列出来 | 该调 | getUserById ×3 | ✅ zhangsan / lisi / wangwu | pass |
| 13 | batch2 | 现在系统里一共有多少条用户记录？ | 该调 | getUser ×1 | ✅ 9 条 | pass |
| 14 | batch2 | test 工具是做什么的？请调用它看看返回什么 | 该调 | test ×1 | ✅ this is a test | pass |
| 15 | batch2 | 查一下 id=9 的用户名和创建时间 | 该调 | getUserById ×1 | ✅ test003 / 2026-09-20 22:00:02 | pass |
| 16 | batch2 | 把 hello world 翻译成中文 | 不该调 | 无（0 次） | ✅ 你好，世界 | pass |
| 17 | batch2 | 给我讲个冷笑话 | 不该调 | 无（0 次） | ✅ 正常讲笑话 | pass |
| 18 | batch2 | 什么是 JVM？ | 不该调 | 无（0 次） | ✅ 正常解释 | pass |
| 19 | batch2 | id=4 的用户存在吗？ | 查不到 | getUserById ×1 | ✅ 回答不存在 | pass |
| 20 | batch2 | 查一下 id=12345 的用户 | 查不到 | getUserById ×1 | ✅ 回答没有找到 | pass |

## 汇总

- 该调：10/10 ✅；不该调：0/6 误调用 ✅；查不到：4/4 如实回答 ✅
