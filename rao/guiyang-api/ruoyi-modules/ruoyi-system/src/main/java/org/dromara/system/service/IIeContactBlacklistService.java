package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeContactBlacklist;
import org.dromara.system.domain.bo.IeContactBlacklistBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeContactBlacklistVo;

import java.util.Collection;
import java.util.List;

/**
 * 非实时结汇客户Service接口
 *
 * @author Xsx
 * @date 2025-02-05
 */
public interface IIeContactBlacklistService extends IService<IeContactBlacklist> {

    /**
     * 查询非实时结汇客户
     *
     * @param docid 主键
     * @return 非实时结汇客户
     */
    IeContactBlacklistVo queryById(Long docid);

    /**
     * 分页查询非实时结汇客户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 非实时结汇客户分页列表
     */
    TableDataInfo<IeContactBlacklistVo> queryPageList(IeContactBlacklistBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的非实时结汇客户列表
     *
     * @param bo 查询条件
     * @return 非实时结汇客户列表
     */
    List<IeContactBlacklistVo> queryList(IeContactBlacklistBo bo);

    /**
     * 新增非实时结汇客户
     *
     * @param bo 非实时结汇客户
     * @return 是否新增成功
     */
    Long insertByBo(IeContactBlacklistBo bo);

    /**
     * 修改非实时结汇客户
     *
     * @param bo 非实时结汇客户
     * @return 是否修改成功
     */
    Long updateByBo(IeContactBlacklistBo bo);

    /**
     * 校验并批量删除非实时结汇客户信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeContactBlacklistBo> IeContactBlacklistBos);

    boolean auditapply(spFileaudit spf, Long userId);

    boolean auditcancel(spFileaudit spf, Long userId);


    boolean updateFlag1(Long docid, Long flag1);
}
