/*
 Navicat Premium Dump SQL

 Source Server         : erp-lite
 Source Server Type    : MySQL
 Source Server Version : 80044 (8.0.44)
 Source Host           : localhost:3306
 Source Schema         : erp_lite

 Target Server Type    : MySQL
 Target Server Version : 80044 (8.0.44)
 File Encoding         : 65001

 Date: 08/02/2026 20:49:58
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for crm_customer
-- ----------------------------
DROP TABLE IF EXISTS `crm_customer`;
CREATE TABLE `crm_customer`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '客户名称',
  `level` tinyint NULL DEFAULT 0 COMMENT '客户等级 (0:潜在, 1:普通, 2:VIP, 3:重点)',
  `contact_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系人',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '地址',
  `owner_id` bigint NULL DEFAULT NULL COMMENT '负责人(销售)ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_owner_id`(`owner_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '客户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of crm_customer
-- ----------------------------
INSERT INTO `crm_customer` VALUES (1, '小三', 0, '小三', '123456789', NULL, NULL, 1, NULL, NULL, 0);
INSERT INTO `crm_customer` VALUES (2, '李四', 0, '里斯', '11111111111', NULL, NULL, 1, NULL, NULL, 0);

-- ----------------------------
-- Table structure for crm_follow_up
-- ----------------------------
DROP TABLE IF EXISTS `crm_follow_up`;
CREATE TABLE `crm_follow_up`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `customer_id` bigint NOT NULL COMMENT '关联客户ID',
  `user_id` bigint NOT NULL COMMENT '记录人ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '跟进内容',
  `contact_time` datetime NOT NULL COMMENT '跟进时间',
  `next_contact_time` datetime NULL DEFAULT NULL COMMENT '下次联系时间',
  `method` tinyint NULL DEFAULT 0 COMMENT '方式 (0:电话, 1:拜访, 2:邮件, 3:微信)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_customer_id`(`customer_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '客户跟进记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of crm_follow_up
-- ----------------------------
INSERT INTO `crm_follow_up` VALUES (1, 1, 1, '测试', '2026-02-04 03:06:47', '2026-02-11 16:00:00', 0, NULL);

-- ----------------------------
-- Table structure for fin_reimbursement
-- ----------------------------
DROP TABLE IF EXISTS `fin_reimbursement`;
CREATE TABLE `fin_reimbursement`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '申请人ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '报销事由',
  `total_amount` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '总金额',
  `attachment_urls` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '附件URL列表(JSON数组)',
  `status` tinyint NULL DEFAULT 0 COMMENT '状态 (0:待审批, 1:已通过, 2:已驳回, 3:已打款)',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '报销单表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of fin_reimbursement
-- ----------------------------
INSERT INTO `fin_reimbursement` VALUES (1, 1, '10月差旅费', 600.00, NULL, 3, '网页端审核', NULL, NULL, 0);
INSERT INTO `fin_reimbursement` VALUES (2, 1, '12月旅游', 500.00, NULL, 2, '网页端审核', NULL, '2026-02-07 14:14:39', 0);
INSERT INTO `fin_reimbursement` VALUES (3, 1, '11月差旅费', 357.00, NULL, 0, NULL, '2026-02-07 14:14:26', '2026-02-07 14:14:26', 0);

-- ----------------------------
-- Table structure for fin_reimbursement_item
-- ----------------------------
DROP TABLE IF EXISTS `fin_reimbursement_item`;
CREATE TABLE `fin_reimbursement_item`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `reimbursement_id` bigint NOT NULL COMMENT '关联报销单ID',
  `type` tinyint NOT NULL COMMENT '费用类型 (0:交通费, 1:餐饮费, 2:住宿费, 3:其他)',
  `amount` decimal(10, 2) NOT NULL COMMENT '金额',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '费用描述',
  `invoice_date` date NULL DEFAULT NULL COMMENT '发票日期',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_reimbursement_id`(`reimbursement_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '报销明细表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of fin_reimbursement_item
-- ----------------------------
INSERT INTO `fin_reimbursement_item` VALUES (1, 1, 0, 100.00, '出差', NULL);
INSERT INTO `fin_reimbursement_item` VALUES (2, 1, 1, 500.00, '出差', NULL);
INSERT INTO `fin_reimbursement_item` VALUES (3, 2, 0, 200.00, '', NULL);
INSERT INTO `fin_reimbursement_item` VALUES (4, 2, 2, 300.00, '', NULL);
INSERT INTO `fin_reimbursement_item` VALUES (5, 3, 0, 123.00, '123', NULL);
INSERT INTO `fin_reimbursement_item` VALUES (6, 3, 1, 234.00, '234', NULL);

-- ----------------------------
-- Table structure for hr_attendance_record
-- ----------------------------
DROP TABLE IF EXISTS `hr_attendance_record`;
CREATE TABLE `hr_attendance_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `clock_in_time` datetime NULL DEFAULT NULL COMMENT '上班打卡时间',
  `clock_out_time` datetime NULL DEFAULT NULL COMMENT '下班打卡时间',
  `date` date NOT NULL COMMENT '考勤日期',
  `status` tinyint NULL DEFAULT 0 COMMENT '状态 (0:正常, 1:迟到, 2:早退, 3:缺勤)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted` tinyint NULL DEFAULT 0,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_date`(`user_id` ASC, `date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '考勤记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hr_attendance_record
-- ----------------------------
INSERT INTO `hr_attendance_record` VALUES (1, 1, '2026-02-04 02:09:33', '2026-02-04 02:48:54', '2026-02-04', 0, NULL, 0, NULL);
INSERT INTO `hr_attendance_record` VALUES (2, 1, '2026-02-07 13:57:42', '2026-02-07 14:35:02', '2026-02-07', 1, NULL, 0, '2026-02-07 14:35:01');

-- ----------------------------
-- Table structure for hr_leave_application
-- ----------------------------
DROP TABLE IF EXISTS `hr_leave_application`;
CREATE TABLE `hr_leave_application`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '申请人ID',
  `type` tinyint NOT NULL COMMENT '请假类型 (0:病假, 1:事假, 2:年假, 等)',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请假原因',
  `status` tinyint NULL DEFAULT 0 COMMENT '审批状态 (0:待审批, 1:已通过, 2:已驳回)',
  `approver_id` bigint NULL DEFAULT NULL COMMENT '审批人ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted` tinyint NULL DEFAULT 0,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '请假申请表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hr_leave_application
-- ----------------------------
INSERT INTO `hr_leave_application` VALUES (1, 1, 0, '2026-02-03 16:00:00', '2026-03-04 16:00:00', '测试', 1, 1, NULL, 0, NULL);
INSERT INTO `hr_leave_application` VALUES (2, 1, 1, '2026-02-06 16:00:00', '2026-02-12 16:00:00', '', 2, 1, '2026-02-07 14:15:11', 0, '2026-02-07 14:15:16');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '菜单名称',
  `path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '路由路径',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'Vue组件路径',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '权限标识 (如: system:user:add)',
  `type` tinyint NOT NULL COMMENT '类型 (0:目录, 1:菜单, 2:按钮)',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'Module Title',
  `business_type` int NULL DEFAULT 0 COMMENT 'Business Type (0=Other, 1=Insert, 2=Update, 3=Delete, ...)',
  `method` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'Method Name',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'Request Method',
  `operator_type` int NULL DEFAULT 0 COMMENT 'Operator Type (0=Other, 1=Backend, 2=Mobile)',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'Operator Name',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'Request URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'Operator IP',
  `oper_param` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT 'Request Params',
  `json_result` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT 'Response Result',
  `status` int NULL DEFAULT 0 COMMENT 'Status (0=Normal, 1=Abnormal)',
  `error_msg` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT 'Error Message',
  `oper_time` datetime NULL DEFAULT NULL COMMENT 'Operation Time',
  `cost_time` bigint NULL DEFAULT 0 COMMENT 'Cost Time (ms)',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Operation Log' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `role_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色编码 (如: ROLE_ADMIN)',
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_role_code`(`role_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统角色表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `role_id` bigint NOT NULL,
  `menu_id` bigint NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '角色菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '加密密码',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像URL',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态 (1:正常, 0:禁用)',
  `deleted` tinyint NULL DEFAULT 0 COMMENT '逻辑删除 (1:已删除, 0:正常)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'Phone Number (Encrypted)',
  `id_card` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'ID Card (Encrypted)',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '{noop}123456', 'Administrator', NULL, 1, 0, '2026-02-04 01:49:38', '2026-02-04 01:49:38', NULL, NULL);
INSERT INTO `sys_user` VALUES (2, 'manual', '{bcrypt}$2a$10$85bE5Uno/S2DZ1kQHv30v.4xW2nD6boLMDN/9XE.6VDbwU.GNfhQy', '唐海想', NULL, 1, 1, NULL, '2026-02-07 14:13:47', NULL, NULL);
INSERT INTO `sys_user` VALUES (3, '123', '{bcrypt}$2a$10$NSvAOn1750GL.63hMOxqFeBVp3fPn6RLQW.wxPrDFH.fuM93K9Urm', '123', NULL, 1, 1, NULL, '2026-02-07 14:13:48', NULL, NULL);
INSERT INTO `sys_user` VALUES (4, '张三', '{bcrypt}$2a$10$lhCJLuSr5XtCe0n1khbf8ehSVr1O4.m9YXcCvcHdy8EDZS0JFFwBW', '张三', NULL, 1, 0, '2026-02-07 14:13:57', '2026-02-07 14:13:57', NULL, NULL);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_role`(`user_id` ASC, `role_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
