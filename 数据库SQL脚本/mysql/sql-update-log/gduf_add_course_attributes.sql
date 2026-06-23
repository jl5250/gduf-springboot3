-- 课程属性使用分布统计
-- 给 t_score_export 增加 course_attributes 字段
ALTER TABLE t_score_export
    ADD COLUMN course_attributes VARCHAR(500) NULL COMMENT '课程属性筛选（逗号分隔，如：必修,限选）' AFTER create_by;
