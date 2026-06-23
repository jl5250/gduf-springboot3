package net.lab1024.sa.admin.module.business.major.controller;

import net.lab1024.sa.admin.module.business.major.domain.form.MajorAddForm;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorBatchAddItem;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorQueryForm;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorUpdateForm;
import net.lab1024.sa.admin.module.business.major.domain.vo.MajorBatchAddVO;
import net.lab1024.sa.admin.module.business.major.domain.vo.MajorVO;
import net.lab1024.sa.admin.module.business.major.service.MajorService;
import net.lab1024.sa.base.common.domain.ValidateList;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import net.lab1024.sa.base.common.domain.PageResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import cn.dev33.satoken.annotation.SaCheckPermission;
import net.lab1024.sa.base.common.annoation.NoNeedLogin;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

/**
 * 班级专业信息表 Controller
 *
 * @Author loong
 * @Date 2026-04-25 17:37:50
 * @Copyright gduf
 */

@RestController
@Tag(name = "班级专业信息表")
public class MajorController {

    @Resource
    private MajorService majorService;

    @Operation(summary = "分页查询 @author loong")
    @PostMapping("/major/queryPage")
    @SaCheckPermission("major:query")
    public ResponseDTO<PageResult<MajorVO>> queryPage(@RequestBody @Valid MajorQueryForm queryForm) {
        return ResponseDTO.ok(majorService.queryPage(queryForm));
    }

    @Operation(summary = "添加 @author loong")
    @PostMapping("/major/add")
    @SaCheckPermission("major:add")
    public ResponseDTO<String> add(@RequestBody @Valid MajorAddForm addForm) {
        return majorService.add(addForm);
    }

    @Operation(summary = "更新 @author loong")
    @PostMapping("/major/update")
    @SaCheckPermission("major:update")
    public ResponseDTO<String> update(@RequestBody @Valid MajorUpdateForm updateForm) {
        return majorService.update(updateForm);
    }

    @Operation(summary = "批量删除 @author loong")
    @PostMapping("/major/batchDelete")
    @SaCheckPermission("major:delete")
    public ResponseDTO<String> batchDelete(@RequestBody ValidateList<Long> idList) {
        return majorService.batchDelete(idList);
    }

    @Operation(summary = "单个删除 @author loong")
    @GetMapping("/major/delete/{id}")
    @SaCheckPermission("major:delete")
    public ResponseDTO<String> delete(@PathVariable Long id) {
        return majorService.delete(id);
    }

    @Operation(summary = "批量新增（去重） @author loong")
    @PostMapping("/major/addBatch")
    @SaCheckPermission("major:add")
    public ResponseDTO<MajorBatchAddVO> addBatch(@RequestBody @Valid List<MajorBatchAddItem> itemList) {
        return majorService.addBatch(itemList);
    }

    @Operation(summary = "查询所有班级 @author loong")
    @GetMapping("/major/listAllMajor")
    public ResponseDTO<List<Map<String, Object>>> listAllMajor() {
        return majorService.listAllMajor();
    }

    @Operation(summary = "查询所有班级（含年级信息） @author loong")
    @GetMapping("/major/listAllWithGrade")
    public ResponseDTO<List<MajorVO>> listAllWithGrade() {
        return majorService.listAllWithGrade();
    }

    @NoNeedLogin
    @Operation(summary = "内部批量新增（免鉴权，仅 gduf-scraper 调用） @author loong")
    @PostMapping("/major/internal/addBatch")
    public ResponseDTO<MajorBatchAddVO> internalAddBatch(@RequestBody @Valid List<MajorBatchAddItem> itemList) {
        return majorService.addBatch(itemList);
    }
}
