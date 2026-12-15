-- catalog-service: meirongxiangmu美容项目 + meirongyongpin美容用品 (ShardingSphere 4库4表 on meirongxiangmu by id)
CREATE TABLE IF NOT EXISTS meirongxiangmu (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  xiangmumingcheng varchar(200) DEFAULT NULL COMMENT '项目名称',
  xiangmutupian varchar(200) DEFAULT NULL COMMENT '项目图片',
  meirongbuwei varchar(200) DEFAULT NULL COMMENT '美容部位',
  shiyongnianling varchar(200) DEFAULT NULL COMMENT '适用年龄',
  xiangmujiage int(11) DEFAULT NULL COMMENT '项目价格',
  xiangqing longtext COMMENT '详情',
  kaishishijian date DEFAULT NULL COMMENT '开始时间',
  jishigonghao varchar(200) DEFAULT NULL COMMENT '技师工号',
  jishixingming varchar(200) DEFAULT NULL COMMENT '技师姓名',
  lianxidianhua varchar(200) DEFAULT NULL COMMENT '联系电话',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='美容项目';

CREATE TABLE IF NOT EXISTS meirongyongpin (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  meirongpinming varchar(200) DEFAULT NULL COMMENT '美容品名',
  	upian varchar(200) DEFAULT NULL COMMENT '图片',
  leixing varchar(200) DEFAULT NULL COMMENT '类型',
  kucun int(11) DEFAULT NULL COMMENT '库存',
  shiyongfangfa longtext COMMENT '使用方法',
  shiyongnianling varchar(200) DEFAULT NULL COMMENT '适用年龄',
  meirongbuwei varchar(200) DEFAULT NULL COMMENT '美容部位',
  meironggongxiao longtext COMMENT '美容功效',
  jifen int(11) DEFAULT '-1' COMMENT '积分',
  price float NOT NULL COMMENT '价格',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='美容用品';