package com.beauty.staff.service.impl;

import com.beauty.common.exception.BizException;
import com.beauty.staff.entity.JishiDO;
import com.beauty.staff.mapper.JishiMapper;
import com.beauty.staff.service.JishiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/** Gap3: 真实业务逻辑迁移 — 技师工号唯一性校验, 密码非空 */
@Service
public class JishiServiceImpl implements JishiService {
    @Autowired private JishiMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public JishiDO findById(Long id) {
        JishiDO j = mapper.selectById(id);
        if (j == null) throw BizException.of("技师不存在 id=" + id);
        return j;
    }

    @Override
    @Transactional(readOnly = true)
    public JishiDO findByGonghao(String gonghao) {
        return mapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<JishiDO>()
                        .eq("jishigonghao", gonghao)
        );
    }

    @Override
    @Transactional
    public JishiDO register(JishiDO j) {
        if (j.getJishigonghao() == null || j.getJishigonghao().isBlank()) {
            throw BizException.of("技师工号不能为空");
        }
        if (j.getMima() == null || j.getMima().isBlank()) {
            throw BizException.of("密码不能为空");
        }
        long exist = mapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<JishiDO>()
                        .eq("jishigonghao", j.getJishigonghao())
        );
        if (exist > 0) throw BizException.of("技师工号已存在: " + j.getJishigonghao());

        j.setJifen(j.getJifen() != null ? j.getJifen() : 0f);
        j.setMoney(j.getMoney() != null ? j.getMoney() : 0f);
        j.setAddtime(LocalDateTime.now());
        mapper.insert(j);
        return j;
    }

    @Override
    @Transactional
    public JishiDO update(JishiDO j) {
        if (mapper.selectById(j.getId()) == null) throw BizException.of("技师不存在");
        mapper.updateById(j);
        return mapper.selectById(j.getId());
    }
}