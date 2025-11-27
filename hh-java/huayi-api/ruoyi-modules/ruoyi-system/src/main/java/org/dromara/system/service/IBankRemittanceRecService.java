package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.BankRemittanceRecBo;
import org.dromara.system.domain.bo.BankRemittanceRecGenBo;
import org.dromara.system.domain.vo.BankRemittanceRecVo;

import java.util.Collection;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author Xsx
 * @date 2025-02-06
 */
public interface IBankRemittanceRecService {

    /**
     * 查询【请填写功能名称】
     *
     * @param ORISEQ 主键
     * @return 【请填写功能名称】
     */
    BankRemittanceRecVo queryById(String ORISEQ);

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    TableDataInfo<BankRemittanceRecVo> queryPageList(BankRemittanceRecBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    List<BankRemittanceRecVo> queryList(BankRemittanceRecBo bo);

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    Boolean insertByBo(BankRemittanceRecBo bo);

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    Boolean updateByBo(BankRemittanceRecBo bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 生成水单
     */
    void gen(BankRemittanceRecGenBo bo);

}
