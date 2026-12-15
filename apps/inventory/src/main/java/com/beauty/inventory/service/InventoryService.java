package com.beauty.inventory.service;

import com.beauty.inventory.entity.KucunxinxiDO;

public interface InventoryService {
    void deductStock(Long id, int qty);
    void addStock(Long id, int qty);
    KucunxinxiDO findById(Long id);
    KucunxinxiDO save(KucunxinxiDO k);
}