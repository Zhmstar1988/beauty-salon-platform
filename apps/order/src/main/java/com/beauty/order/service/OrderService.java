package com.beauty.order.service;

import com.beauty.order.dto.CreateOrderDTO;
import com.beauty.order.entity.OrdersDO;

public interface OrderService {
    OrdersDO createBeautyOrder(CreateOrderDTO dto);
    OrdersDO findByOrderid(String orderid);
    OrdersDO findById(Long id);
    void updateStatus(Long id, String status);
}