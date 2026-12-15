-- staff-service: jishi技师 + qiantai前台
CREATE TABLE IF NOT EXISTS jishi (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  jishigonghao varchar(200) NOT NULL COMMENT '技师工号',
  mima varchar(200) NOT NULL COMMENT '密码',
  jishixingming varchar(200) NOT NULL COMMENT '技师姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  
ianling int(11) DEFAULT NULL COMMENT '年龄',
  lianxidianhua varchar(200) DEFAULT NULL COMMENT '联系电话',
  shenfenzheng varchar(200) DEFAULT NULL COMMENT '身份证',
  zhaopian varchar(200) DEFAULT NULL COMMENT '照片',
  jifen float DEFAULT '0' COMMENT '积分',
  money float DEFAULT '0' COMMENT '余额',
  PRIMARY KEY (id),
  UNIQUE KEY jishigonghao (jishigonghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技师';

CREATE TABLE IF NOT EXISTS qiantai (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  qiantaizhanghao varchar(200) NOT NULL COMMENT '前台账号',
  mima varchar(200) NOT NULL COMMENT '密码',
  qiantaixingming varchar(200) NOT NULL COMMENT '前台姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  
ianling int(11) DEFAULT NULL COMMENT '年龄',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  zhaopian varchar(200) DEFAULT NULL COMMENT '照片',
  jifen float DEFAULT '0' COMMENT '积分',
  money float DEFAULT '0' COMMENT '余额',
  PRIMARY KEY (id),
  UNIQUE KEY qiantaizhanghao (qiantaizhanghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='前台';