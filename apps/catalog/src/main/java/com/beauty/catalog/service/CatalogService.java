package com.beauty.catalog.service;
import com.beauty.catalog.entity.MeirongxiangmuDO;
import com.beauty.catalog.entity.MeirongyongpinDO;

public interface CatalogService {
    MeirongxiangmuDO findXiangmu(Long id);
    MeirongyongpinDO findYongpin(Long id);
    MeirongxiangmuDO saveXiangmu(MeirongxiangmuDO x);
    MeirongyongpinDO saveYongpin(MeirongyongpinDO y);
}