package com.example.demo.controller;
import com.example.demo.common.Result;
import com.example.demo.service.AiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/ai")
@Tag(name = "AI 对话", description = "直接调用 DeepSeek，不带任何资料（对比 /rag/ask） ")
public class AiController {
    private final AiService aiService;
    public AiController(AiService aiService){
        this.aiService = aiService;
    }

    //deepseek 处理信息的接口
    @GetMapping("/chat")
    @Operation(summary = "直接对话（不带资料）", description = "与deepseek对话")
    public Result<String> chat(@Parameter(description = "用户提问") @RequestParam String q){
        return Result.success(aiService.chat(q)) ;
    }
}
