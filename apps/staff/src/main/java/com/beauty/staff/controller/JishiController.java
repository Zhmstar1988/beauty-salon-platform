package com.beauty.staff.controller;
import com.beauty.common.result.Result;
import com.beauty.staff.entity.JishiDO;
import com.beauty.staff.service.JishiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Jishi")
public class JishiController {
    @Autowired private JishiService jishiService;

    @PostMapping("/register")
    public Result<JishiDO> register(@RequestBody JishiDO j) {
        return Result.success(jishiService.register(j));
    }

    @GetMapping("/{id}")
    public Result<JishiDO> get(@PathVariable Long id) {
        return Result.success(jishiService.findById(id));
    }

    @PostMapping
    public Result<JishiDO> update(@RequestBody JishiDO j) {
        return Result.success(jishiService.update(j));
    }
}