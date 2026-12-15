-- inventory-service: kucunxinxi库存 (2库8表 + Seata AT undo_log)
CREATE TABLE IF NOT EXISTS kucunxinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  meirongpinming varchar(200) DEFAULT NULL COMMENT '美容品名',
  	ongjishijian datetime DEFAULT NULL COMMENT '统计时间',
  kucunyuliang int(11) DEFAULT NULL COMMENT '库存余量',
  leixing varchar(200) DEFAULT NULL COMMENT '类型',
  zhaopian varchar(200) DEFAULT NULL COMMENT '照片',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存信息';