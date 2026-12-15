-- order-service: orders订单 (Seata AT coordinator + yonghuyuyuexinxi预约 + huiyuanyuyuexinxi会员预约 + cart购物车 + storeup收藏)
CREATE TABLE IF NOT EXISTS orders (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  orderid varchar(200) NOT NULL COMMENT '订单编号',
  	ablename varchar(200) DEFAULT 'meirongyongpin' COMMENT '商品表名',
  userid bigint(20) NOT NULL COMMENT '用户id',
  goodid bigint(20) NOT NULL COMMENT '商品id',
  goodname varchar(200) DEFAULT NULL COMMENT '商品名称',
  picture varchar(200) DEFAULT NULL COMMENT '商品图片',
  uynumber int(11) NOT NULL COMMENT '购买数量',
  price float NOT NULL DEFAULT '0' COMMENT '价格/积分',
  discountprice float DEFAULT '0' COMMENT '折扣价格',
  	otal float NOT NULL DEFAULT '0' COMMENT '总价格/总积分',
  discounttotal float DEFAULT '0' COMMENT '折扣总价格',
  	ype int(11) DEFAULT '1' COMMENT '支付类型',
  status varchar(200) DEFAULT 'pending' COMMENT '状态: pending/payed/completed/refunded',
  ddress varchar(200) DEFAULT NULL COMMENT '地址',
  	el varchar(200) DEFAULT NULL COMMENT '电话',
  consignee varchar(200) DEFAULT NULL COMMENT '收货人',
  PRIMARY KEY (id),
  UNIQUE KEY orderid (orderid),
  KEY idx_userid (userid),
  KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单';

CREATE TABLE IF NOT EXISTS yonghuyuyuexinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  xiangmumingcheng varchar(200) DEFAULT NULL COMMENT '项目名称',
  zhanghao varchar(200) DEFAULT NULL COMMENT '账号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  zhaopian varchar(200) DEFAULT NULL COMMENT '照片',
  yuyueshijian datetime DEFAULT NULL COMMENT '预约时间',
  yuyuexiangqing varchar(200) DEFAULT NULL COMMENT '预约详情',
  zhidingjishi varchar(200) DEFAULT NULL COMMENT '指定技师',
  sfsh varchar(200) DEFAULT '否' COMMENT '是否审核',
  shhf longtext COMMENT '审核回复',
  userid bigint(20) DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (id),
  KEY idx_userid (userid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户预约信息';

CREATE TABLE IF NOT EXISTS huiyuanyuyuexinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  xiangmumingcheng varchar(200) DEFAULT NULL COMMENT '项目名称',
  huiyuanzhanghao varchar(200) DEFAULT NULL COMMENT '会员账号',
  huiyuanxingming varchar(200) DEFAULT NULL COMMENT '会员姓名',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  zhaopian varchar(200) DEFAULT NULL COMMENT '照片',
  yuyueshijian datetime DEFAULT NULL COMMENT '预约时间',
  yuyuexiangqing varchar(200) DEFAULT NULL COMMENT '预约详情',
  zhidingjishi varchar(200) DEFAULT NULL COMMENT '指定技师',
  sfsh varchar(200) DEFAULT '否' COMMENT '是否审核',
  shhf longtext COMMENT '审核回复',
  userid bigint(20) DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (id),
  KEY idx_userid (userid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会员预约信息';

CREATE TABLE IF NOT EXISTS cart (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  	ablename varchar(200) DEFAULT 'meirongyongpin' COMMENT '商品表名',
  userid bigint(20) NOT NULL COMMENT '用户id',
  goodid bigint(20) NOT NULL COMMENT '商品id',
  goodname varchar(200) DEFAULT NULL COMMENT '商品名称',
  picture varchar(200) DEFAULT NULL COMMENT '图片',
  uynumber int(11) NOT NULL COMMENT '购买数量',
  price float DEFAULT NULL COMMENT '单价',
  discountprice float DEFAULT NULL COMMENT '会员价',
  PRIMARY KEY (id),
  KEY idx_userid (userid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

CREATE TABLE IF NOT EXISTS storeup (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  userid bigint(20) NOT NULL COMMENT '用户id',
  efid bigint(20) NOT NULL COMMENT '关联id',
  	ablename varchar(200) DEFAULT NULL COMMENT '表名',
  
ame varchar(200) DEFAULT NULL COMMENT '名称',
  picture varchar(200) DEFAULT NULL COMMENT '图片',
  	ype varchar(200) DEFAULT '1' COMMENT '类型',
  PRIMARY KEY (id),
  KEY idx_userid_refid (userid, efid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';