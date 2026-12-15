package com.beauty.catalog.controller;

import com.beauty.common.result.Result;
import com.beauty.catalog.entity.MeirongxiangmuDO;
import com.beauty.catalog.entity.MeirongyongpinDO;
import com.beauty.catalog.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Catalog")
public class CatalogInternalController {
    @Autowired private CatalogService catalogService;

    @GetMapping("/meirongxiangmu/{id}")
    public Result<MeirongxiangmuDO> findXiangmu(@PathVariable Long id) {
        return Result.success(catalogService.findXiangmu(id));
    }

    @GetMapping("/meirongyongpin/{id}")
    public Result<MeirongyongpinDO> findYongpin(@PathVariable Long id) {
        return Result.success(catalogService.findYongpin(id));
    }
}