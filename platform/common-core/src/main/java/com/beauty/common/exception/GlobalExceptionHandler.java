package com.beauty.common.exception;
import com.beauty.common.result.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(BizException.class)
    public Result<Void> handleBiz(BizException e) { log.warn("BizException: {}", e.getMessage()); return Result.fail(e.getCode(), e.getMessage()); }
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<Void> handleIllegal(IllegalArgumentException e) { return Result.fail(400, e.getMessage()); }
    @ExceptionHandler(Exception.class)
    public Result<Void> handleOther(Exception e) { log.error("Unhandled", e); return Result.fail(500, "系统繁忙"); }
}