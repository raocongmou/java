package org.dromara.system.service;

import org.dromara.system.domain.IeTransportcot;
import org.dromara.system.domain.vo.IeTransportcotVo;
import org.dromara.system.domain.bo.IeTransportcotBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 运输公司资料Service接口
 *
 * @author Xsx
 * @date 2025-02-27
 */
public interface IIeTransportcotService {

    /**
     * 查询运输公司
     *
     * @param TransCoNo 主键
     * @return 运输公司
     */
    IeTransportcotVo queryById(String TransCoNo);

    /**
     * 分页查询运输公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 运输公司分页列表
     */
    TableDataInfo<IeTransportcotVo> queryPageList(IeTransportcotBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的运输公司列表
     *
     * @param bo 查询条件
     * @return 运输公司列表
     */
    List<IeTransportcotVo> queryList(IeTransportcotBo bo);

    /**
     * 新增运输公司
     *
     * @param bo 运输公司
     * @return 是否新增成功
     */
    String insertByBo(IeTransportcotBo bo);

    /**
     * 修改运输公司
     *
     * @param bo 运输公司
     * @return 是否修改成功
     */
    Map<String,Object> updateByBo(IeTransportcotBo bo);

    /**
     * 校验并批量删除运输公司信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeTransportcotBo> IeTransportcotBos);
}
