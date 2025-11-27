package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.HrDepartmentx;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.HrEmployeexBo;
import org.dromara.system.domain.bo.IeTable3xBo;
import org.dromara.system.domain.bo.PubCityxNewBo;
import org.dromara.system.domain.bo.PubStatexNewBo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.service.IIeInvcontactinfoService;
import org.dromara.system.service.IIeTable3xService;
import org.dromara.system.service.IPubCityxNewService;
import org.dromara.system.service.IPubStatexNewService;
import org.dromara.system.service.impl.CommFuncServiceImpl;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * SQLservice数据字典
 * 前端访问路由地址为:/system/Table3X
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/Table3X")
public class IeTable3xController extends BaseController {

    private final IIeTable3xService ieTable3xService;

    /**
     * 查询SQLservice数据字典列表
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeTable3xVo> list(IeTable3xBo bo, PageQuery pageQuery) {
        return ieTable3xService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出SQLservice数据字典列表
     */
    @SaCheckPermission("system:Table3X:export")
    @Log(title = "SQLservice数据字典", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeTable3xBo bo, HttpServletResponse response) {
        List<IeTable3xVo> list = ieTable3xService.queryList(bo);
        ExcelUtil.exportExcel(list, "SQLservice数据字典", IeTable3xVo.class, response);
    }

    /**
     * 获取SQLservice数据字典详细信息
     *
     * @param RefID 主键
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{RefID}")
    public R<IeTable3xVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long RefID) {
        return R.ok(ieTable3xService.queryById(RefID));
    }

    /**
     * 新增SQLservice数据字典
     */
    @SaCheckPermission("system:Table3X:add")
    @Log(title = "SQLservice数据字典", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeTable3xBo bo) {
        return toAjax(ieTable3xService.insertByBo(bo));
    }

    /**
     * 修改SQLservice数据字典
     */
    @SaCheckPermission("system:Table3X:edit")
    @Log(title = "SQLservice数据字典", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeTable3xBo bo) {
        return toAjax(ieTable3xService.updateByBo(bo));
    }

    /**
     * 删除SQLservice数据字典
     *
     * @param RefIDs 主键串
     */
    @SaCheckPermission("system:Table3X:remove")
    @Log(title = "SQLservice数据字典", businessType = BusinessType.DELETE)
    @DeleteMapping("/{RefIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] RefIDs) {
        return toAjax(ieTable3xService.deleteWithValidByIds(List.of(RefIDs), true));
    }


