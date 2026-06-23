-- ----------------------------
-- Table structure for t_major 班级专业信息
-- ----------------------------
DROP TABLE IF EXISTS `t_major`;
CREATE TABLE `t_major` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `grade_id` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '年级编号',
  `major_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '专业编号',
  `major_enid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '专业英文编号',
  `major_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '专业名称',
  `major_Campus` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '校区',
  `major_specialized` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '方向',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='班级专业信息表';

-- ----------------------------
-- Initial data for t_major
-- ----------------------------
INSERT INTO `t_major` VALUES (1, '2022', '19154A', 'CS', '计算机科学与技术', '校本部', '大数据');
INSERT INTO `t_major` VALUES (2, '2022', '19154B', 'SE', '软件工程', '校本部', '移动开发');
INSERT INTO `t_major` VALUES (3, '2023', '19155A', 'EE', '电子信息工程', '新校区', '嵌入式');
INSERT INTO `t_major` VALUES (4, '2023', '19155B', 'AI', '人工智能', '新校区', '机器学习');
