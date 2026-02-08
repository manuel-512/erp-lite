-- =================================================================
-- 1. System Module (RBAC)
-- =================================================================

CREATE DATABASE IF NOT EXISTS `erp_lite` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `erp_lite`;

-- Users Table
CREATE TABLE IF NOT EXISTS `sys_user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Primary Key',
  `username` VARCHAR(50) NOT NULL COMMENT 'Username',
  `password` VARCHAR(100) NOT NULL COMMENT 'Encrypted Password',
  `real_name` VARCHAR(50) DEFAULT NULL COMMENT 'Real Name',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT 'Avatar URL',
  `status` TINYINT DEFAULT 1 COMMENT 'Status (1:Active, 0:Disabled)',
  `deleted` TINYINT DEFAULT 0 COMMENT 'Logical Delete (1:Deleted, 0:Normal)',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT 'Creation Time',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update Time',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System User';

-- Roles Table
CREATE TABLE IF NOT EXISTS `sys_role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'Primary Key',
  `role_code` VARCHAR(50) NOT NULL COMMENT 'Role Code (e.g., ROLE_ADMIN)',
  `role_name` VARCHAR(50) NOT NULL COMMENT 'Role Name',
  `description` VARCHAR(255) DEFAULT NULL COMMENT 'Description',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System Role';

-- User-Role Relation
CREATE TABLE IF NOT EXISTS `sys_user_role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT 'User ID',
  `role_id` BIGINT NOT NULL COMMENT 'Role ID',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_role` (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='User Role Association';

-- Menus/Permissions
CREATE TABLE IF NOT EXISTS `sys_menu` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `parent_id` BIGINT DEFAULT 0 COMMENT 'Parent Menu ID',
  `menu_name` VARCHAR(50) NOT NULL COMMENT 'Menu Name',
  `path` VARCHAR(255) DEFAULT NULL COMMENT 'Route Path',
  `component` VARCHAR(255) DEFAULT NULL COMMENT 'Vue Component Path',
  `perms` VARCHAR(100) DEFAULT NULL COMMENT 'Permission String (e.g., system:user:add)',
  `type` TINYINT NOT NULL COMMENT 'Type (0:Directory, 1:Menu, 2:Button)',
  `sort_order` INT DEFAULT 0 COMMENT 'Sort Order',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Menu & Permissions';

-- Role-Menu Relation
CREATE TABLE IF NOT EXISTS `sys_role_menu` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `role_id` BIGINT NOT NULL,
  `menu_id` BIGINT NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Role Menu Association';


-- =================================================================
-- 2. HR & Attendance Module
-- =================================================================

-- Attendance Record
CREATE TABLE IF NOT EXISTS `hr_attendance_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT 'User ID',
  `clock_in_time` DATETIME DEFAULT NULL COMMENT 'Clock In Time',
  `clock_out_time` DATETIME DEFAULT NULL COMMENT 'Clock Out Time',
  `date` DATE NOT NULL COMMENT 'Attendance Date',
  `status` TINYINT DEFAULT 0 COMMENT 'Status (0:Normal, 1:Late, 2:Early Leave, 3:Absent)',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_date` (`user_id`, `date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Attendance Record';

-- Leave Application
CREATE TABLE IF NOT EXISTS `hr_leave_application` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT 'Applicant User ID',
  `type` TINYINT NOT NULL COMMENT 'Leave Type (0:Sick, 1:Casual, 2:Annual, etc.)',
  `start_time` DATETIME NOT NULL COMMENT 'Start Time',
  `end_time` DATETIME NOT NULL COMMENT 'End Time',
  `reason` VARCHAR(500) DEFAULT NULL COMMENT 'Reason',
  `status` TINYINT DEFAULT 0 COMMENT 'Status (0:Pending, 1:Approved, 2:Rejected)',
  `approver_id` BIGINT DEFAULT NULL COMMENT 'Approver User ID',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Leave Application';


-- =================================================================
-- 3. Finance Module
-- =================================================================

-- Reimbursement Order
CREATE TABLE IF NOT EXISTS `fin_reimbursement` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT 'Applicant User ID',
  `title` VARCHAR(100) NOT NULL COMMENT 'Reimbursement Title',
  `total_amount` DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Total Amount',
  `attachment_urls` TEXT DEFAULT NULL COMMENT 'JSON Array of Attachment URLs',
  `status` TINYINT DEFAULT 0 COMMENT 'Status (0:Pending, 1:Approved, 2:Rejected, 3:Paid)',
  `remark` VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Reimbursement Order';

-- Reimbursement Item Details
CREATE TABLE IF NOT EXISTS `fin_reimbursement_item` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `reimbursement_id` BIGINT NOT NULL COMMENT 'Reimbursement ID',
  `type` TINYINT NOT NULL COMMENT 'Expense Type (0:Travel, 1:Meal, 2:Accommodation, 3:Other)',
  `amount` DECIMAL(10, 2) NOT NULL COMMENT 'Amount',
  `description` VARCHAR(255) DEFAULT NULL COMMENT 'Description',
  `invoice_date` DATE DEFAULT NULL COMMENT 'Invoice Date',
  PRIMARY KEY (`id`),
  KEY `idx_reimbursement_id` (`reimbursement_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Reimbursement Item';


-- =================================================================
-- 4. CRM Module
-- =================================================================

-- Customer
CREATE TABLE IF NOT EXISTS `crm_customer` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL COMMENT 'Customer Name',
  `level` TINYINT DEFAULT 0 COMMENT 'Level (0:Potential, 1:Normal, 2:VIP, 3:Key Account)',
  `contact_person` VARCHAR(50) DEFAULT NULL COMMENT 'Contact Person',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT 'Phone Number',
  `email` VARCHAR(100) DEFAULT NULL COMMENT 'Email',
  `address` VARCHAR(255) DEFAULT NULL COMMENT 'Address',
  `owner_id` BIGINT DEFAULT NULL COMMENT 'Sales Rep User ID',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_owner_id` (`owner_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Customer Info';

-- Follow-up Log
CREATE TABLE IF NOT EXISTS `crm_follow_up` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `customer_id` BIGINT NOT NULL COMMENT 'Customer ID',
  `user_id` BIGINT NOT NULL COMMENT 'Person recording the log',
  `content` TEXT NOT NULL COMMENT 'Follow-up Content',
  `contact_time` DATETIME NOT NULL COMMENT 'Contact Time',
  `next_contact_time` DATETIME DEFAULT NULL COMMENT 'Next Scheduled Contact',
  `method` TINYINT DEFAULT 0 COMMENT 'Method (0:Phone, 1:Visit, 2:Email, 3:WeChat)',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_customer_id` (`customer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Customer Follow-up Log';

-- =================================================================
-- INITIAL DATA
-- =================================================================
-- Admin User (password: 123456, encrypted with BCrypt)
INSERT INTO `sys_user` (`username`, `password`, `real_name`, `status`, `deleted`) VALUES ('admin', '$2a$10$7JB720yubVSZv5W8vNGkarO6zBcUyazOKTPq7GXq8e.0pdlH9.x', 'Administrator', 1, 0);

-- Roles
INSERT INTO `sys_role` (`role_code`, `role_name`, `description`) VALUES ('ROLE_ADMIN', 'Administrator', 'Super Admin');
INSERT INTO `sys_role` (`role_code`, `role_name`, `description`) VALUES ('ROLE_USER', 'General User', 'Normal Employee');

-- Assign Admin Role to Admin User
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES (1, 1);
