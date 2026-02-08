-- Add sensitive fields to sys_user
ALTER TABLE sys_user ADD COLUMN phone VARCHAR(255) DEFAULT NULL COMMENT 'Phone Number (Encrypted)';
ALTER TABLE sys_user ADD COLUMN id_card VARCHAR(255) DEFAULT NULL COMMENT 'ID Card (Encrypted)';

-- Create sys_oper_log table
CREATE TABLE IF NOT EXISTS sys_oper_log (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(50) DEFAULT '' COMMENT 'Module Title',
  business_type INT DEFAULT 0 COMMENT 'Business Type (0=Other, 1=Insert, 2=Update, 3=Delete, ...)',
  method VARCHAR(100) DEFAULT '' COMMENT 'Method Name',
  request_method VARCHAR(10) DEFAULT '' COMMENT 'Request Method',
  operator_type INT DEFAULT 0 COMMENT 'Operator Type (0=Other, 1=Backend, 2=Mobile)',
  oper_name VARCHAR(50) DEFAULT '' COMMENT 'Operator Name',
  oper_url VARCHAR(255) DEFAULT '' COMMENT 'Request URL',
  oper_ip VARCHAR(128) DEFAULT '' COMMENT 'Operator IP',
  oper_param LONGTEXT COMMENT 'Request Params',
  json_result LONGTEXT COMMENT 'Response Result',
  status INT DEFAULT 0 COMMENT 'Status (0=Normal, 1=Abnormal)',
  error_msg LONGTEXT COMMENT 'Error Message',
  oper_time DATETIME COMMENT 'Operation Time',
  cost_time BIGINT DEFAULT 0 COMMENT 'Cost Time (ms)'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Operation Log';
