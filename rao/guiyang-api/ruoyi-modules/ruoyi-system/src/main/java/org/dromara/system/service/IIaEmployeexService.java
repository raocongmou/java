package org.dromara.system.service;

import cn.hutool.core.lang.Dict;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.system.domain.IaEmployeex;
import org.dromara.system.domain.IeConsignJzdetail;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.HrWorkexperienceBo;
import org.dromara.system.domain.excelvo.IaEmployeexExcelVo;
import org.dromara.system.domain.excelvo.WeiTuoFangExcelVo;
import org.dromara.system.domain.vo.HrWorkexperienceVo;
import org.dromara.system.domain.vo.IaEmployeexVo;
import org.dromara.system.domain.bo.IaEmployeexBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.OrganizationVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 用户信息Service接口
 *
 * @author Xsx
 * @date 2025-01-25
 */
public interface IIaEmployeexService {

    /**
     * 查询用户信息
     *
     * @param EmployeeID 主键
     * @return 用户信息
     */
    IaEmployeexVo queryById(Long EmployeeID);

    /**
     * 分页查询用户信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户信息分页列表
     */
    TableDataInfo<IaEmployeexVo> queryPageList(IaEmployeexBo bo, PageQuery pageQuery);

    TableDataInfo<IaEmployeexVo> queryPageListHzf(IaEmployeexBo bo, PageQuery pageQuery);

    TableDataInfo<IaEmployeexVo> queryPageListHzfWithWork(IaEmployeexBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户信息列表
     *
     * @param bo 查询条件
     * @return 用户信息列表
     */
    List<IaEmployeexVo> queryList(IaEmployeexBo bo);

    /**
     * 新增用户信息
     *
     * @param bo 用户信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IaEmployeexBo bo);

    /**
     * 修改用户信息
     *
     * @param bo 用户信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IaEmployeexBo bo);

    /**
     * 校验并批量删除用户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IaEmployeexBo> IaEmployeexBos);

    List<WeiTuoFangExcelVo> exportWeiTuoFangList(VEmp bo, Integer issearch);

    Page<IeConsignJzdetail> getJiezhuan(VEmp bo, PageQuery pageQuery);

    TableDataInfo<Dict> getWeiTuoFangList(VEmp bo, PageQuery pageQuery, Integer issearch);

    IaEmployeexVo queryByWrappers(LambdaQueryWrapper<IaEmployeex> law);

    Long addHzf(JSONObject param);

    int editHzf(JSONObject param);

    List<HrWorkexperienceVo> listForHrWork(HrWorkexperienceBo bo);

    int delHZF(List<Long> employeeIDs);

    List<IaEmployeexExcelVo> parseEmployeeX(List<IaEmployeexVo> iaEmployeexExcelVos);

    List<IaEmployeexExcelVo> parseEmployeeXHZF(List<IaEmployeexVo> rows);

    Map<String, Object> parseEmployeeXHZFForWork(List<IaEmployeexVo> iaEmployeexVos);
}
