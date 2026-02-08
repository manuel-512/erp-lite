-- Admin User (Password: 123456, Encoded: $2a$10$N.zmdr9k7uOCQb376NoUnutj8iAt6ValmpBk8EN91cedTk.y.cTwO)
-- Admin User (Password: 123456)
INSERT INTO sys_user (id, username, password, real_name, status) VALUES 
(1, 'admin', '{noop}123456', 'Administrator', 1)
ON DUPLICATE KEY UPDATE password='{noop}123456';

-- Roles
INSERT INTO sys_role (id, role_code, role_name) VALUES 
(1, 'ROLE_ADMIN', '系统管理员'),
(2, 'ROLE_USER', '普通用户');

-- User Roles
INSERT INTO sys_user_role (user_id, role_id) VALUES 
(1, 1);
