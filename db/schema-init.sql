-- ==============================================================
-- Beauty Salon Platform — 全量 Schema 初始化
-- 12 业务库 + seata undo_log + 配置库
-- 原始 pinyin 表名（与 legacy db.sql 保持一致）
-- ==============================================================

CREATE DATABASE IF NOT EXISTS beauty_platform DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS beauty_seata    DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS beauty_report   DEFAULT CHARSET utf8mb4;
CREATE DATABASE IF NOT EXISTS xxl_job         DEFAULT CHARSET utf8mb4;

USE beauty_platform;

-- 直接复用各服务 Flyway V1__init.sql 的 CREATE TABLE
-- 每个服务启动时 Flyway 会自动迁移，此文件仅供手动初始化参考

-- Seata undo_log
CREATE TABLE IF NOT EXISTS undo_log (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    branch_id BIGINT UNSIGNED NOT NULL,
    xid VARCHAR(128) NOT NULL,
    context VARCHAR(128) NOT NULL,
    rollback_info BLOB NOT NULL,
    log_status INT NOT NULL,
    log_created DATETIME NOT NULL,
    log_modified DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY ux_branch_id (branch_id),
    KEY idx_xid (xid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;