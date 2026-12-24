package com.example.demo.service.impl;


import com.example.demo.agent.UserTools;
import com.example.demo.exception.BusinessException;
import com.example.demo.service.AiService;
import org.springframework.ai.chat.client.ChatClient;
import com.example.demo.advisor.ToolCallCountAdvisor;
import org.springframework.stereotype.Service;

@Service
public class AiServiceImpl implements AiService {
    private final ChatClient chatClient;
    private final UserTools userTools;
    private final ToolCallCountAdvisor toolCallCountAdvisor;

    public AiServiceImpl(ChatClient.Builder builder, UserTools userTools, ToolCallCountAdvisor toolCallCountAdvisor) {   // ← 注入 Builder
        this.userTools = userTools;
        this.toolCallCountAdvisor = toolCallCountAdvisor;
        this.chatClient = builder.defaultTools(userTools)
                .defaultAdvisors(toolCallCountAdvisor)
                .build();               // ← 造出 ChatClient
    }

    @Override
    public String chat(String q) {
        // 验证对话内容是否为空，其中isBlank()方法用于判断字符串是否为空白或者纯空格
        if (q == null || q.isBlank()) {
            throw new BusinessException("对话内容不能为空", 400);
        }
        q = q.trim();
        return chatClient.prompt()
                .system("你负责协助用户查询用户数据（姓名、创建时间等）。与用户数据无关的问题，简单回答即可，不要写代码或长篇大论。")
                .user(q).call().content();
    }
}
