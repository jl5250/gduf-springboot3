package net.lab1024.sa.admin.module.business.score.domain.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 成绩导出记录表 更新表单
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@Data
public class ScoreUpdateForm {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "主键ID 不能为空")
    private Long id;

}