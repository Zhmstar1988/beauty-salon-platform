package com.beauty.order.feign;

import com.beauty.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * Seata AT 分支: inventory-service
 * 调用 inventory-service 的 InternalController (/Inventory/**)
 */
@FeignClient(name = "inventory", path = "/Inventory")
public interface InventoryClient {

    @PostMapping("/{id}/deduct")
    Result<Void> deductStock(@PathVariable("id") Long id, @RequestParam("qty") int qty);

    @GetMapping("/{id}")
    Result<KucunResp> findById(@PathVariable("id") Long id);

    @lombok.Data
    class KucunResp {
        private Long id;
        private String meirongpinming;
        private Integer kucunyuliang;
        private String leixing;
    }
}