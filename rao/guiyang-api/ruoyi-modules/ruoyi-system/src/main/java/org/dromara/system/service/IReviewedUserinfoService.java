package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.vo.ReviewedUserinfoVo;
import org.dromara.system.domain.bo.ReviewedUserinfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 首页注册的待审核用户信息Service接口
 *
 * @author Xsx
 * @date 2025-07-14
 */
public interface IReviewedUserinfoService {

    /**
     * 查询首页注册的待审核用户信息
     *
     * @param pkid 主键
     * @return 首页注册的待审核用户信息
     */
    ReviewedUserinfoVo queryById(Long pkid);

    /**
     * 分页查询首页注册的待审核用户信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 首页注册的待审核用户信息分页列表
     */
    TableDataInfo<ReviewedUserinfoVo> queryPageList(ReviewedUserinfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的首页注册的待审核用户信息列表
     *
     * @param bo 查询条件
     * @return 首页注册的待审核用户信息列表
     */
    List<ReviewedUserinfoVo> queryList(ReviewedUserinfoBo bo);

    /**
     * 新增首页注册的待审核用户信息
     *
     * @param bo 首页注册的待审核用户信息
     * @return 是否新增成功
     */
    Boolean insertByBo(ReviewedUserinfoBo bo);

    /**
     * 修改首页注册的待审核用户信息
     *
     * @param bo 首页注册的待审核用户信息
     * @return 是否修改成功
     */
    Boolean updateByBo(ReviewedUserinfoBo bo);

    /**
     * 校验并批量删除首页注册的待审核用户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<ReviewedUserinfoBo> ReviewedUserinfoBos);

    void createuser(JSONObject pkid);

    void updateCreateStatus(Long pkid);
}
