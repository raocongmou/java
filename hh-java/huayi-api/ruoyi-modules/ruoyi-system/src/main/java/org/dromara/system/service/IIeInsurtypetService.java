package org.dromara.system.service;

import org.dromara.system.domain.IeInsurtypet;
import org.dromara.system.domain.vo.IeInsurtypetVo;
import org.dromara.system.domain.bo.IeInsurtypetBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 保险险种管理Service接口
 *
 * @author skype
 * @date 2025-03-11
 */
public interface IIeInsurtypetService {

    /**
     * 查询保险险种管理
     *
     * @param InsurType 主键
     * @return 保险险种管理
     */
    IeInsurtypetVo queryById(String InsurType);

    /**
     * 分页查询保险险种管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险险种管理分页列表
     */
    TableDataInfo<IeInsurtypetVo> queryPageList(IeInsurtypetBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的保险险种管理列表
     *
     * @param bo 查询条件
     * @return 保险险种管理列表
     */
    List<IeInsurtypetVo> queryList(IeInsurtypetBo bo);

    /**
     * 新增保险险种管理
     *
     * @param bo 保险险种管理
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInsurtypetBo bo);

    /**
     * 修改保险险种管理
     *
     * @param bo 保险险种管理
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInsurtypetBo bo);

    /**
     * 校验并批量删除保险险种管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeInsurtypetBo> IeInsurtypetBos);
}
