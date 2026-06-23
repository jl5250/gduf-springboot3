package net.lab1024.sa.admin.module.business.major.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 班级专业信息表 批量新增结果VO
 *
 * @Author loong
 * @Date 2026-04-25
 * @Copyright gduf
 */
@Data
@AllArgsConstructor
public class MajorBatchAddVO {

    @Schema(description = "新增条数")
    private Integer inserted;

    @Schema(description = "重复条数")
    private Integer duplicate;
}
