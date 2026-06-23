package net.lab1024.sa.admin.module.business.score.domain.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 成绩导出记录表 新建表单
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@Data
public class ScoreAddForm {

    @Schema(description = "学年学期")
    private String postName;

    @Schema(description = "导出的文件")
    private String file;

    @Schema(description = "班级编码")
    private String majorId;

    @Schema(description = "班级名称")
    private String majorName;

    @Schema(description = "课程属性筛选（逗号分隔）")
    private String courseAttributes;

}