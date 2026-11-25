-- ============================================================
--  图书馆管理系统 —— 建库建表脚本
--  目标环境：MySQL 8.0.31（本机版本，utf8mb4）
--  执行方式（在项目根目录）：
--      mysql -u root -p < src\main\resources\db\schema.sql
--  或在 IDEA 的 Database 工具窗口里整段执行
-- ============================================================

-- 注意：下面这行会删掉同名的 library 库，第一次建库没问题；
--       如果库里已经有数据，执行前请把这行注释掉（在前面加 --）
DROP DATABASE IF EXISTS library;

CREATE DATABASE library
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_0900_ai_ci;

USE library;

-- ------------------------------------------------------------
-- 三张表对应三个实体：Book / Magazine / Dvd
-- 公共字段（id、title、status、borrow_date、due_date）在每张表里各存一份，
-- 因为它们是三张独立的表，不需要外键关联。
-- ------------------------------------------------------------

-- ============================ 图书 ============================
CREATE TABLE book (
    id           VARCHAR(10)  NOT NULL                 COMMENT '编号，如 BK0001',
    title        VARCHAR(100) NOT NULL                 COMMENT '书名',
    author       VARCHAR(50)  NOT NULL                 COMMENT '作者',
    isbn         VARCHAR(20)  NOT NULL DEFAULT '未知'   COMMENT 'ISBN，未知时填“未知”',
    status       VARCHAR(20)  NOT NULL DEFAULT 'AVAILABLE'
                 COMMENT '状态：AVAILABLE=可借 / BORROWED=已借出 / LOST=已丢失',
    borrow_date  DATE         NULL                     COMMENT '借出日期，未借出为 NULL',
    due_date     DATE         NULL                     COMMENT '应还日期，未借出为 NULL',
    renew_count  TINYINT      NOT NULL DEFAULT 0       COMMENT '已续借次数，上限见 Renewable.MAX_RENEW_TIMES',
    PRIMARY KEY (id),
    KEY idx_book_status (status),
    KEY idx_book_due_date (due_date),
    CONSTRAINT chk_book_status CHECK (status IN ('AVAILABLE', 'BORROWED', 'LOST'))
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci
  COMMENT = '图书';

-- ============================ 期刊 ============================
CREATE TABLE magazine (
    id           VARCHAR(10)  NOT NULL                 COMMENT '编号，如 MG0001',
    title        VARCHAR(100) NOT NULL                 COMMENT '期刊名',
    issue        CHAR(7)      NOT NULL                 COMMENT '期号，格式 yyyy-MM，如 2026-11',
    status       VARCHAR(20)  NOT NULL DEFAULT 'AVAILABLE'
                 COMMENT '状态：AVAILABLE / BORROWED / LOST',
    borrow_date  DATE         NULL                     COMMENT '借出日期',
    due_date     DATE         NULL                     COMMENT '应还日期',
    PRIMARY KEY (id),
    KEY idx_magazine_status (status),
    KEY idx_magazine_issue (issue),
    CONSTRAINT chk_magazine_status CHECK (status IN ('AVAILABLE', 'BORROWED', 'LOST'))
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci
  COMMENT = '期刊';

-- ============================ 光盘 ============================
CREATE TABLE dvd (
    id           VARCHAR(10)  NOT NULL                 COMMENT '编号，如 DV0001',
    title        VARCHAR(100) NOT NULL                 COMMENT '光盘名',
    minutes      INT          NOT NULL                 COMMENT '时长（分钟），必须大于 0',
    status       VARCHAR(20)  NOT NULL DEFAULT 'AVAILABLE'
                 COMMENT '状态：AVAILABLE / BORROWED / LOST',
    borrow_date  DATE         NULL                     COMMENT '借出日期',
    due_date     DATE         NULL                     COMMENT '应还日期',
    PRIMARY KEY (id),
    KEY idx_dvd_status (status),
    CONSTRAINT chk_dvd_status CHECK (status IN ('AVAILABLE', 'BORROWED', 'LOST')),
    CONSTRAINT chk_dvd_minutes CHECK (minutes > 0)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci
  COMMENT = '光盘';

-- ------------------------------------------------------------
-- 可选：样例数据（想先看效果就取消注释）
-- 注意：Java 里的编号计数器是从 0 开始的，插了 BK0001 之后，
--       程序再生成编号会撞主键。两个办法：
--       1) 先别插，让程序自己生成；
--       2) 插了之后，把库里的最大序号同步给程序（后面接 service 时处理）。
-- ------------------------------------------------------------
-- INSERT INTO book (id, title, author, isbn) VALUES
--     ('BK0001', 'Java 核心技术 卷 I', 'Cay S. Horstmann', '9787111636663'),
--     ('BK0002', '深入理解 Java 虚拟机', '周志明', '9787111641247');
--
-- INSERT INTO magazine (id, title, issue) VALUES
--     ('MG0001', '程序员', '2026-10');
--
-- INSERT INTO dvd (id, title, minutes) VALUES
--     ('DV0001', 'Java 编程思想配套视频', 120);

-- ------------------------------------------------------------
-- 验证：执行完可以跑这两句看看
-- ------------------------------------------------------------
-- SHOW TABLES;
-- DESC book;
