-- =============================================
-- x-form 表单初始工程 - 数据库初始化脚本
-- =============================================

CREATE DATABASE IF NOT EXISTS x_form
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_general_ci;

USE x_form;

-- 表单主表
CREATE TABLE IF NOT EXISTS x_form (
    form_id      BIGINT       NOT NULL AUTO_INCREMENT COMMENT '表单ID',
    form_name    VARCHAR(100) NOT NULL                COMMENT '表单名称',
    form_desc    VARCHAR(500) DEFAULT NULL             COMMENT '表单描述',
    status       CHAR(1)      NOT NULL DEFAULT '0'    COMMENT '状态：0-草稿 1-已发布 2-已归档 9-已删除',
    version      INT          NOT NULL DEFAULT 1      COMMENT '版本号',
    create_by    VARCHAR(50)  DEFAULT NULL             COMMENT '创建人',
    create_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by    VARCHAR(50)  DEFAULT NULL             COMMENT '更新人',
    update_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (form_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='表单表';

-- 表单字段表
CREATE TABLE IF NOT EXISTS x_form_field (
    field_id      BIGINT       NOT NULL AUTO_INCREMENT COMMENT '字段ID',
    form_id       BIGINT       NOT NULL                COMMENT '表单ID',
    field_name    VARCHAR(100) NOT NULL                COMMENT '字段名称',
    field_key     VARCHAR(100) NOT NULL                COMMENT '字段标识',
    field_type    VARCHAR(20)  NOT NULL                COMMENT '字段类型：text/number/date/select/checkbox/radio/textarea/file',
    required      TINYINT(1)   NOT NULL DEFAULT 0      COMMENT '是否必填：0-否 1-是',
    default_value VARCHAR(500) DEFAULT NULL             COMMENT '默认值',
    sort          INT          NOT NULL DEFAULT 0      COMMENT '排序号',
    options_json  TEXT         DEFAULT NULL             COMMENT '选项配置(JSON)',
    placeholder   VARCHAR(200) DEFAULT NULL             COMMENT '占位文本',
    PRIMARY KEY (field_id),
    KEY idx_form_id (form_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='表单字段表';
