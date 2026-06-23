package net.lab1024.sa.admin.module.business.score.dao;

import java.util.List;
import net.lab1024.sa.admin.module.business.score.domain.entity.ScoreEntity;
import net.lab1024.sa.admin.module.business.score.domain.form.ScoreQueryForm;
import net.lab1024.sa.admin.module.business.score.domain.vo.ScoreVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

/**
 * 成绩导出记录表 Dao
 *
 * @Author loong
 * @Date 2026-04-25 20:34:01
 * @Copyright gduf
 */

@Mapper
public interface ScoreDao extends BaseMapper<ScoreEntity> {

    /**
     * 分页 查询
     *
     * @param page
     * @param queryForm
     * @return
     */
    List<ScoreVO> queryPage(Page page, @Param("queryForm") ScoreQueryForm queryForm);

}
