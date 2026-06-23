package net.lab1024.sa.admin.module.business.major.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 班级专业信息表 实体类
 *
 * @Author loong
 * @Date 2026-04-25 17:37:50
 * @Copyright gduf
 */

@Data
@TableName("t_major")
public class MajorEntity {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 年级编号
     */
    private String gradeId;

    /**
     * 班级编号
     */
    private String majorId;

    /**
     * 班级代码
     */
    private String majorEnid;

    /**
     * 班级名称
     */
    private String majorName;

    /**
     * 所属校区
     */
    private String majorCampus;

    /**
     * 所属专业
     */
    private String majorSpecialized;

}
