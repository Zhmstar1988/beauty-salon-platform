package com.beauty.payment.service;
import com.beauty.payment.entity.PaymentRecordDO;

public interface PaymentService {
    PaymentRecordDO createPayment(PaymentRecordDO p);
    PaymentRecordDO refund(String orderid);
    PaymentRecordDO findByOrderid(String orderid);
}