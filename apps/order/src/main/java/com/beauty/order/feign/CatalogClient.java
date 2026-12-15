package com.beauty.order.feign;

import com.beauty.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * Seata AT 分支: catalog-service — 价格校验
 */
@FeignClient(name = "catalog", path = "/Catalog")
public interface CatalogClient {

    @GetMapping("/meirongxiangmu/{id}")
    Result<XiangmuResp> findXiangmu(@PathVariable("id") Long id);

    @GetMapping("/meirongyongpin/{id}")
    Result<YongpinResp> findYongpin(@PathVariable("id") Long id);

    @lombok.Data
    class XiangmuResp {
        private Long id;
        private String xiangmumingcheng;
        private Integer xiangmujiage;
    }
    @lombok.Data
    class YongpinResp {
        private Long id;
        private String meirongpinming;
        private Float price;
        private Integer kucun;
    }
}