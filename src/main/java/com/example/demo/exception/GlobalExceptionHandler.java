package com.example.demo.exception;
import com.example.demo.common.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.retry.NonTransientAiException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.http.ResponseEntity;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    //方法形参校验（@Valid @RequestBody抛	 body 里字段校验失败（username 空））
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        log.warn("参数错误，{}",e.getMessage());
        return Result.error(400,e.getBindingResult().getFieldErrors().get(0).getDefaultMessage());
    }

    //业务逻辑
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBusinessException(BusinessException e){
        log.warn("业务异常，{}",e.getMessage());
        return ResponseEntity.status(e.getCode())
                        .body(Result.error(e.getCode(),e.getMessage()));
    }

    //数据库唯一索引冲突
    @ExceptionHandler(DuplicateKeyException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Result<Void> handleDuplicateKeyException(DuplicateKeyException e){
        log.warn("数据库唯一索引冲突，{}",e.getMostSpecificCause().getMessage());
        return Result.error(409, "Username already exists");
    }

    //Spring AI抛  重试也没用的错：key 无效、余额不足、参数不合法、模型不存在
    @ExceptionHandler(NonTransientAiException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Result<Void> handleNoTransientAiException(NonTransientAiException e){
        log.error("AI 服务暂时不可用，请联系管理员",e);
        return Result.error(503, "AI 服务暂时不可用，请联系管理员");
    }

    //Spring的HTTP 客户端抛  连不上/等太久：DNS 失败、连接被拒、读超时（设置尝试三次）
    @ExceptionHandler(ResourceAccessException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Result<Void> handleResourceAccessException(ResourceAccessException e){
        log.warn("AI 服务响应超时，请稍后再试，{}",e.getMessage());
        return Result.error(503, "AI 服务响应超时，请稍后再试");
    }

    // 处理缺少必需请求参数的异常（@RequestParam抛  URL 上参数缺失（比如说RagController里，用户不写q导致/rag/search 不带 q））
    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleMissingParam(MissingServletRequestParameterException e){
        log.warn("缺少必需参数: {}", e.getParameterName());      // 只记一行，不打堆栈
        return Result.error(400, "缺少必需参数：" + e.getParameterName());
    }

    // 处理空body或格式错误的请求体异常
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleHttpMessageNotReadableException(HttpMessageNotReadableException e){
        log.warn("请求体为空或格式错误: {}", e.getMessage());
        return Result.error(400, "请求体为空或格式错误");
    }


    // 处理资源未找到异常(Spring MVC 静态资源抛  favicon.ico 之类 404)
    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Result<Void> handleNoResourceFoundException(NoResourceFoundException e){
//    log.warn("资源未找到", e) 会把整条堆栈打出来。
//        favicon 是每个浏览器都会自动请求的、注定 404 的常态请求。
//        日志会被它刷屏。建议只记一行
//        （log.warn("资源未找到: {}", e.getMessage())），
//        不传整个异常。

        log.warn("资源未找到: {}", e.getMessage());
        return Result.error(404,e.getMessage());
    }

    //兜底异常
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleException(Exception e){
        log.error("系统繁忙，请稍后重试",e);
        return Result.error("系统繁忙，请稍后重试");
    }

}
