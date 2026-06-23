package net.lab1024.sa.admin.module.business.major.domain.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 班级专业信息表 新建表单
 *
 * @Author loong
 * @Date 2026-04-25 17:37:50
 * @Copyright gduf
 */

@Data
public class MajorAddForm {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "主键ID 不能为空")
    private Long id;

    @Schema(description = "年级编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "年级编号 不能为空")
    private String gradeId;

    @Schema(description = "班级编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "班级编号 不能为空")
    private String majorId;

    @Schema(description = "班级代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "班级代码 不能为空")
    private String majorEnid;

    @Schema(description = "班级名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "班级名称 不能为空")
    private String majorName;

    @Schema(description = "所属校区", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "所属校区 不能为空")
    private String majorCampus;

    @Schema(description = "所属专业", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "所属专业 不能为空")
    private String majorSpecialized;

}