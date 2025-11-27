package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeProtocolloc;
import org.dromara.system.domain.bo.IeProtocollocBo;
import org.dromara.system.domain.vo.IeProtocollocExcelVo;
import org.dromara.system.domain.vo.IeProtocollocVo;

import java.util.Collection;
import java.util.List;

/**
 * 出口协议Service接口
 *
 * @author renke
 * @date 2025-01-25
 */
public interface IIeProtocollocService extends IService<IeProtocolloc> {

    /**
     * 查询出口协议
     *
     * @param protocolID 主键
     * @return 出口协议
     */
    IeProtocollocVo queryById(Long protocolID);

    /**
     * 分页查询出口协议列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口协议分页列表
     */
    TableDataInfo<IeProtocollocVo> queryPageList(IeProtocollocBo bo, PageQuery pageQuery, boolean flag);

    /**
     * 查询符合条件的出口协议列表
     *
     * @param bo 查询条件
     * @return 出口协议列表
     */
    List<IeProtocollocExcelVo> queryList(IeProtocollocBo bo);

    /**
     * 新增出口协议
     *
     * @param param 出口协议
     * @return 是否新增成功
     */
    Long insertByBo(JSONObject param);

    /**
     * 修改出口协议
     *
     * @param param 出口协议
     * @return 是否修改成功
     */
    Boolean updateByBo(JSONObject param);

    /**
     * 校验并批量删除出口协议信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean insertBatch(List<IeProtocollocBo> IeProtocollocBos);
}
