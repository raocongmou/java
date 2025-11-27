package org.dromara.system.service;

import cn.hutool.core.lang.Dict;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.system.domain.RolelimitTableandview;
import org.dromara.system.domain.vo.RolelimitTableandviewVo;
import org.dromara.system.domain.bo.RolelimitTableandviewBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * 角色数据权限信息Service接口
 *
 * @author Xsx
 * @date 2024-12-16
 */
public interface IRolelimitTableandviewService {

    /**
     * 查询角色数据权限信息
     *
     * @param roletableId 主键
     * @return 角色数据权限信息
     */
    HashMap<String, Object> queryById(Long roletableId);

    /**
     * 分页查询角色数据权限信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 角色数据权限信息分页列表
     */
    TableDataInfo<RolelimitTableandviewVo> queryPageList(RolelimitTableandviewBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的角色数据权限信息列表
     *
     * @param bo 查询条件
     * @return 角色数据权限信息列表
     */
    List<RolelimitTableandviewVo> queryList(RolelimitTableandviewBo bo);


    @DSTransactional
    @DS("#dataName")
    Boolean insertTableandview(HashMap<String, Object> param, String dataName);

    @DS("#dataName")
    List<Dict> selectDbTableColumnsByName(String tableName, String dataName);

    /**
     * 新增角色数据权限信息
     *
     * @param bo 角色数据权限信息
     * @return 是否新增成功
     */
    Boolean insertByBo(RolelimitTableandviewBo bo);

    /**
     * 修改角色数据权限信息
     *
     * @param bo 角色数据权限信息
     * @return 是否修改成功
     */
    Boolean updateByBo(RolelimitTableandviewBo bo);

    /**
     * 校验并批量删除角色数据权限信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    @DS("#genTable.dataName")
    IPage<Dict> selectPageDbListForRole(PageQuery pageQuery,String dataName,Dict genTable);


    @DSTransactional
    void importcolumn(String table, String type, String dataName);
}
