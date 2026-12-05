package com.example.demo.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.AdvisorChain;
import org.springframework.ai.chat.client.advisor.api.BaseAdvisor;
import org.springframework.stereotype.Component;

@Component
public class ToolCallCountAdvisor implements BaseAdvisor {
    private static final Logger logger = LoggerFactory.getLogger(ToolCallCountAdvisor.class);
    @Override
    public ChatClientRequest before(ChatClientRequest chatClientRequest, AdvisorChain advisorChain) {
        ToolCallCounter.reset();
        return chatClientRequest;
    }

    @Override
    public ChatClientResponse after(ChatClientResponse chatClientResponse, AdvisorChain advisorChain) {
        int total = ToolCallCounter.get();
        int success = ToolCallCounter.getSuccess();
        logger.info("工具调用次数: {} (成功: {}/拦截：{})",total , success, total - success);
        ToolCallCounter.clear();
        return chatClientResponse;
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
