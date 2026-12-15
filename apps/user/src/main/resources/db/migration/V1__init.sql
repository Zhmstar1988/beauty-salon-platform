-- user-service: putongyonghu普通用户 + huiyuan会员 + meirongbuwei美容部位 + address地址
CREATE TABLE IF NOT EXISTS putongyonghu (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  zhanghao varchar(200) NOT NULL COMMENT '账号',
  mima varchar(200) NOT NULL COMMENT '密码',
  xingming varchar(200) NOT NULL COMMENT '姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  
ianling int(11) DEFAULT NULL COMMENT '年龄',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  shenfenzheng varchar(200) DEFAULT NULL COMMENT '身份证',
  zhaopian varchar(200) DEFAULT NULL COMMENT '照片',
  jifen float DEFAULT '0' COMMENT '积分',
  money float DEFAULT '0' COMMENT '余额',
  PRIMARY KEY (id),
  UNIQUE KEY zhanghao (zhanghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='普通用户';

CREATE TABLE IF NOT EXISTS huiyuan (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  huiyuanzhanghao varchar(200) NOT NULL COMMENT '会员账号',
  mima varchar(200) NOT NULL COMMENT '密码',
  huiyuanxingming varchar(200) NOT NULL COMMENT '会员姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  
ianling int(11) DEFAULT NULL COMMENT '年龄',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  shenfenzheng varchar(200) DEFAULT NULL COMMENT '身份证',
  	ouxiang varchar(200) DEFAULT NULL COMMENT '头像',
  jifen float DEFAULT '0' COMMENT '积分',
  money float DEFAULT '0' COMMENT '余额',
  PRIMARY KEY (id),
  UNIQUE KEY huiyuanzhanghao (huiyuanzhanghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会员';

CREATE TABLE IF NOT EXISTS meirongbuwei (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  meirongbuwei varchar(200) DEFAULT NULL COMMENT '美容部位',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='美容部位';

CREATE TABLE IF NOT EXISTS ddress (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  userid bigint(20) NOT NULL COMMENT '用户id',
  ddress varchar(200) NOT NULL COMMENT '地址',
  
ame varchar(200) NOT NULL COMMENT '收货人',
  phone varchar(200) NOT NULL COMMENT '电话',
  isdefault varchar(200) NOT NULL COMMENT '是否默认地址',
  PRIMARY KEY (id),
  KEY idx_userid (userid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址';