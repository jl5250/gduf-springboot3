package net.lab1024.sa.admin.module.business.score.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 成绩导出记录表 实体类
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@Data
@TableName("t_score_export")
public class ScoreEntity {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 学年学期
     */
    private String postName;

    /**
     * 导出的文件
     */
    private String file;

    /**
     * 班级编码
     */
    private String majorId;

    /**
     * 班级名称
     */
    private String majorName;

    /**
     * 操作时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 操作者
     */
    private String createBy;

    /**
     * 课程属性筛选（逗号分隔）
     */
    private String courseAttributes;

}
