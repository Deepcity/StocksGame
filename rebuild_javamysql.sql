-- 重新创建数据库
DROP DATABASE IF EXISTS `JavaMysql`;
CREATE DATABASE `JavaMysql` CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `JavaMysql`;

-- 账户表：login
DROP TABLE IF EXISTS `login`;
CREATE TABLE `login` (
  `username` varchar(20) NOT NULL,
  `password` varchar(100) NOT NULL,
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 游戏数据表：gamedata
DROP TABLE IF EXISTS `gamedata`;
CREATE TABLE `gamedata` (
  `username` varchar(20) NOT NULL,
  `balance` double DEFAULT 0,
  `remain`  double DEFAULT 0,
  PRIMARY KEY (`username`),
  CONSTRAINT `fk_gamedata_login`
    FOREIGN KEY (`username`) REFERENCES `login` (`username`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 资产表：asset
-- 代码中使用列名：university, house, car, finalTar, firms, debuff, organization
DROP TABLE IF EXISTS `asset`;
CREATE TABLE `asset` (
  `username`    varchar(20) NOT NULL,
  `university`  tinyint(1)  NOT NULL DEFAULT 0,
  `house`       tinyint(1)  NOT NULL DEFAULT 0,
  `car`         tinyint(1)  NOT NULL DEFAULT 0,
  `finalTar`    tinyint(1)  NOT NULL DEFAULT 0,
  `firms`       tinyint(1)  NOT NULL DEFAULT 0,
  `debuff`      tinyint(1)  NOT NULL DEFAULT 0,
  `organization` tinyint(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`username`),
  CONSTRAINT `fk_asset_login`
    FOREIGN KEY (`username`) REFERENCES `login` (`username`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 收入来源表：source
-- 代码中使用列名：frombank, fromstock, fromself, fromasset, fromaomen
DROP TABLE IF EXISTS `source`;
CREATE TABLE `source` (
  `username`  varchar(20) NOT NULL,
  `frombank`  double      NOT NULL DEFAULT 0,
  `fromstock` double      NOT NULL DEFAULT 0,
  `fromself`  double      NOT NULL DEFAULT 0,
  `fromasset` double      NOT NULL DEFAULT 0,
  `fromaomen` double      NOT NULL DEFAULT 0,
  PRIMARY KEY (`username`),
  CONSTRAINT `fk_source_login`
    FOREIGN KEY (`username`) REFERENCES `login` (`username`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 设置表：setting
-- 代码中使用列名：gaojinrate, rate, initF
DROP TABLE IF EXISTS `setting`;
CREATE TABLE `setting` (
  `username`   varchar(20) NOT NULL,
  `gaojinrate` double      NOT NULL DEFAULT 0.4
  `rate`       double      NOT NULL DEFAULT 0.05,
  `initF`      double      NOT NULL DEFAULT 10000.00,
  PRIMARY KEY (`username`),
  CONSTRAINT `fk_setting_login`
    FOREIGN KEY (`username`) REFERENCES `login` (`username`)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 可选：插入一个测试账户
-- INSERT INTO `login` (`username`, `password`) VALUES ('test', '123456');
-- INSERT INTO `gamedata` (`username`, `balance`, `remain`) VALUES ('test', 0, 0);
-- INSERT INTO `asset` (`username`) VALUES ('test');
-- INSERT INTO `source` (`username`) VALUES ('test');
-- INSERT INTO `setting` (`username`) VALUES ('test');