package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeInvcontactinfo;
import org.dromara.system.domain.bo.IeInvcontactinfoBo;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * 单证联系信息Service接口
 *
 * @author Xsx
 * @date 2025-01-07
 */
public interface IIeInvcontactinfoService {

    /**
     * 查询单证联系信息
     *
     * @param ContactInfoID 主键
     * @return 单证联系信息
     */
    IeInvcontactinfoVo queryById(Long ContactInfoID);

    /**
     * 分页查询单证联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证联系信息分页列表
     */
    TableDataInfo<IeInvcontactinfoVo> queryPageList(IeInvcontactinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的单证联系信息列表
     *
     * @param bo 查询条件
     * @return 单证联系信息列表
     */
    List<IeInvcontactinfoVo> queryList(IeInvcontactinfoBo bo);

    /**
     * 新增单证联系信息
     *
     * @param bo 单证联系信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvcontactinfoBo bo);

    /**
     * 修改单证联系信息
     *
     * @param bo 单证联系信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvcontactinfoBo bo);

    /**
     * 校验并批量删除单证联系信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    HashMap<String, Object> getInvContactInfoByInvoiceNo(String InvoiceNo);




    boolean insertBatch(List<IeInvcontactinfoBo> ieInvcontactinfoBos);

    void updateList(ArrayList<IeInvcontactinfo> ieInvcontactinfos);

    boolean removeallByinvoiceNos(String[] invoiceNos);

    IeCmpytinfotVo getDefContactInfo();
}
