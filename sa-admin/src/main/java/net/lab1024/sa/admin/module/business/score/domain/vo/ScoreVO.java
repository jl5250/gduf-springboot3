package net.lab1024.sa.admin.module.business.score.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 成绩导出记录表 列表VO
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@Data
public class ScoreVO {


    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "学年学期")
    private String postName;

    @Schema(description = "导出的文件")
    private String file;

    @Schema(description = "班级编码")
    private String majorId;

    @Schema(description = "班级名称")
    private String majorName;

    @Schema(description = "操作时间")
    private LocalDateTime createTime;

    @Schema(description = "操作者")
    private String createBy;

    @Schema(description = "课程属性筛选（逗号分隔）")
    private String courseAttributes;

}
