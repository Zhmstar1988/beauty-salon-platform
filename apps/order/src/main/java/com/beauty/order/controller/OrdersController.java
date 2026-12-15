package com.beauty.order.controller;

import com.beauty.common.result.Result;
import com.beauty.order.dto.CreateOrderDTO;
import com.beauty.order.entity.OrdersDO;
import com.beauty.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.time.Instant;

@RestController
@RequestMapping("/Order")
public class OrdersController {

    @Autowired private OrderService orderService;

    @PostMapping("/create")
    public Result<OrdersDO> create(@RequestBody CreateOrderDTO dto) {
        // 生成雪花订单号 (YYMMddHHmmss + 10位)
        if (dto.getOrderid() == null || dto.getOrderid().isBlank()) {
            String ts = Instant.now().toString().replace("-","").substring(2,14);
            dto.setOrderid(ts + System.currentTimeMillis() % 100000000L);
        }
        return Result.success(orderService.createBeautyOrder(dto));
    }

    @GetMapping("/{orderid}")
    public Result<OrdersDO> get(@PathVariable("orderid") String orderid) {
        return Result.success(orderService.findByOrderid(orderid));
    }

    @PostMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam String status) {
        orderService.updateStatus(id, status);
        return Result.success();
    }
}