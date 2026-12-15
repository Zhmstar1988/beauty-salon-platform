package com.beauty.payment.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("payment_record")
public class PaymentRecordDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("orderid") private String orderid;
    @TableField("paymethod") private String paymethod;
    @TableField("amount") private Float amount;
    @TableField("status") private String status;
    @TableField("transaction_no") private String transactionNo;
    @TableField("userid") private Long userid;
    @TableField("addtime") private LocalDateTime addtime;
}