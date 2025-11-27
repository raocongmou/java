package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.DataPermissionsNet;
import org.dromara.system.domain.vo.DataPermissionsNetVo;
import org.dromara.system.domain.bo.DataPermissionsNetBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * data_permissions和data_permissions_onlyuser的id关联Service接口
 *
 * @author Xsx
 * @date 2024-12-26
 */
public interface IDataPermissionsNetService extends IService<DataPermissionsNet> {

    /**
     * 查询data_permissions和data_permissions_onlyuser的id关联
     *
     * @param pkid 主键
     * @return data_permissions和data_permissions_onlyuser的id关联
     */
    DataPermissionsNetVo queryById(Long pkid);

    /**
     * 分页查询data_permissions和data_permissions_onlyuser的id关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return data_permissions和data_permissions_onlyuser的id关联分页列表
     */
    TableDataInfo<DataPermissionsNetVo> queryPageList(DataPermissionsNetBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的data_permissions和data_permissions_onlyuser的id关联列表
     *
     * @param bo 查询条件
     * @return data_permissions和data_permissions_onlyuser的id关联列表
     */
    List<DataPermissionsNetVo> queryList(DataPermissionsNetBo bo);

    /**
     * 新增data_permissions和data_permissions_onlyuser的id关联
     *
     * @param bo data_permissions和data_permissions_onlyuser的id关联
     * @return 是否新增成功
     */
    Boolean insertByBo(DataPermissionsNetBo bo);

    /**
     * 修改data_permissions和data_permissions_onlyuser的id关联
     *
     * @param bo data_permissions和data_permissions_onlyuser的id关联
     * @return 是否修改成功
     */
    Boolean updateByBo(DataPermissionsNetBo bo);

    /**
     * 校验并批量删除data_permissions和data_permissions_onlyuser的id关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    void insertByListAndReplace(List<DataPermissionsNet> arraysnet);
}
