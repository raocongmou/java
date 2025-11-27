package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.system.domain.PubDatashares;
import org.dromara.system.domain.bo.PubDatasharegrpBo;
import org.dromara.system.domain.vo.PubDatasharegrpVo;
import org.dromara.system.domain.vo.PubDatasharesVo;
import org.dromara.system.domain.bo.PubDatasharesBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 数据共享Service接口
 *
 * @author Xsx
 * @date 2025-07-03
 */
public interface IPubDatasharesService {

    /**
     * 查询数据共享
     *
     * @param datashareid 主键
     * @return 数据共享
     */
    PubDatasharesVo queryById(Long datashareid);

    /**
     * 分页查询数据共享列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据共享分页列表
     */
    TableDataInfo<PubDatasharesVo> queryPageList(PubDatasharesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的数据共享列表
     *
     * @param bo 查询条件
     * @return 数据共享列表
     */
    List<PubDatasharesVo> queryList(PubDatasharesBo bo);

    /**
     * 新增数据共享
     *
     * @param bo 数据共享
     * @return 是否新增成功
     */
    Boolean insertByBo(PubDatasharesBo bo);

    /**
     * 修改数据共享
     *
     * @param bo 数据共享
     * @return 是否修改成功
     */
    Boolean updateByBo(PubDatasharesBo bo);

    /**
     * 校验并批量删除数据共享信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubDatasharesBo> PubDatasharesBos);

}
