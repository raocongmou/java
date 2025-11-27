package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.HhywRecpayregistm;
import org.dromara.system.domain.HhywRecpayregists;
import org.dromara.system.domain.vo.HhywRecpayregistsVo;
import org.dromara.system.domain.bo.HhywRecpayregistsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 收款登记Service接口
 *
 * @author Xsx
 * @date 2025-08-14
 */
public interface IHhywRecpayregistsService {

    /**
     * 查询收款登记
     *
     * @param rano 主键
     * @return 收款登记
     */
//    HhywRecpayregistsVo queryById(String rano);
    Map<String, Object> queryById(String rano);

    /**
     * 分页查询收款登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 收款登记分页列表
     */
    TableDataInfo<HhywRecpayregistsVo> queryPageList(HhywRecpayregistsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的收款登记列表
     *
     * @param bo 查询条件
     * @return 收款登记列表
     */
    List<HhywRecpayregistsVo> queryList(HhywRecpayregistsBo bo);

    /**
     * 新增收款登记
     *
     * @return 是否新增成功
     */

    HhywRecpayregistsVo insertByBo(JSONObject param);

    /**
     * 修改收款登记
     * 收款登记
     *
     * @return 是否修改成功
     */
    HhywRecpayregistsVo updateByBo(JSONObject param);

    /**
     * 校验并批量删除收款登记信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    boolean insertBatch(List<HhywRecpayregistsBo> HhywRecpayregistsBos);


    Map<String, Object> confirmByRano(String rano);

    Map<String, Object> unconfirmByRano(String rano);

    // Service 接口
    List<Map<String, Object>> queryFlatByOrderno(String invoicNo);


}
