package net.lab1024.sa.admin.module.business.major.dao;

import java.util.List;
import net.lab1024.sa.admin.module.business.major.domain.entity.MajorEntity;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorQueryForm;
import net.lab1024.sa.admin.module.business.major.domain.vo.MajorVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 班级专业信息表 Dao
 *
 * @Author loong
 * @Date 2026-04-25 17:37:50
 * @Copyright gduf
 */

@Mapper
public interface MajorDao extends BaseMapper<MajorEntity> {

    /**
     * 分页 查询
     */
    List<MajorVO> queryPage(Page page, @Param("queryForm") MajorQueryForm queryForm);

    /**
     * 查询所有班级代码
     */
    @Select("SELECT major_enid FROM t_major")
    List<String> queryAllEnid();

    /**
     * 批量插入
     */
    int insertBatch(@Param("list") List<MajorEntity> list);

    /**
     * 查询所有班级（返回名称和编号），按年级从大到小排序
     */
    @Select("SELECT major_name, major_id FROM t_major ORDER BY major_name DESC")
    List<Map<String, Object>> listAllMajor();

    /**
     * 查询所有班级（含年级编号），用于多班级导出时按年级分组，年级从大到小
     */
    @Select("SELECT id, grade_id AS gradeId, major_id AS majorId, major_name AS majorName, major_specialized AS majorSpecialized FROM t_major ORDER BY grade_id DESC, major_specialized, major_id")
    List<MajorVO> listAllWithGrade();

}
