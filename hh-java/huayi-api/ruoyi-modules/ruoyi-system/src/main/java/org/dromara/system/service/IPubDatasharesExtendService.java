package org.dromara.system.service;

import org.dromara.system.domain.PubDatasharesExtend;
import org.dromara.system.domain.vo.PubDatasharesExtendVo;
import org.dromara.system.domain.bo.PubDatasharesExtendBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 数据共享权限Service接口
 *
 * @author Xsx
 * @date 2025-06-25
 */
public interface IPubDatasharesExtendService {

    /**
     * 查询数据共享权限
     *
     * @param pkid 主键
     * @return 数据共享权限
     */
    PubDatasharesExtendVo queryById(Long pkid);

    /**
     * 分页查询数据共享权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据共享权限分页列表
     */
    TableDataInfo<PubDatasharesExtendVo> queryPageList(PubDatasharesExtendBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的数据共享权限列表
     *
     * @param bo 查询条件
     * @return 数据共享权限列表
     */
    List<PubDatasharesExtendVo> queryList(PubDatasharesExtendBo bo);

    /**
     * 新增数据共享权限
     *
     * @param bo 数据共享权限
     * @return 是否新增成功
     */
    Boolean insertByBo(PubDatasharesExtendBo bo);

    /**
     * 修改数据共享权限
     *
     * @param bo 数据共享权限
     * @return 是否修改成功
     */
    Boolean updateByBo(PubDatasharesExtendBo bo);

    /**
     * 校验并批量删除数据共享权限信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubDatasharesExtendBo> PubDatasharesExtendBos);
}
