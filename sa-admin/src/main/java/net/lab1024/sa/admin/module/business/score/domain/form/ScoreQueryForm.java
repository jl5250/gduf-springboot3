package net.lab1024.sa.admin.module.business.score.domain.form;

import net.lab1024.sa.base.common.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 成绩导出记录表 分页查询表单
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ScoreQueryForm extends PageParam {

    @Schema(description = "关键字查询")
    private String keywords;

}
