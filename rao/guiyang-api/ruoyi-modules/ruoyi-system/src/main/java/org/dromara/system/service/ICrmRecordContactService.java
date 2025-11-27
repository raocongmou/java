package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.CrmRecordContactBo;
import org.dromara.system.domain.vo.CrmRecordContactVo;

import java.util.Collection;
import java.util.List;

/**
 * 跟进记录Service接口
 *
 * @author LionLi
 * @date 2025-08-04
 */
public interface ICrmRecordContactService {

    /**
     * 查询跟进记录
     *
     * @param id 主键
     * @return 跟进记录
     */
    CrmRecordContactVo queryById(Long id);

    /**
     * 分页查询跟进记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 跟进记录分页列表
     */
    TableDataInfo<CrmRecordContactVo> queryPageList(CrmRecordContactBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的跟进记录列表
     *
     * @param bo 查询条件
     * @return 跟进记录列表
     */
    List<CrmRecordContactVo> queryList(CrmRecordContactBo bo);

    /**
     * 新增跟进记录
     *
     * @param bo 跟进记录
     * @return 是否新增成功
     */
    Boolean insertByBo(CrmRecordContactBo bo);

    /**
     * 修改跟进记录
     *
     * @param bo 跟进记录
     * @return 是否修改成功
     */
    Boolean updateByBo(CrmRecordContactBo bo);

    /**
     * 校验并批量删除跟进记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    void deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    List<CrmRecordContactVo> getItem(Long id, Long recordType);
}
