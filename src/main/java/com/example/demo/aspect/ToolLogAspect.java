package com.example.demo.aspect;

import com.example.demo.advisor.ToolCallCounter;
import com.example.demo.exception.BusinessException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Aspect
@Component
public class ToolLogAspect {
    private final Logger log = LoggerFactory.getLogger(ToolLogAspect.class);
    @Around("@annotation(org.springframework.ai.tool.annotation.Tool)")
    public Object log(ProceedingJoinPoint pjp) throws Throwable {
       try{
           log.info("this={} target={}", pjp.getThis().getClass().getName(), pjp.getTarget().getClass().getName());
           if (ToolCallCounter.inc() > 5){
//               throw new BusinessException("工具调用次数超限", 429);
               log.error("[工具] {}，当前已执行次数：{} ，参数{}，超过调用限制（5 次）", pjp.getSignature().getName(),ToolCallCounter.get(), Arrays.toString(pjp.getArgs()));
               return Map.of("error", "TOOL_QUOTA_EXCEEDED", "message", "工具调用配额已用尽（上限 5 次）。请基于已获得的结果回答用户，不要再调用任何工具。");
           }
           // 进门：方法名、参数、开始时间
           long startTime = System.currentTimeMillis();
           Object ret = pjp.proceed();
            ToolCallCounter.incSuccess();
           // 出门：耗时、返回条数
           long endTime = System.currentTimeMillis();
           int count = (ret instanceof List<?>)?(((List<?>) ret).size()):(ret == null?0:1);
           if (count == 0)
               log.warn("[工具] {} 返回 0 条， 参数{} ，耗时 {} ms", pjp.getSignature().getName(),Arrays.toString(pjp.getArgs()) ,endTime - startTime);
           else
               log.info("[工具] {} 返回 {} 条，参数{} ，耗时 {} ms",pjp.getSignature().getName(), count, Arrays.toString(pjp.getArgs()) ,endTime - startTime);

           return ret;
       }
       catch (Throwable e){
           log.error("[工具] {} 发生异常, 报错信息为：{}", pjp.getSignature().getName(), e.getMessage());
           throw e;
       }
    }
}
