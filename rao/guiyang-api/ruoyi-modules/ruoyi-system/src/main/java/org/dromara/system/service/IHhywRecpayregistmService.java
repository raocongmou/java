package org.dromara.system.service;

import com.alibaba.fastjson.JSONObject;
import org.dromara.system.domain.HhywRecpayregistm;
import org.dromara.system.domain.vo.HhywRecpayregistmVo;
import org.dromara.system.domain.bo.HhywRecpayregistmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 收款登记明细Service接口
 *
 * @author Xsx
 * @date 2025-08-15
 */
public interface IHhywRecpayregistmService {

    /**
     * 查询收款登记明细
     *
     * @param recmid 主键
     * @return 收款登记明细
     */
    HhywRecpayregistmVo queryById(Long recmid);

    /**
     * 分页查询收款登记明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 收款登记明细分页列表
     */
    TableDataInfo<HhywRecpayregistmVo> queryPageList(HhywRecpayregistmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的收款登记明细列表
     *
     * @param bo 查询条件
     * @return 收款登记明细列表
     */
    List<HhywRecpayregistmVo> queryList(HhywRecpayregistmBo bo);

    /**
     * 新增收款登记明细
     *
     * @param bo 收款登记明细
     * @return 是否新增成功
     */
    HhywRecpayregistmVo insertByBo(HhywRecpayregistmBo bo);

    /**
     * 修改收款登记明细
     *
     * 收款登记明细
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywRecpayregistmBo bo);

    /**
     * 校验并批量删除收款登记明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    Boolean deleteOnlyChildrenByIds(Collection<Long> ids);

    boolean insertBatch(List<HhywRecpayregistmBo> HhywRecpayregistmBos);
}
