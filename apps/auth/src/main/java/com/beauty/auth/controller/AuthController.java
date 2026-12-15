package com.beauty.auth.controller;

import com.beauty.common.exception.BizException;
import com.beauty.common.result.Result;
import com.beauty.auth.service.impl.JwtAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * auth-service 登录入口 — 支持 3 种角色 (会员 / 技师 / 前台)
 * 实际集成时分别调 user-service / staff-service Feign 校验密码
 */
@RestController
@RequestMapping("/Auth")
public class AuthController {

    @Autowired private JwtAuthService jwtAuthService;

    /** LoginRequest: { account, password, role(huiyuan|jishi|qiantai) } */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> req) {
        String account = req.get("account");
        String password = req.get("password");
        String role = req.get("role");

        if (account == null || password == null || role == null) {
            throw BizException.of("账号/密码/角色不能为空");
        }
        if (!java.util.Set.of("huiyuan", "jishi", "qiantai").contains(role)) {
            throw BizException.of("角色无效");
        }

        // Mock 校验 — 实际调 user-service / staff-service Feign 查 DB
        String mockUserId = switch (role) {
            case "huiyuan" -> "21";
            case "jishi"   -> "31";
            case "qiantai" -> "41";
            default        -> throw BizException.of("未知角色");
        };

        // 简单 mock 密码校验
        if (!"123456".equals(password)) throw BizException.of("账号或密码错误");

        String token = jwtAuthService.generateToken(mockUserId, role, account);
        Map<String, Object> resp = new HashMap<>();
        resp.put("token", token);
        resp.put("userId", mockUserId);
        resp.put("role", role);
        resp.put("username", account);
        return Result.success("登录成功", resp);
    }

    @PostMapping("/register")
    public Result<Map<String, Object>> register(@RequestBody Map<String, String> req) {
        // Mock — 实际调 user-service Feign register
        Map<String, Object> resp = new HashMap<>();
        resp.put("userId", System.currentTimeMillis());
        resp.put("role", req.getOrDefault("role", "huiyuan"));
        return Result.success("注册成功", resp);
    }
}