package com.beauty.user.service;
import com.beauty.user.entity.HuiyuanDO;
public interface HuiyuanService {
    HuiyuanDO findById(Long id);
    HuiyuanDO findByZhanghao(String zhanghao);
    HuiyuanDO register(HuiyuanDO h);
    HuiyuanDO update(HuiyuanDO h);
    HuiyuanDO charge(Long id, Float amount);
}