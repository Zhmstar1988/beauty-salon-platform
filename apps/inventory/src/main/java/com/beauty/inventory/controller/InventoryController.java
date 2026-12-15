package com.beauty.inventory.controller;

import com.beauty.common.result.Result;
import com.beauty.inventory.entity.KucunxinxiDO;
import com.beauty.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/InventoryAdmin")
public class InventoryController {
    @Autowired private InventoryService inventoryService;

    @PostMapping
    public Result<KucunxinxiDO> save(@RequestBody KucunxinxiDO k) {
        return Result.success(inventoryService.save(k));
    }

    @GetMapping("/{id}")
    public Result<KucunxinxiDO> get(@PathVariable Long id) {
        return Result.success(inventoryService.findById(id));
    }
}