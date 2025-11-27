package org.dromara.system.service;

import org.dromara.system.domain.ReviewedInfo;
import org.dromara.system.domain.vo.ReviewedInfoVo;
import org.dromara.system.domain.bo.ReviewedInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户待审批记录Service接口
 *
 * @author Xsx
 * @date 2025-07-15
 */
public interface IReviewedInfoService {

    /**
     * 查询用户待审批记录
     *
     * @param pkid 主键
     * @return 用户待审批记录
     */
    ReviewedInfoVo queryById(Long pkid);

    /**
     * 分页查询用户待审批记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户待审批记录分页列表
     */
    TableDataInfo<ReviewedInfoVo> queryPageList(ReviewedInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户待审批记录列表
     *
     * @param bo 查询条件
     * @return 用户待审批记录列表
     */
    List<ReviewedInfoVo> queryList(ReviewedInfoBo bo);

    /**
     * 新增用户待审批记录
     *
     * @param bo 用户待审批记录
     * @return 是否新增成功
     */
    Boolean insertByBo(ReviewedInfoBo bo);

    /**
     * 修改用户待审批记录
     *
     * @param bo 用户待审批记录
     * @return 是否修改成功
     */
    Boolean updateByBo(ReviewedInfoBo bo);

    /**
     * 校验并批量删除用户待审批记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<ReviewedInfoBo> ReviewedInfoBos);
}
