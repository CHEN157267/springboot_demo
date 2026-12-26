-- demo_db 建库建表（MySQL 8.0，端口 3307）
-- 用法：mysql -h 127.0.0.1 -P 3307 -u root -p < schema.sql

CREATE DATABASE IF NOT EXISTS `demo_db`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;

USE `demo_db`;

CREATE TABLE IF NOT EXISTS `user` (
  `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键，自增',
  `username`    varchar(50)  NOT NULL                COMMENT '用户名',
  `password`    varchar(100) NOT NULL                COMMENT '密码（BCrypt 哈希）',
  `create_time` datetime     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 说明：
-- 1. password 存的是 BCrypt 哈希（60 字符），不是明文；schema.sql 不预置账号，需要时用 POST /user/add 创建。
-- 2. uk_username 唯一索引：并发注册同名时由数据库兜底 → DuplicateKeyException → 409。
-- 3. create_time 默认 CURRENT_TIMESTAMP；实体 createTime 不传时由数据库填。
