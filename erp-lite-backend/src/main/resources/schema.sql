-- =================================================================
-- 1. 系统模块 (System Module - RBAC)
-- =================================================================

-- 用户表
CREATE TABLE IF NOT EXISTS `sys_user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '加密密码',
  `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
  `status` TINYINT DEFAULT 1 COMMENT '状态 (1:正常, 0:禁用)',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除 (1:已删除, 0:正常)',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 角色表
CREATE TABLE IF NOT EXISTS `sys_role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `role_code` VARCHAR(50) NOT NULL COMMENT '角色编码 (如: ROLE_ADMIN)',
  `role_name` VARCHAR(50) NOT NULL COMMENT '角色名称',
  `description` VARCHAR(255) DEFAULT NULL COMMENT '描述',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统角色表';

-- 用户-角色关联表
CREATE TABLE IF NOT EXISTS `sys_user_role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `role_id` BIGINT NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_role` (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- 菜单/权限表
CREATE TABLE IF NOT EXISTS `sys_menu` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `parent_id` BIGINT DEFAULT 0 COMMENT '父菜单ID',
  `menu_name` VARCHAR(50) NOT NULL COMMENT '菜单名称',
  `path` VARCHAR(255) DEFAULT NULL COMMENT '路由路径',
  `component` VARCHAR(255) DEFAULT NULL COMMENT 'Vue组件路径',
  `perms` VARCHAR(100) DEFAULT NULL COMMENT '权限标识 (如: system:user:add)',
  `type` TINYINT NOT NULL COMMENT '类型 (0:目录, 1:菜单, 2:按钮)',
  `sort_order` INT DEFAULT 0 COMMENT '排序',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单权限表';

-- 角色-菜单关联表
CREATE TABLE IF NOT EXISTS `sys_role_menu` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `role_id` BIGINT NOT NULL,
  `menu_id` BIGINT NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';


-- =================================================================
-- 2. 行政考勤模块 (HR & Attendance Module)
-- =================================================================

-- 考勤记录表
CREATE TABLE IF NOT EXISTS `hr_attendance_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `clock_in_time` DATETIME DEFAULT NULL COMMENT '上班打卡时间',
  `clock_out_time` DATETIME DEFAULT NULL COMMENT '下班打卡时间',
  `date` DATE NOT NULL COMMENT '考勤日期',
  `status` TINYINT DEFAULT 0 COMMENT '状态 (0:正常, 1:迟到, 2:早退, 3:缺勤)',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_date` (`user_id`, `date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考勤记录表';

-- 请假申请表
CREATE TABLE IF NOT EXISTS `hr_leave_application` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '申请人ID',
  `type` TINYINT NOT NULL COMMENT '请假类型 (0:病假, 1:事假, 2:年假, 等)',
  `start_time` DATETIME NOT NULL COMMENT '开始时间',
  `end_time` DATETIME NOT NULL COMMENT '结束时间',
  `reason` VARCHAR(500) DEFAULT NULL COMMENT '请假原因',
  `status` TINYINT DEFAULT 0 COMMENT '审批状态 (0:待审批, 1:已通过, 2:已驳回)',
  `approver_id` BIGINT DEFAULT NULL COMMENT '审批人ID',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='请假申请表';


-- =================================================================
-- 3. 财务报销模块 (Finance Module)
-- =================================================================

-- 报销单表
CREATE TABLE IF NOT EXISTS `fin_reimbursement` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '申请人ID',
  `title` VARCHAR(100) NOT NULL COMMENT '报销事由',
  `total_amount` DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT '总金额',
  `attachment_urls` TEXT DEFAULT NULL COMMENT '附件URL列表(JSON数组)',
  `status` TINYINT DEFAULT 0 COMMENT '状态 (0:待审批, 1:已通过, 2:已驳回, 3:已打款)',
  `remark` VARCHAR(255) DEFAULT NULL COMMENT '备注',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报销单表';

-- 报销明细表
CREATE TABLE IF NOT EXISTS `fin_reimbursement_item` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `reimbursement_id` BIGINT NOT NULL COMMENT '关联报销单ID',
  `type` TINYINT NOT NULL COMMENT '费用类型 (0:交通费, 1:餐饮费, 2:住宿费, 3:其他)',
  `amount` DECIMAL(10, 2) NOT NULL COMMENT '金额',
  `description` VARCHAR(255) DEFAULT NULL COMMENT '费用描述',
  `invoice_date` DATE DEFAULT NULL COMMENT '发票日期',
  PRIMARY KEY (`id`),
  KEY `idx_reimbursement_id` (`reimbursement_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报销明细表';


-- =================================================================
-- 4. 营销客户模块 (CRM Module)
-- =================================================================

-- 客户表
CREATE TABLE IF NOT EXISTS `crm_customer` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL COMMENT '客户名称',
  `level` TINYINT DEFAULT 0 COMMENT '客户等级 (0:潜在, 1:普通, 2:VIP, 3:重点)',
  `contact_person` VARCHAR(50) DEFAULT NULL COMMENT '联系人',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `address` VARCHAR(255) DEFAULT NULL COMMENT '地址',
  `owner_id` BIGINT DEFAULT NULL COMMENT '负责人(销售)ID',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_owner_id` (`owner_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户信息表';

-- 跟进记录表
CREATE TABLE IF NOT EXISTS `crm_follow_up` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `customer_id` BIGINT NOT NULL COMMENT '关联客户ID',
  `user_id` BIGINT NOT NULL COMMENT '记录人ID',
  `content` TEXT NOT NULL COMMENT '跟进内容',
  `contact_time` DATETIME NOT NULL COMMENT '跟进时间',
  `next_contact_time` DATETIME DEFAULT NULL COMMENT '下次联系时间',
  `method` TINYINT DEFAULT 0 COMMENT '方式 (0:电话, 1:拜访, 2:邮件, 3:微信)',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_customer_id` (`customer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户跟进记录表';
