package com.beauty.user.service.impl;

import com.beauty.common.exception.BizException;
import com.beauty.user.entity.HuiyuanDO;
import com.beauty.user.mapper.HuiyuanMapper;
import com.beauty.user.service.HuiyuanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/** Gap3: 真实业务逻辑迁移 — 账号唯一性校验, 密码非空, 余额不能为负 */
@Service
public class HuiyuanServiceImpl implements HuiyuanService {

    @Autowired private HuiyuanMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public HuiyuanDO findById(Long id) {
        HuiyuanDO h = mapper.selectById(id);
        if (h == null) throw BizException.of("会员不存在 id=" + id);
        return h;
    }

    @Override
    @Transactional(readOnly = true)
    public HuiyuanDO findByZhanghao(String zhanghao) {
        return mapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<HuiyuanDO>()
                        .eq("huiyuanzhanghao", zhanghao)
        );
    }

    @Override
    @Transactional
    public HuiyuanDO register(HuiyuanDO h) {
        // 业务校验 — 账号非空且唯一
        if (h.getHuiyuanzhanghao() == null || h.getHuiyuanzhanghao().isBlank()) {
            throw BizException.of("会员账号不能为空");
        }
        if (h.getMima() == null || h.getMima().isBlank()) {
            throw BizException.of("密码不能为空");
        }
        long exist = mapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<HuiyuanDO>()
                        .eq("huiyuanzhanghao", h.getHuiyuanzhanghao())
        );
        if (exist > 0) throw BizException.of("会员账号已存在: " + h.getHuiyuanzhanghao());

        h.setJifen(h.getJifen() != null ? h.getJifen() : 0f);
        h.setMoney(h.getMoney() != null ? h.getMoney() : 0f);
        h.setAddtime(LocalDateTime.now());
        mapper.insert(h);
        return h;
    }

    @Override
    @Transactional
    public HuiyuanDO update(HuiyuanDO h) {
        HuiyuanDO existed = mapper.selectById(h.getId());
        if (existed == null) throw BizException.of("会员不存在 id=" + h.getId());
        if (h.getMoney() != null && h.getMoney() < 0) {
            throw BizException.of("余额不能为负");
        }
        mapper.updateById(h);
        return mapper.selectById(h.getId());
    }

    @Override
    @Transactional
    public HuiyuanDO charge(Long id, Float amount) {
        HuiyuanDO h = mapper.selectById(id);
        if (h == null) throw BizException.of("会员不存在 id=" + id);
        if (amount == null || amount <= 0) throw BizException.of("充值金额必须 > 0");
        h.setMoney((h.getMoney() == null ? 0f : h.getMoney()) + amount);
        mapper.updateById(h);
        return h;
    }
}