package com.beauty.inventory.controller;

import com.beauty.common.result.Result;
import com.beauty.inventory.entity.KucunxinxiDO;
import com.beauty.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/** Seata AT 分支入口 — 路径匹配 order-service Feign path */
@RestController
@RequestMapping("/Inventory")
public class InventoryInternalController {

    @Autowired private InventoryService inventoryService;

    @PostMapping("/{id}/deduct")
    public Result<Void> deductStock(@PathVariable Long id, @RequestParam int qty) {
        inventoryService.deductStock(id, qty);  // @Transactional → Seata AT 分支
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<KucunxinxiDO> findById(@PathVariable Long id) {
        return Result.success(inventoryService.findById(id));
    }
}