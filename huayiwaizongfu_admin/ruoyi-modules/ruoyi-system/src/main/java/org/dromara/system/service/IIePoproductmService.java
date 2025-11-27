package org.dromara.system.service;

import org.dromara.system.domain.IePoproductm;
import org.dromara.system.domain.vo.IePoproductmVo;
import org.dromara.system.domain.bo.IePoproductmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内采购合同-商品清单Service接口
 *
 * @author Xsx
 * @date 2025-01-16
 */
public interface IIePoproductmService {

    /**
     * 查询国内采购合同-商品清单
     *
     * @param POProductID 主键
     * @return 国内采购合同-商品清单
     */
    IePoproductmVo queryById(Long POProductID);

    /**
     * 分页查询国内采购合同-商品清单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同-商品清单分页列表
     */
    TableDataInfo<IePoproductmVo> queryPageList(IePoproductmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内采购合同-商品清单列表
     *
     * @param bo 查询条件
     * @return 国内采购合同-商品清单列表
     */
    List<IePoproductmVo> queryList(IePoproductmBo bo);

    /**
     * 新增国内采购合同-商品清单
     *
     * @param bo 国内采购合同-商品清单
     * @return 是否新增成功
     */
    Boolean insertByBo(IePoproductmBo bo);

    /**
     * 修改国内采购合同-商品清单
     *
     * @param bo 国内采购合同-商品清单
     * @return 是否修改成功
     */
    Boolean updateByBo(IePoproductmBo bo);

    /**
     * 校验并批量删除国内采购合同-商品清单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IePoproductmBo> IePoproductmBos);
}
