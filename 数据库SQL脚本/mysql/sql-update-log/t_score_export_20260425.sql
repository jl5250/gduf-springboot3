-- 成绩导出记录表
-- 用于记录成绩导出任务信息
-- 创建时间: 2026-04-25

CREATE TABLE `t_score_export` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `post_name` varchar(50) DEFAULT NULL COMMENT '学年学期',
  `file` varchar(50) DEFAULT NULL COMMENT '导出的文件',
  `major_id` varchar(256) DEFAULT NULL COMMENT '班级编码',
  `major_name` varchar(50) DEFAULT NULL COMMENT '班级名称',
  `create_time` datetime DEFAULT NULL COMMENT '操作时间',
  `create_by` varchar(50) DEFAULT NULL COMMENT '操作者',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成绩导出记录表';
