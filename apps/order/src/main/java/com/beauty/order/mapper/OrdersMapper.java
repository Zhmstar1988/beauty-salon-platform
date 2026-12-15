package com.beauty.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.order.entity.OrdersDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrdersMapper extends BaseMapper<OrdersDO> {
}