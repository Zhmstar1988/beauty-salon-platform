package com.beauty.inventory.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.beauty.inventory.entity.KucunxinxiDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface KucunxinxiMapper extends BaseMapper<KucunxinxiDO> {
    /** 原子扣减库存 — WHERE kucunyuliang >= qty 防止超卖 */
    @Update("UPDATE kucunxinxi SET kucunyuliang = kucunyuliang - #{qty} WHERE id = #{id} AND kucunyuliang >= #{qty}")
    int deductStock(@Param("id") Long id, @Param("qty") int qty);

    /** 原子增加库存 */
    @Update("UPDATE kucunxinxi SET kucunyuliang = kucunyuliang + #{qty} WHERE id = #{id}")
    int addStock(@Param("id") Long id, @Param("qty") int qty);
}