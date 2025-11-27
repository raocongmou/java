package org.dromara.system.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.dromara.system.domain.IeInvcontactinfo;
import org.dromara.system.domain.IeInvcontactinfopending;
import org.dromara.system.domain.vo.IeInvcontactinfopendingVo;
import org.dromara.system.domain.bo.IeInvcontactinfopendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.*;

/**
 * 单证受理联系信息Service接口
 *
 * @author Xsx
 * @date 2025-08-01
 */
public interface IIeInvcontactinfopendingService {

    /**
     * 查询单证受理联系信息
     *
     * @param ContactInfoID 主键
     * @return 单证受理联系信息
     */
    IeInvcontactinfopendingVo queryById(Long ContactInfoID);

    /**
     * 分页查询单证受理联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证受理联系信息分页列表
     */
    TableDataInfo<IeInvcontactinfopendingVo> queryPageList(IeInvcontactinfopendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的单证受理联系信息列表
     *
     * @param bo 查询条件
     * @return 单证受理联系信息列表
     */
    List<IeInvcontactinfopendingVo> queryList(IeInvcontactinfopendingBo bo);

    /**
     * 新增单证受理联系信息
     *
     * @param bo 单证受理联系信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvcontactinfopendingBo bo);

    /**
     * 修改单证受理联系信息
     *
     * @param bo 单证受理联系信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvcontactinfopendingBo bo);

    /**
     * 校验并批量删除单证受理联系信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeInvcontactinfopendingBo> IeInvcontactinfopendingBos);

    void updateList(ArrayList<IeInvcontactinfopending> ieInvcontactinfos);

    boolean removeallByinvoiceNos(String[] invoiceNos);

    Map<String, IeInvcontactinfopending> getContactinfos(String invoiceNo);

    HashMap<String, Object> getInvContactInfoByInvoiceNo(String invoiceNo);

    HashMap<String, Object> getInvContactInfoByUniqueid(Integer invsid);
}
