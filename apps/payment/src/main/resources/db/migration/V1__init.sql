-- payment-service: 对账流水表 (Seata AT participant)
CREATE TABLE IF NOT EXISTS payment_record (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  orderid varchar(200) NOT NULL COMMENT '订单编号',
  paymethod varchar(50) NOT NULL COMMENT '支付方式: alipay/wechat/member_balance',
  mount float NOT NULL COMMENT '金额',
  status varchar(50) NOT NULL DEFAULT 'pending' COMMENT 'pending/success/failed/refunded',
  	ransaction_no varchar(200) DEFAULT NULL COMMENT '第三方流水号',
  userid bigint(20) DEFAULT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY orderid (orderid),
  KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='支付记录';