package com.beauty.reporting;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;

/**
 * ClickHouse MergeTree + 3 聚合 Cron Excel 导出
 * 骨架已就绪，业务实现见架构文档 docs/architecture/
 */
@RestController
@RequestMapping("/Health")
public class HealthStubController {
    @Value("${spring.application.name}")
    private String appName;

    @GetMapping
    public String health() {
        return appName + " OK @ " + java.time.LocalDateTime.now();
    }
}