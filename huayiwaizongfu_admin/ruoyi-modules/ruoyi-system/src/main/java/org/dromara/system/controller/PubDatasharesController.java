package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.IeStandarddocBo;
import org.dromara.system.domain.bo.PubDatasharegrpBo;
import org.dromara.system.domain.bo.PubDatasharesBo;
import org.dromara.system.domain.vo.IeStandarddocVo;
import org.dromara.system.domain.vo.PubDatasharegrpVo;
import org.dromara.system.domain.vo.PubDatasharegrpmVo;
import org.dromara.system.domain.vo.PubDatasharesVo;
import org.dromara.system.service.*;
import org.dromara.system.service.impl.CommFuncServiceImpl;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 数据共享
 * 前端访问路由地址为:/system/datashares
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/datashares")
public class PubDatasharesController extends BaseController {

    private final IPubDatasharesService pubDatasharesService;


    /**
     * 查询数据共享列表
     */
    @SaCheckPermission("system:datashares:query")
    @GetMapping("/list")
    public TableDataInfo<PubDatasharesVo> list(PubDatasharesBo bo, PageQuery pageQuery) {
        return pubDatasharesService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出数据共享列表
     */
    @SaCheckPermission("system:datashares:export")
    @Log(title = "数据共享", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubDatasharesBo bo, HttpServletResponse response) {
        List<PubDatasharesVo> list = pubDatasharesService.queryList(bo);
        ExcelUtil.exportExcel(list, "数据共享", PubDatasharesVo.class, response);
    }

    /**
     * 获取数据共享详细信息
     *
     * @param datashareid 主键
     */
    @SaCheckPermission("system:datashares:query")
    @GetMapping("/{datashareid}")
    public R<PubDatasharesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long datashareid) {
        return R.ok(pubDatasharesService.queryById(datashareid));
    }

    /**
     * 新增数据共享
     */
    @SaCheckPermission("system:datashares:add")
    @Log(title = "数据共享", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@RequestBody PubDatasharesBo bo) {
        if (ObjectUtil.equals(bo.getSharetype(), "0")){
            bo.setSharingmanid(0L);
        }
        bo.setSharedate(DateUtil.date());

        return toAjax(pubDatasharesService.insertByBo(bo));
    }

    /**
     * 修改数据共享
     */
    @SaCheckPermission("system:datashares:edit")
    @Log(title = "数据共享", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@RequestBody PubDatasharesBo bo) {
        if (ObjectUtil.equals(bo.getSharetype(), "0")){
            bo.setSharingmanid(0L);
        }
        bo.setSharedate(DateUtil.date());
        return toAjax(pubDatasharesService.updateByBo(bo));
    }

    /**
     * 删除数据共享
     *
     * @param datashareids 主键串
     */
    @SaCheckPermission("system:datashares:remove")
    @Log(title = "数据共享", businessType = BusinessType.DELETE)
    @DeleteMapping("/{datashareids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] datashareids) {
        return toAjax(pubDatasharesService.deleteWithValidByIds(List.of(datashareids), true));
    }


    @Autowired
    private IIeStandarddocService ieStandarddocService;

    /**
     * 获取共享资料列表
     */
    @SaCheckPermission("system:datashares:query")
    @GetMapping("/listForgongxiang")
    public TableDataInfo<IeStandarddocVo> listForgongxiang(IeStandarddocBo bo, PageQuery pageQuery) {
        if(ObjectUtil.isEmpty(pageQuery.getOrderByColumn())){
            pageQuery.setOrderByColumn("ObjectNo");
            pageQuery.setIsAsc("desc");
        }
        bo.setDataCtrl("Y");
        List<IeStandarddocVo> result = ieStandarddocService.listForgongxiang(bo, pageQuery);
        CommTools.clearStrBlank(result);
        return TableDataInfo.build(result);
    }

    @Autowired
    private IPubDatasharegrpService pubDatasharegrpService;
    /**
     * 获取共享组
     */
    @SaCheckPermission("system:datashares:list")
    @GetMapping("/listForgxzu")
    public TableDataInfo<PubDatasharegrpVo> listForgxzu(PubDatasharegrpBo bo, PageQuery pageQuery) {
        if(ObjectUtil.isEmpty(pageQuery.getOrderByColumn())){
            pageQuery.setOrderByColumn("sharegrpid");
            pageQuery.setIsAsc("desc");
        }
        TableDataInfo<PubDatasharegrpVo> res = pubDatasharegrpService.listForgxzu(bo, pageQuery);

        return  res;
    }

    @Autowired
    private IPubDatasharegrpmService pubDatasharegrpmService;


    /**
     * 根据共享组 获取成员信息列表
     */
    @SaCheckPermission("system:datashares:list")
    @GetMapping("/emplistForgxzu")
    public TableDataInfo<PubDatasharegrpmVo> emplistForgxzu(PubDatasharegrpBo bo, PageQuery pageQuery) {

        PubDatasharegrpVo pubDatasharegrpVo = pubDatasharegrpService.queryById(bo.getSharegrpid());
        CommTools.clearStrBlankone(pubDatasharegrpVo);
        TableDataInfo<PubDatasharegrpmVo> res = null;
        if(ObjectUtil.equals(pubDatasharegrpVo.getDeptflag(), "0")){
            //这个是手动创建的共享组，获取的是pub_datasharegrpm共享组成员的信息
            res = pubDatasharegrpmService.emplistForgxzu(bo, pageQuery);

        } else if (ObjectUtil.equals(pubDatasharegrpVo.getDeptflag(), "1") && ObjectUtil.isNotEmpty(pubDatasharegrpVo.getDeptid())) {
            //这里是全部门的人员列表
            res = pubDatasharegrpService.getListByDeptId(pubDatasharegrpVo);

        }

        //循环res
        if (ObjectUtil.isNotEmpty(res) && ObjectUtil.isNotEmpty(res.getRows())) {
//            for (PubDatasharegrpmVo pubDatasharegrpmVo : res.getRows()) {
//                pubDatasharegrpmVo.setRemark(pubDatasharegrpVo.getRemark());
//                pubDatasharegrpmVo.setSharegrpname(pubDatasharegrpVo.getSharegrpname());
//            }

            return res;

        }
        return TableDataInfo.build();
    }


    /**
     * 根据成员获取关联的共享组信息
     */
    @SaCheckPermission("system:datashares:list")
    @GetMapping("/grouplistForemp")
    public TableDataInfo<PubDatasharegrpVo> grouplistForemp(VEmp vemp, PageQuery pageQuery){

        TableDataInfo<PubDatasharegrpVo> res = pubDatasharegrpService.grouplistForemp(vemp,pageQuery);
        return  res;
    }

    /**
     * 根据成员批量添加共享组
     * @param params
     * @return
     */
    @SaCheckPermission("system:datashares:add")
    @PostMapping("/addGrpToEmp")
    public R<Void> addGrpToEmp(@RequestBody JSONObject params){
        pubDatasharegrpService.addGrpToEmp(params);
        return R.ok();
    }

    /**
     * 根据成员批量修改共享组
     */
    @SaCheckPermission("system:datashares:edit")
    @PutMapping("/editGrpForEmp")
    public R<Void> editGrpForEmp(@RequestBody JSONObject params){
        pubDatasharegrpService.editGrpForEmp(params);
        return R.ok();
    }



}
