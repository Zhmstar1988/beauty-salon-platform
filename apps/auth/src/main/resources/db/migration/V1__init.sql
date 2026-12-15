-- auth-service: token表 + users管理员表
CREATE TABLE IF NOT EXISTS 	oken (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  userid bigint(20) NOT NULL COMMENT '用户id',
  username varchar(100) NOT NULL COMMENT '用户名',
  	ablename varchar(100) DEFAULT NULL COMMENT '表名',
  ole varchar(100) DEFAULT NULL COMMENT '角色',
  	oken varchar(200) NOT NULL COMMENT 'token值',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  expiratedtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_userid (userid),
  KEY idx_token (	oken)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='token表';

CREATE TABLE IF NOT EXISTS users (
  id bigint(20) NOT NULL AUTO_INCREMENT,
  username varchar(100) NOT NULL COMMENT '用户名',
  password varchar(100) NOT NULL COMMENT '密码',
  ole varchar(100) DEFAULT '管理员' COMMENT '角色',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';