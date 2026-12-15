package com.beauty.order.controller;

import com.beauty.common.result.Result;
import com.beauty.order.entity.OrdersDO;
import com.beauty.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/** 内部 Feign 调用入口 — 路径 /Internal/Order/{...} */
@RestController
@RequestMapping("/Internal/Order")
public class OrdersInternalController {
    @Autowired private OrderService orderService;

    @GetMapping("/{orderid}")
    public Result<OrdersDO> findByOrderid(@PathVariable String orderid) {
        return Result.success(orderService.findByOrderid(orderid));
    }
}