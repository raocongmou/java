package org.dromara.system.service;

import org.dromara.system.domain.HhywCriditletter;
import org.dromara.system.domain.vo.HhywCriditletterVo;
import org.dromara.system.domain.bo.HhywCriditletterBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 信用证资料Service接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
public interface IHhywCriditletterService {

    /**
     * 查询信用证资料
     *
     * @param impnoticsid 主键
     * @return 信用证资料
     */
    HhywCriditletterVo queryById(Long impnoticsid);

    /**
     * 分页查询信用证资料列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 信用证资料分页列表
     */
    TableDataInfo<HhywCriditletterVo> queryPageList(HhywCriditletterBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的信用证资料列表
     *
     * @param bo 查询条件
     * @return 信用证资料列表
     */
    List<HhywCriditletterVo> queryList(HhywCriditletterBo bo);

    /**
     * 新增信用证资料
     *
     * @param bo 信用证资料
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywCriditletterBo bo);

    /**
     * 修改信用证资料
     *
     * @param bo 信用证资料
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywCriditletterBo bo);

    /**
     * 校验并批量删除信用证资料信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywCriditletterBo> HhywCriditletterBos);
}
