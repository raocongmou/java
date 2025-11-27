package org.dromara.system.service;

import org.dromara.system.domain.DataPermissionsOnlyuser;
import org.dromara.system.domain.vo.DataPermissionsOnlyuserVo;
import org.dromara.system.domain.bo.DataPermissionsOnlyuserBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 数据权限最终转换Service接口
 *
 * @author Xsx
 * @date 2024-12-26
 */
public interface IDataPermissionsOnlyuserService {

    /**
     * 查询数据权限最终转换
     *
     * @param permissionsuId 主键
     * @return 数据权限最终转换
     */
    DataPermissionsOnlyuserVo queryById(Long permissionsuId);

    DataPermissionsOnlyuser queryByweiyi(DataPermissionsOnlyuser dpu);

    /**
     * 分页查询数据权限最终转换列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据权限最终转换分页列表
     */
    TableDataInfo<DataPermissionsOnlyuserVo> queryPageList(DataPermissionsOnlyuserBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的数据权限最终转换列表
     *
     * @param bo 查询条件
     * @return 数据权限最终转换列表
     */
    List<DataPermissionsOnlyuserVo> queryList(DataPermissionsOnlyuserBo bo);

    /**
     * 新增数据权限最终转换
     *
     * @param bo 数据权限最终转换
     * @return 是否新增成功
     */
    Boolean insertByBo(DataPermissionsOnlyuserBo bo);

    /**
     * 修改数据权限最终转换
     *
     * @param bo 数据权限最终转换
     * @return 是否修改成功
     */
    Boolean updateByBo(DataPermissionsOnlyuserBo bo);

    /**
     * 校验并批量删除数据权限最终转换信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    void insertByListAndIgnore(ArrayList<DataPermissionsOnlyuser> dpus);
}
