package com.example.demo.controller;

import com.example.demo.common.Result;

import com.example.demo.dto.RagHit;
import com.example.demo.service.RagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/rag")
@Tag(name = "RAG相关接口", description = "基于本地笔记的向量检索与问答")
public class RagController {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(RagController.class);
    private final RagService ragService;
    public RagController(RagService ragService) {
        this.ragService = ragService;
    }
    @GetMapping("/search")
    @Operation(summary = "检索相关片段", description = "按查询串做向量检索，返回 Top-K 个最相关的笔记片段。用于调试召回效果。")
    public Result<List<RagHit>> searchTest(@Parameter(description = "用户输入") @RequestParam String q, @Parameter(description = "返回结果数量，默认为5") @RequestParam(defaultValue = "5") int topK) {
        if (q == null || q.isBlank()) {
            log.warn("q 为空，已拒绝");
            return Result.error(400, "q 不能为空");
        }

        return Result.success(ragService.search(q, topK));
    }
    @GetMapping("/ask")
    @Operation(summary = "基于笔记回答", description = "拼 prompt 交给大模型，只依据笔记内容作答；笔记里没有就回答'没有相关内容'。")
    public Result<String> answer(@Parameter(description = "用户输入") @RequestParam String q,@Parameter(description = "返回结果数量，默认为5") @RequestParam(defaultValue = "5") int topK){
        if (q == null || q.isBlank()) {
            log.warn("q 为空，已拒绝");
            return Result.error(400, "q 不能为空");
        }

        return Result.success(ragService.ask(q, topK));
    }
}
