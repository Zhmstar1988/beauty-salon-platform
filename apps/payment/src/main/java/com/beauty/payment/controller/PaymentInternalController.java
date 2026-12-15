package com.beauty.payment.controller;

import com.beauty.common.result.Result;
import com.beauty.order.feign.PaymentClient.PaymentReq;
import com.beauty.payment.entity.PaymentRecordDO;
import com.beauty.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Payment")
public class PaymentInternalController {
    @Autowired private PaymentService paymentService;

    @PostMapping("/create")
    public Result<com.beauty.order.feign.PaymentClient.PaymentResp> create(@RequestBody PaymentReq req) {
        PaymentRecordDO p = new PaymentRecordDO();
        p.setOrderid(req.getOrderid());
        p.setPaymethod(req.getPaymethod());
        p.setAmount(req.getAmount());
        p.setUserid(req.getUserid());
        PaymentRecordDO saved = paymentService.createPayment(p);
        com.beauty.order.feign.PaymentClient.PaymentResp resp = new com.beauty.order.feign.PaymentClient.PaymentResp();
        resp.setOrderid(saved.getOrderid());
        resp.setStatus(saved.getStatus());
        return Result.success(resp);
    }
}