    /**
     * 根据idfield来获取数据字典值
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/table3X")
    public R<List<SysDictDataVo>> listByDataName(String dictType,String idfield) {
        List<SysDictDataVo> data = ieTable3xService.selectDictDataByType(dictType,idfield);
        if (ObjectUtil.isNull(data)) {
            data = new ArrayList<>();
        }
        return R.ok(data);
    }

    @Autowired
    private final CommFuncServiceImpl commFuncService;

    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/kehu")
    public TableDataInfo<VEmp> getkehu(VEmp bo, PageQuery pageQuery,@RequestParam(value ="issearch",defaultValue = "0") Integer issearch) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        if(LoginHelper.isSuperAdmin()){
//            bo.setEmployeeid(1989);
            loginUser.setUserId(1988L);
        }
        Page<VEmp> data = null;
        if (issearch!=null && issearch==1){
             data = ieTable3xService.getkehuForAll(bo, pageQuery);
        }else {
             data = ieTable3xService.getkehu(loginUser.getEmployeeid(),bo, pageQuery);
        }



        return TableDataInfo.build(data);
    }

    /**
     * 获取结算员的客户
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/kehubyjiesuan")
    public TableDataInfo<VEmp> getkehubyjiesuan(VEmp bo, PageQuery pageQuery, Long empFlag) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        if(LoginHelper.isSuperAdmin()){
//            bo.setEmployeeid(1989);
            loginUser.setUserId(1988L);
        }
        Page<VEmp> data = ieTable3xService.getkehubyjiesuan(loginUser.getEmployeeid(),bo, pageQuery, empFlag);


        return TableDataInfo.build(data);
    }

    /**
     * 获取结算员列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/jiesunayuan")
    public TableDataInfo<VEmp> getjiesuanyuan(VEmp bo, PageQuery pageQuery) {

        Page<VEmp> data = ieTable3xService.getjiesuanyuan(bo, pageQuery);


        return TableDataInfo.build(data);
    }


    /**
     * 获取单证员列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/danzyuan")
    public TableDataInfo<VEmp> getdanzyuan(VEmp bo, PageQuery pageQuery) {

        Page<VEmp> data = ieTable3xService.getdanzyuan(bo, pageQuery);


        return TableDataInfo.build(data);
    }

    /**
     * 获取  vemp 用户信息
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/vemplist")
    public TableDataInfo<VEmp> getvemplist(VEmp bo, PageQuery pageQuery) {

        Page<VEmp> data = ieTable3xService.queryVEmpPageList(bo,pageQuery,0);


        return TableDataInfo.build(data);
    }

    /**
     * 获取所有用户信息
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/vempAllList")
    public TableDataInfo<VEmp> getVempAllList(VEmp bo, PageQuery pageQuery) {

        Page<VEmp> data = ieTable3xService.queryVEmpPageList(bo,pageQuery,1);


        return TableDataInfo.build(data);
    }


    /**
     * 获取 业务员 列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/yewuyuanlist")
    public TableDataInfo<VEmp> getyewuyuanlist(VEmp bo, PageQuery pageQuery) {

        Page<VEmp> data = ieTable3xService.queryVEmpPageList(bo,pageQuery,0);


        return TableDataInfo.build(data);
    }


    /**
     * 获取部门信息
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/dept")
    public TableDataInfo<HrDepartmentx> getdept(HrDepartmentx bo, PageQuery pageQuery) {

        IPage<HrDepartmentx> data = ieTable3xService.getdept(bo, pageQuery);


        return TableDataInfo.build(data);
    }






    /**
     * 获取用户信息
     * @param bo
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getemployeeinfo")
    public HashMap<String,Object> getemployeeinfo(HrEmployeexBo bo){
        if (ObjectUtil.isEmpty(bo.getEmployeeid())){
            throw  new ServiceException("无效的username");
        }
        return ieTable3xService.getemployeeinfo(String.valueOf(bo.getEmployeeid()), "jiesuan_name");

    }

    /**
     *  获取汇率
     * @param f  标识   from   to
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getExchangeRate")
    public HashMap<String,Object> getExchangeRate(@RequestParam("f") String f,@RequestParam("currencycode") String currencycode){

        return commFuncService.getExchangeRate(f,currencycode);

    }
    /**
     * 根据日期获取汇率
     * @param f   标识   from  当前币种转人民币汇率   to  美元和当前币种汇率
     * @param date   日期  格式 2020-01-01
     * @param currencycode
     * @return
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getExchangeRateWithDate")
    public HashMap<String,Object> getExchangeRateWithDate(@RequestParam("f") String f,@RequestParam("date") String date,@RequestParam("currencycode") String currencycode){

        return commFuncService.getExchangeRateWithDate(f,date,currencycode);

    }




    /**
     * 获取涉敏事项
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getSensitiveMatters")
    public TableDataInfo<IeTable3xVo> getSensitiveMatters(IeTable3xBo bo, PageQuery pageQuery){
        return ieTable3xService.getSensitiveMatters(bo, pageQuery);
    }

    private final IPubStatexNewService pubStatexNewService;
    /**
     * 获取国内省列表
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/getStatenew")
    public TableDataInfo<PubStatexNewVo> getStatenew(PubStatexNewBo bo){
        List<PubStatexNewVo> pubStatexNewVos = pubStatexNewService.queryList(bo);

        return TableDataInfo.build(pubStatexNewVos);
    }

    private final IPubCityxNewService pubCityxNewService;
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list/getCitynewByStatename")
    public TableDataInfo<PubCityxNewVo> getCitynew(PubStatexNewBo statexbo, PubCityxNewBo cityxNewBo){
        List<PubCityxNewVo> pubCityxNewVos = pubCityxNewService.queryListByStatename(statexbo, cityxNewBo);
        return TableDataInfo.build(pubCityxNewVos);
    }


    /**
     * 获取默认的公司联系信息
     */
    @SaCheckPermission(value = {"system:Table3X:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getDefContactInfo")
    public R<IeCmpytinfotVo> getDefContactInfo() {
        IIeInvcontactinfoService ieInvcontactinfoService = SpringUtils.getBean(IIeInvcontactinfoService.class);
        return R.ok(CommTools.clearStrBlankone(ieInvcontactinfoService.getDefContactInfo()));
    }

}
