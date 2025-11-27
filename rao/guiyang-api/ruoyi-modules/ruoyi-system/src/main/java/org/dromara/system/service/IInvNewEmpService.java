package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.InvNewEmp;
import org.dromara.system.domain.vo.InvNewEmpVo;
import org.dromara.system.domain.bo.InvNewEmpBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 新增客户Service接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
public interface IInvNewEmpService {

    /**
     * 查询新增客户
     *
     * @param id 主键
     * @return 新增客户
     */
    InvNewEmpVo queryById(Long id);

    /**
     * 分页查询新增客户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 新增客户分页列表
     */
    TableDataInfo<InvNewEmpVo> queryPageList(InvNewEmpBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的新增客户列表
     *
     * @param bo 查询条件
     * @return 新增客户列表
     */
    List<InvNewEmpVo> queryList(InvNewEmpBo bo);

    /**
     * 新增新增客户
     *
     * @param bo 新增客户
     * @return 是否新增成功
     */
    Boolean insertByBo(InvNewEmpBo bo);

    /**
     * 修改新增客户
     *
     * @param bo 新增客户
     * @return 是否修改成功
     */
    Boolean updateByBo(InvNewEmpBo bo);

    /**
     * 校验并批量删除新增客户信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<InvNewEmpBo> InvNewEmpBos);

    TableDataInfo<InvNewEmpVo> queryNewEmpPageList(InvNewEmpBo bo, PageQuery pageQuery);

    TableDataInfo<JSONObject> queryBaoguan(JSONObject bo,PageQuery pageQuery);
}
