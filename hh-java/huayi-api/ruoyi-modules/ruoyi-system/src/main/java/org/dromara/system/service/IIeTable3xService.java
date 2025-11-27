package org.dromara.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.HrDepartmentx;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.HrEmployeexBo;
import org.dromara.system.domain.bo.IeTable3xBo;
import org.dromara.system.domain.vo.IeTable3xVo;
import org.dromara.system.domain.vo.SysDictDataVo;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * SQLservice数据字典Service接口
 *
 * @author Xsx
 * @date 2025-01-06
 */
public interface IIeTable3xService {

    /**
     * 查询SQLservice数据字典
     *
     * @param RefID 主键
     * @return SQLservice数据字典
     */
    IeTable3xVo queryById(Long RefID);

    /**
     * 分页查询SQLservice数据字典列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return SQLservice数据字典分页列表
     */
    TableDataInfo<IeTable3xVo> queryPageList(IeTable3xBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的SQLservice数据字典列表
     *
     * @param bo 查询条件
     * @return SQLservice数据字典列表
     */
    List<IeTable3xVo> queryList(IeTable3xBo bo);

    /**
     * 新增SQLservice数据字典
     *
     * @param bo SQLservice数据字典
     * @return 是否新增成功
     */
    Boolean insertByBo(IeTable3xBo bo);

    /**
     * 修改SQLservice数据字典
     *
     * @param bo SQLservice数据字典
     * @return 是否修改成功
     */
    Boolean updateByBo(IeTable3xBo bo);

    /**
     * 校验并批量删除SQLservice数据字典信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    List<SysDictDataVo> selectDictDataByType(String dictType,String iDfield);

    Page<VEmp> getkehu(Long userId, VEmp bo, PageQuery pageQuery);


    Page<VEmp> getkehuForAll(VEmp bo, PageQuery pageQuery);

    Page<VEmp> getkehubyjiesuan(Long userId, HrEmployeexBo bo, PageQuery pageQuery, Long empFlag);

    Page<VEmp> getjiesuanyuan(VEmp bo, PageQuery pageQuery);

    Page<VEmp> getdanzyuan(VEmp bo, PageQuery pageQuery);

    HashMap<String, Object> getemployeeinfo(String username, String type);

    IPage<HrDepartmentx> getdept(HrDepartmentx bo, PageQuery pageQuery);

    Page<VEmp> queryVEmpPageList(VEmp bo, PageQuery pageQuery);

    TableDataInfo<IeTable3xVo> getSensitiveMatters(IeTable3xBo bo, PageQuery pageQuery);

}
