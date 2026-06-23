package net.lab1024.sa.admin.module.business.major.domain.form;

import net.lab1024.sa.base.common.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 班级专业信息表 分页查询表单
 *
 * @Author loong
 * @Date 2026-04-25 17:37:50
 * @Copyright gduf
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class MajorQueryForm extends PageParam {

    @Schema(description = "关键字（班级名称/编号）")
    private String keywords;

}
