package net.lab1024.sa.admin.module.business.major.service;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.stream.Collectors;
import net.lab1024.sa.admin.module.business.major.dao.MajorDao;
import net.lab1024.sa.admin.module.business.major.domain.entity.MajorEntity;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorAddForm;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorBatchAddItem;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorQueryForm;
import net.lab1024.sa.admin.module.business.major.domain.form.MajorUpdateForm;
import net.lab1024.sa.admin.module.business.major.domain.vo.MajorBatchAddVO;
import net.lab1024.sa.admin.module.business.major.domain.vo.MajorVO;
import net.lab1024.sa.admin.module.business.major.manager.MajorManager;
import net.lab1024.sa.base.common.util.SmartBeanUtil;
import net.lab1024.sa.base.common.util.SmartPageUtil;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import net.lab1024.sa.base.common.domain.PageResult;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * 班级专业信息表 Service
 *
 * @Author loong
 * @Date 2026-04-25 17:37:50
 * @Copyright gduf
 */

@Service
public class MajorService {

    @Resource
    private MajorDao majorDao;

    @Resource
    private MajorManager majorManager;

    /**
     * 分页查询
     */
    public PageResult<MajorVO> queryPage(MajorQueryForm queryForm) {
        Page<?> page = SmartPageUtil.convert2PageQuery(queryForm);
        List<MajorVO> list = majorDao.queryPage(page, queryForm);
        return SmartPageUtil.convert2PageResult(page, list);
    }

    /**
     * 添加
     */
    public ResponseDTO<String> add(MajorAddForm addForm) {
        MajorEntity majorEntity = SmartBeanUtil.copy(addForm, MajorEntity.class);
        majorDao.insert(majorEntity);
        return ResponseDTO.ok();
    }

    /**
     * 更新
     *
     */
    public ResponseDTO<String> update(MajorUpdateForm updateForm) {
        MajorEntity majorEntity = SmartBeanUtil.copy(updateForm, MajorEntity.class);
        majorDao.updateById(majorEntity);
        return ResponseDTO.ok();
    }

    /**
     * 批量删除
     */
    public ResponseDTO<String> batchDelete(List<Long> idList) {
        if (CollectionUtils.isEmpty(idList)){
            return ResponseDTO.ok();
        }

        majorDao.deleteBatchIds(idList);
        return ResponseDTO.ok();
    }

    /**
     * 单个删除
     */
    public ResponseDTO<String> delete(Long id) {
        if (null == id){
            return ResponseDTO.ok();
        }

        majorDao.deleteById(id);
        return ResponseDTO.ok();
    }

    /**
     * 批量新增（去重：根据 majorEnid 判断）
     */
    public ResponseDTO<MajorBatchAddVO> addBatch(List<MajorBatchAddItem> itemList) {
        if (CollectionUtils.isEmpty(itemList)) {
            return ResponseDTO.ok(new MajorBatchAddVO(0, 0));
        }

        // 查询已存在的 majorEnid
        Set<String> existingEnids = new HashSet<>(majorDao.queryAllEnid());

        // 过滤：计算重复数 + 筛选不存在的记录
        int total = itemList.size();
        List<MajorEntity> toInsert = itemList.stream()
                .filter(item -> item.getMajorEnid() != null && !existingEnids.contains(item.getMajorEnid()))
                .map(item -> SmartBeanUtil.copy(item, MajorEntity.class))
                .collect(Collectors.toList());

        int duplicate = total - toInsert.size();

        if (!toInsert.isEmpty()) {
            // 一条 SQL 批量插入，远快于 saveBatch 逐条插入
            majorDao.insertBatch(toInsert);
        }

        return ResponseDTO.ok(new MajorBatchAddVO(toInsert.size(), duplicate));
    }

    /**
     * 查询所有班级
     */
    public ResponseDTO<List<Map<String, Object>>> listAllMajor() {
        List<Map<String, Object>> list = majorDao.listAllMajor();
        return ResponseDTO.ok(list);
    }

    /**
     * 查询所有班级（含年级信息），用于多班级导出时按年级分组
     */
    public ResponseDTO<List<MajorVO>> listAllWithGrade() {
        List<MajorVO> list = majorDao.listAllWithGrade();
        return ResponseDTO.ok(list);
    }
}
