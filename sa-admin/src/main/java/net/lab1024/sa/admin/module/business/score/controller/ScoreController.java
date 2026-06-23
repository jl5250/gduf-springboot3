package net.lab1024.sa.admin.module.business.score.controller;

import net.lab1024.sa.admin.module.business.score.domain.form.ScoreAddForm;
import net.lab1024.sa.admin.module.business.score.domain.form.ScoreQueryForm;
import net.lab1024.sa.admin.module.business.score.domain.form.ScoreUpdateForm;
import net.lab1024.sa.admin.module.business.score.domain.vo.ScoreVO;
import net.lab1024.sa.admin.module.business.score.service.ScoreService;
import net.lab1024.sa.base.common.domain.ValidateList;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import java.util.List;
import java.util.Map;
import net.lab1024.sa.base.common.domain.PageResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * 成绩导出记录表 Controller
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@RestController
@Tag(name = "成绩导出记录表")
public class ScoreController {

    @Resource
    private ScoreService scoreService;

    @Operation(summary = "分页查询 @author loong")
    @PostMapping("/score/queryPage")
    @SaCheckPermission("score:query")
    public ResponseDTO<PageResult<ScoreVO>> queryPage(@RequestBody @Valid ScoreQueryForm queryForm) {
        return ResponseDTO.ok(scoreService.queryPage(queryForm));
    }

    @Operation(summary = "添加 @author loong")
    @PostMapping("/score/add")
    @SaCheckPermission("score:add")
    public ResponseDTO<String> add(@RequestBody @Valid ScoreAddForm addForm) {
        return scoreService.add(addForm);
    }

    @Operation(summary = "更新 @author loong")
    @PostMapping("/score/update")
    @SaCheckPermission("score:update")
    public ResponseDTO<String> update(@RequestBody @Valid ScoreUpdateForm updateForm) {
        return scoreService.update(updateForm);
    }

    @Operation(summary = "批量删除 @author loong")
    @PostMapping("/score/batchDelete")
    @SaCheckPermission("score:delete")
    public ResponseDTO<String> batchDelete(@RequestBody ValidateList<Long> idList) {
        return scoreService.batchDelete(idList);
    }

    @Operation(summary = "单个删除 @author loong")
    @GetMapping("/score/delete/{id}")
    @SaCheckPermission("score:delete")
    public ResponseDTO<String> batchDelete(@PathVariable Long id) {
        return scoreService.delete(id);
    }

    @Operation(summary = "班级导出统计 @author loong")
    @GetMapping("/score/exportStats")
    public ResponseDTO<List<Map<String, Object>>> exportStats() {
        return scoreService.queryExportStats();
    }

    @Operation(summary = "课程属性使用分布 @author loong")
    @GetMapping("/score/attributeStats")
    public ResponseDTO<List<Map<String, Object>>> attributeStats() {
        return scoreService.queryAttributeStats();
    }
}
