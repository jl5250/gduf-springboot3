package net.lab1024.sa.admin.module.business.major.domain.form;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 班级专业信息表 批量新增子项
 *
 * @Author loong
 * @Date 2026-04-25
 * @Copyright gduf
 */
@Data
public class MajorBatchAddItem {

    @Schema(description = "年级编号")
    @JsonProperty("grade_id")
    private String gradeId;

    @Schema(description = "班级编号")
    @JsonProperty("major_id")
    private String majorId;

    @Schema(description = "班级代码")
    @JsonProperty("major_enid")
    private String majorEnid;

    @Schema(description = "班级名称")
    @JsonProperty("major_name")
    private String majorName;

    @Schema(description = "所属校区")
    @JsonProperty("major_Campus")
    private String majorCampus;

    @Schema(description = "所属专业")
    @JsonProperty("major_specialized")
    private String majorSpecialized;
}
