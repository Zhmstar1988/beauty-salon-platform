package com.beauty.catalog.service.impl;

import com.beauty.common.exception.BizException;
import com.beauty.catalog.entity.MeirongxiangmuDO;
import com.beauty.catalog.entity.MeirongyongpinDO;
import com.beauty.catalog.mapper.MeirongxiangmuMapper;
import com.beauty.catalog.mapper.MeirongyongpinMapper;
import com.beauty.catalog.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/** Seata AT 参与者: 价格校验 — 查询是只读，但 Seata AT 仍需要 @Transactional 参与分支 */
@Service
public class CatalogServiceImpl implements CatalogService {

    @Autowired private MeirongxiangmuMapper xiangmuMapper;
    @Autowired private MeirongyongpinMapper yongpinMapper;

    @Override
    @Transactional(readOnly = true)
    public MeirongxiangmuDO findXiangmu(Long id) {
        MeirongxiangmuDO x = xiangmuMapper.selectById(id);
        if (x == null) throw BizException.of("美容项目不存在 id=" + id);
        return x;
    }

    @Override
    @Transactional(readOnly = true)
    public MeirongyongpinDO findYongpin(Long id) {
        MeirongyongpinDO y = yongpinMapper.selectById(id);
        if (y == null) throw BizException.of("美容用品不存在 id=" + id);
        if (y.getPrice() == null || y.getPrice() <= 0) {
            throw BizException.of("美容用品价格异常 id=" + id);
        }
        return y;
    }

    @Override
    @Transactional
    public MeirongxiangmuDO saveXiangmu(MeirongxiangmuDO x) {
        if (x.getXiangmumingcheng() == null || x.getXiangmumingcheng().isBlank()) {
            throw BizException.of("项目名称不能为空");
        }
        if (x.getXiangmujiage() == null || x.getXiangmujiage() < 0) {
            throw BizException.of("项目价格不能为负");
        }
        if (x.getId() == null) {
            x.setAddtime(LocalDateTime.now());
            xiangmuMapper.insert(x);
        } else {
            xiangmuMapper.updateById(x);
        }
        return x;
    }

    @Override
    @Transactional
    public MeirongyongpinDO saveYongpin(MeirongyongpinDO y) {
        if (y.getMeirongpinming() == null || y.getMeirongpinming().isBlank()) {
            throw BizException.of("美容品名不能为空");
        }
        if (y.getPrice() == null || y.getPrice() <= 0) {
            throw BizException.of("价格必须 > 0");
        }
        if (y.getId() == null) {
            y.setAddtime(LocalDateTime.now());
            yongpinMapper.insert(y);
        } else {
            yongpinMapper.updateById(y);
        }
        return y;
    }
}