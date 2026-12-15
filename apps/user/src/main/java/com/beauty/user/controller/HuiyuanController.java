package com.beauty.user.controller;
import com.beauty.common.result.Result;
import com.beauty.user.entity.HuiyuanDO;
import com.beauty.user.service.HuiyuanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Huiyuan")
public class HuiyuanController {
    @Autowired private HuiyuanService huiyuanService;

    @PostMapping("/register")
    public Result<HuiyuanDO> register(@RequestBody HuiyuanDO h) {
        return Result.success(huiyuanService.register(h));
    }

    @GetMapping("/{id}")
    public Result<HuiyuanDO> get(@PathVariable Long id) {
        return Result.success(huiyuanService.findById(id));
    }

    @PostMapping
    public Result<HuiyuanDO> update(@RequestBody HuiyuanDO h) {
        return Result.success(huiyuanService.update(h));
    }

    @PostMapping("/{id}/charge")
    public Result<HuiyuanDO> charge(@PathVariable Long id, @RequestParam Float amount) {
        return Result.success(huiyuanService.charge(id, amount));
    }
}