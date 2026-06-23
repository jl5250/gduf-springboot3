package net.lab1024.sa.admin.module.business.major.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 班级专业信息表 列表VO
 *
 * @Author loong
 * @Date 2026-04-25 17:37:50
 * @Copyright gduf
 */

@Data
public class MajorVO {


    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "年级编号")
    private String gradeId;

    @Schema(description = "班级编号")
    private String majorId;

    @Schema(description = "班级代码")
    private String majorEnid;

    @Schema(description = "班级名称")
    private String majorName;

    @Schema(description = "所属校区")
    private String majorCampus;

    @Schema(description = "所属专业")
    private String majorSpecialized;

}
