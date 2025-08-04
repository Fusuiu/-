/*
文件资源管理数据库表创建脚本
用于管理员上传图片、视频、文档等多种类型数据至公共数据库
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for file_resource
-- ----------------------------
DROP TABLE IF EXISTS `file_resource`;
CREATE TABLE `file_resource` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '原始文件名',
  `file_path` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '服务器存储路径',
  `file_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '文件类型(MIME类型)',
  `file_extension` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '文件扩展名',
  `file_size` bigint NOT NULL COMMENT '文件大小(字节)',
  `file_size_mb` decimal(10,2) GENERATED ALWAYS AS (file_size / 1024 / 1024) STORED COMMENT '文件大小(MB)',
  `uploader_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '上传人ID',
  `uploader_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '上传人姓名',
  `upload_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '上传时间',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '文件描述',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '其他' COMMENT '文件分类(图片/视频/文档/其他)',
  `tags` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '文件标签(JSON格式)',
  `download_count` int DEFAULT 0 COMMENT '下载次数',
  `view_count` int DEFAULT 0 COMMENT '查看次数',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT 'active' COMMENT '文件状态(active/disabled/deleted)',
  `is_public` tinyint(1) DEFAULT 1 COMMENT '是否公开(1公开/0私有)',
  `md5_hash` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '文件MD5哈希值(用于去重)',
  `thumbnail_path` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '缩略图路径(图片/视频)',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT 0 COMMENT '逻辑删除标记(0未删除/1已删除)',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_file_path` (`file_path`) USING BTREE,
  KEY `idx_uploader_id` (`uploader_id`) USING BTREE,
  KEY `idx_file_type` (`file_type`) USING BTREE,
  KEY `idx_category` (`category`) USING BTREE,
  KEY `idx_upload_time` (`upload_time`) USING BTREE,
  KEY `idx_status` (`status`) USING BTREE,
  KEY `idx_md5_hash` (`md5_hash`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='文件资源管理表';

-- ----------------------------
-- Table structure for file_category
-- ----------------------------
DROP TABLE IF EXISTS `file_category`;
CREATE TABLE `file_category` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `category_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分类名称',
  `category_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分类代码',
  `description` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类描述',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类图标',
  `sort_order` int DEFAULT 0 COMMENT '排序顺序',
  `parent_id` int DEFAULT 0 COMMENT '父分类ID(0为顶级分类)',
  `is_active` tinyint(1) DEFAULT 1 COMMENT '是否启用(1启用/0禁用)',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_category_code` (`category_code`) USING BTREE,
  KEY `idx_parent_id` (`parent_id`) USING BTREE,
  KEY `idx_sort_order` (`sort_order`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='文件分类表';

-- ----------------------------
-- Table structure for file_permission
-- ----------------------------
DROP TABLE IF EXISTS `file_permission`;
CREATE TABLE `file_permission` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `file_id` bigint NOT NULL COMMENT '文件ID',
  `user_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户ID',
  `user_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户类型(admin/teacher/student)',
  `permission_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '权限类型(read/write/delete/admin)',
  `granted_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '授权人ID',
  `granted_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '授权时间',
  `expires_at` datetime DEFAULT NULL COMMENT '权限过期时间',
  `is_active` tinyint(1) DEFAULT 1 COMMENT '是否有效(1有效/0无效)',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_file_user_permission` (`file_id`,`user_id`,`permission_type`) USING BTREE,
  KEY `idx_file_id` (`file_id`) USING BTREE,
  KEY `idx_user_id` (`user_id`) USING BTREE,
  KEY `idx_permission_type` (`permission_type`) USING BTREE,
  KEY `idx_expires_at` (`expires_at`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='文件权限表';

-- ----------------------------
-- Table structure for file_download_log
-- ----------------------------
DROP TABLE IF EXISTS `file_download_log`;
CREATE TABLE `file_download_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `file_id` bigint NOT NULL COMMENT '文件ID',
  `user_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '下载用户ID',
  `user_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户类型',
  `ip_address` varchar(45) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'IP地址',
  `user_agent` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户代理',
  `download_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下载时间',
  `download_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT 'success' COMMENT '下载状态(success/failed)',
  `error_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '错误信息',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_file_id` (`file_id`) USING BTREE,
  KEY `idx_user_id` (`user_id`) USING BTREE,
  KEY `idx_download_time` (`download_time`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='文件下载日志表';

-- ----------------------------
-- Records of file_category (初始化文件分类数据)
-- ----------------------------
INSERT INTO `file_category` VALUES (1, '图片文件', 'image', '包含JPG、PNG、GIF、BMP等图片格式', 'picture', 1, 0, 1, NOW(), NOW());
INSERT INTO `file_category` VALUES (2, '视频文件', 'video', '包含MP4、AVI、MOV、WMV等视频格式', 'video-camera', 2, 0, 1, NOW(), NOW());
INSERT INTO `file_category` VALUES (3, '文档文件', 'document', '包含PDF、DOC、DOCX、TXT等文档格式', 'file-text', 3, 0, 1, NOW(), NOW());
INSERT INTO `file_category` VALUES (4, '音频文件', 'audio', '包含MP3、WAV、AAC等音频格式', 'sound', 4, 0, 1, NOW(), NOW());
INSERT INTO `file_category` VALUES (5, '压缩文件', 'archive', '包含ZIP、RAR、7Z等压缩格式', 'file-zip', 5, 0, 1, NOW(), NOW());
INSERT INTO `file_category` VALUES (6, '其他文件', 'other', '其他类型的文件', 'file', 6, 0, 1, NOW(), NOW());

-- ----------------------------
-- 创建文件存储目录的SQL函数(可选)
-- ----------------------------
DELIMITER $$
CREATE FUNCTION `get_file_category`(file_type VARCHAR(100)) 
RETURNS VARCHAR(50)
READS SQL DATA
DETERMINISTIC
BEGIN
    DECLARE category VARCHAR(50) DEFAULT '其他';
    
    -- 图片类型
    IF file_type LIKE 'image/%' THEN
        SET category = '图片文件';
    -- 视频类型
    ELSEIF file_type LIKE 'video/%' THEN
        SET category = '视频文件';
    -- 音频类型
    ELSEIF file_type LIKE 'audio/%' THEN
        SET category = '音频文件';
    -- 文档类型
    ELSEIF file_type IN ('application/pdf', 'application/msword', 'application/vnd.openxmlformats-officedocument.wordprocessingml.document', 'text/plain', 'text/html') THEN
        SET category = '文档文件';
    -- 压缩文件类型
    ELSEIF file_type IN ('application/zip', 'application/x-rar-compressed', 'application/x-7z-compressed') THEN
        SET category = '压缩文件';
    ELSE
        SET category = '其他文件';
    END IF;
    
    RETURN category;
END$$
DELIMITER ;

-- ----------------------------
-- 创建触发器：自动更新文件分类
-- ----------------------------
DELIMITER $$
CREATE TRIGGER `tr_file_resource_category` 
BEFORE INSERT ON `file_resource` 
FOR EACH ROW 
BEGIN
    IF NEW.category IS NULL OR NEW.category = '' THEN
        SET NEW.category = get_file_category(NEW.file_type);
    END IF;
END$$
DELIMITER ;

-- ----------------------------
-- 创建视图：文件资源统计视图
-- ----------------------------
CREATE VIEW `v_file_resource_stats` AS
SELECT 
    fc.category_name,
    fc.category_code,
    COUNT(fr.id) as file_count,
    SUM(fr.file_size) as total_size,
    SUM(fr.download_count) as total_downloads,
    SUM(fr.view_count) as total_views,
    AVG(fr.file_size_mb) as avg_file_size
FROM file_category fc
LEFT JOIN file_resource fr ON fc.category_name = fr.category AND fr.deleted = 0 AND fr.status = 'active'
GROUP BY fc.id, fc.category_name, fc.category_code
ORDER BY fc.sort_order;

-- ----------------------------
-- 创建索引优化查询性能
-- ----------------------------
CREATE INDEX `idx_file_resource_composite` ON `file_resource` (`status`, `deleted`, `upload_time`);
CREATE INDEX `idx_file_resource_size` ON `file_resource` (`file_size`);
CREATE INDEX `idx_file_permission_composite` ON `file_permission` (`user_id`, `user_type`, `is_active`);

SET FOREIGN_KEY_CHECKS=1; 