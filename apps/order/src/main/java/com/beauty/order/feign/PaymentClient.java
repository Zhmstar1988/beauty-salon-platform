package com.beauty.order.feign;

import com.beauty.common.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * Seata AT 分支: payment-service — 创建支付记录
 */
@FeignClient(name = "payment", path = "/Payment")
public interface PaymentClient {

    @PostMapping("/create")
    Result<PaymentResp> createPayment(@RequestBody PaymentReq req);

    @lombok.Data
    class PaymentReq {
        private String orderid;
        private String paymethod;
        private Float amount;
        private Long userid;
    }
    @lombok.Data
    class PaymentResp {
        private String orderid;
        private String status;
    }
}