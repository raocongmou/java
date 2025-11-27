package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IeJesuanPay;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.system.domain.vo.IeJesuanPayVo;
import org.dromara.system.domain.bo.IeJesuanPayBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 出口结算单付款信息Service接口
 *
 * @author Xsx
 * @date 2025-01-20
 */
public interface IIeJesuanPayService {

    /**
     * 查询出口结算单付款信息
     *
     * @param MID 主键
     * @return 出口结算单付款信息
     */
    IeJesuanPayVo queryById(Long MID);

    /**
     * 分页查询出口结算单付款信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口结算单付款信息分页列表
     */
    TableDataInfo<IeJesuanPayVo> queryPageList(IeJesuanPayBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口结算单付款信息列表
     *
     * @param bo 查询条件
     * @return 出口结算单付款信息列表
     */
    List<IeJesuanPayVo> queryList(IeJesuanPayBo bo);

    /**
     * 新增出口结算单付款信息
     *
     * @param bo 出口结算单付款信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeJesuanPayBo bo);

    /**
     * 修改出口结算单付款信息
     *
     * @param bo 出口结算单付款信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeJesuanPayBo bo);

    /**
     * 校验并批量删除出口结算单付款信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeJesuanPayBo> IeJesuanPayBos);


    void add(JSONObject param, IeJiesuanSBo iejiesuanSBo);

    void edit(JSONObject param, IeJiesuanSBo iejiesuanSBo);

    void delList(List<IeJesuanPayBo> ieJesuanPayBosremove);

    void updateList(List<IeJesuanPayBo> ieJesuanPayBosupdate);
}
