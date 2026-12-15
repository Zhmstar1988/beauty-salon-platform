package com.beauty.catalog.controller;

import com.beauty.common.result.Result;
import com.beauty.catalog.entity.MeirongxiangmuDO;
import com.beauty.catalog.entity.MeirongyongpinDO;
import com.beauty.catalog.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/CatalogAdmin")
public class CatalogController {
    @Autowired private CatalogService catalogService;

    @PostMapping("/xiangmu")
    public Result<MeirongxiangmuDO> saveXiangmu(@RequestBody MeirongxiangmuDO x) {
        return Result.success(catalogService.saveXiangmu(x));
    }

    @PostMapping("/yongpin")
    public Result<MeirongyongpinDO> saveYongpin(@RequestBody MeirongyongpinDO y) {
        return Result.success(catalogService.saveYongpin(y));
    }
}