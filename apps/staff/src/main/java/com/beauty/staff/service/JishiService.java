package com.beauty.staff.service;
import com.beauty.staff.entity.JishiDO;
public interface JishiService {
    JishiDO findById(Long id);
    JishiDO findByGonghao(String gonghao);
    JishiDO register(JishiDO j);
    JishiDO update(JishiDO j);
}