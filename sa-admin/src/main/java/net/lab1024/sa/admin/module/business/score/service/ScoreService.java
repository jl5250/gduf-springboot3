package net.lab1024.sa.admin.module.business.score.service;

import java.util.List;
import java.util.Map;
import net.lab1024.sa.admin.module.business.score.dao.ScoreDao;
import net.lab1024.sa.admin.module.business.score.domain.entity.ScoreEntity;
import net.lab1024.sa.admin.module.business.score.domain.form.ScoreAddForm;
import net.lab1024.sa.admin.module.business.score.domain.form.ScoreQueryForm;
import net.lab1024.sa.admin.module.business.score.domain.form.ScoreUpdateForm;
import net.lab1024.sa.admin.module.business.score.domain.vo.ScoreVO;
import net.lab1024.sa.base.common.domain.RequestUser;
import net.lab1024.sa.base.common.util.SmartBeanUtil;
import net.lab1024.sa.base.common.util.SmartPageUtil;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import net.lab1024.sa.base.common.domain.PageResult;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import net.lab1024.sa.base.common.util.SmartRequestUtil;

/**
 * 成绩导出记录表 Service
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@Service
public class ScoreService {

    @Resource
    private ScoreDao scoreDao;

    /**
     * 分页查询
     */
    public PageResult<ScoreVO> queryPage(ScoreQueryForm queryForm) {
        Page<?> page = SmartPageUtil.convert2PageQuery(queryForm);
        List<ScoreVO> list = scoreDao.queryPage(page, queryForm);
        return SmartPageUtil.convert2PageResult(page, list);
    }

    /**
     * 添加
     */
    public ResponseDTO<String> add(ScoreAddForm addForm) {
        ScoreEntity scoreEntity = SmartBeanUtil.copy(addForm, ScoreEntity.class);
        // 由后端自动设置操作者（当前登录人姓名）
        RequestUser requestUser = SmartRequestUtil.getRequestUser();
        if (requestUser != null) {
            scoreEntity.setCreateBy(requestUser.getUserName());
        }
        // createTime 由 @TableField(fill = FieldFill.INSERT) 自动填充
        scoreDao.insert(scoreEntity);
        return ResponseDTO.ok();
    }

    /**
     * 更新
     *
     */
    public ResponseDTO<String> update(ScoreUpdateForm updateForm) {
        ScoreEntity scoreEntity = SmartBeanUtil.copy(updateForm, ScoreEntity.class);
        scoreDao.updateById(scoreEntity);
        return ResponseDTO.ok();
    }

    /**
     * 批量删除
     */
    public ResponseDTO<String> batchDelete(List<Long> idList) {
        if (CollectionUtils.isEmpty(idList)){
            return ResponseDTO.ok();
        }

        scoreDao.deleteBatchIds(idList);
        return ResponseDTO.ok();
    }

    /**
     * 单个删除
     */
    public ResponseDTO<String> delete(Long id) {
        if (null == id){
            return ResponseDTO.ok();
        }

        scoreDao.deleteById(id);
        return ResponseDTO.ok();
    }

    /**
     * 班级导出统计
     */
    public ResponseDTO<List<Map<String, Object>>> queryExportStats() {
        return ResponseDTO.ok(scoreDao.queryExportStats());
    }

    /**
     * 课程属性使用分布
     */
    public ResponseDTO<List<Map<String, Object>>> queryAttributeStats() {
        return ResponseDTO.ok(scoreDao.queryAttributeStats());
    }
}
