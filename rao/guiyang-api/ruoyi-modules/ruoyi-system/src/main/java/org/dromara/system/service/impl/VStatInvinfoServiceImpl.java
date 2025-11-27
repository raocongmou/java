package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.VIeInvoices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.VStatInvinfoBo;
import org.dromara.system.domain.vo.VStatInvinfoVo;
import org.dromara.system.domain.VStatInvinfo;
import org.dromara.system.mapper.VStatInvinfoMapper;
import org.dromara.system.service.IVStatInvinfoService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 开票信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-28
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class VStatInvinfoServiceImpl extends ServiceImpl<VStatInvinfoMapper, VStatInvinfo> implements IVStatInvinfoService {

    private final VStatInvinfoMapper baseMapper;

    /**
     * 查询开票信息
     *
     * @param id 主键
     * @return 开票信息
     */
    @Override
    public VStatInvinfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询开票信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 开票信息分页列表
     */
    @Override
    public TableDataInfo<VStatInvinfoVo> queryPageList(VStatInvinfoBo bo, PageQuery pageQuery) {

        Long employeeid = LoginHelper.getLoginUser().getEmployeeid();
        String sd01 = StrUtil.format("exists(select  * from hr_employeex emp where emp.employeeid = invemployeeid and emp.employeetypeid in (20) and (strength = {} or jobdutyid = {} or exists(select 1 from pub_datashares share   where share.objectno = 'VD06' and share.sharingmanid = {} and (share.deptflag = '2' or share.deptflag = '1' and share.deptid = emp.deptid  or share.deptflag = '0' and exists(select 1 from pub_datasharegrpm member  where share.sharegrpid = member.sharegrpid   and (member.sharedmanid = emp.strength or member.sharedmanid = emp.jobdutyid))))))",employeeid,employeeid,employeeid);

        LambdaQueryWrapper<VStatInvinfo> lqw = buildQueryWrapper(bo);
        Map<String, Object> params = bo.getParams();
        String whereOr = "";

        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            whereOr = sd01;
        } else {
            //没有查询条件  一般情况下

            whereOr = StrUtil.format("EXTRACT(DAY FROM AGE(CURRENT_DATE, InvoiceDate)) < 60 AND {}",  sd01);
        }


        Page<VStatInvinfoVo> result = baseMapper.queryVoPagelist(pageQuery.build(),whereOr, lqw);
        List<VStatInvinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的开票信息列表
     *
     * @param bo 查询条件
     * @return 开票信息列表
     */
    @Override
    public List<VStatInvinfoVo> queryList(VStatInvinfoBo bo) {
        LambdaQueryWrapper<VStatInvinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<VStatInvinfo> buildQueryWrapper(VStatInvinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VStatInvinfo> lqw = Wrappers.lambdaQuery();

        lqw.between(params.get("beginExportDate") != null && params.get("endExportDate") != null,
            VStatInvinfo::getExportDate, params.get("beginExportDate"), StrUtil.format("{} 23:59:59",params.get("endExportDate")));

        lqw.like(bo.getInvoiceNo() != null, VStatInvinfo::getInvoiceNo, bo.getInvoiceNo());
        lqw.eq(bo.getCurrencyCode() != null, VStatInvinfo::getCurrencyCode, bo.getCurrencyCode());
        lqw.ge(params.get("beginTotalPrice") != null && Convert.toDouble(params.get("beginTotalPrice")) != 0.0, VStatInvinfo::getTotalPrice, Convert.toBigDecimal(params.get("beginTotalPrice")));
        lqw.le(params.get("endTotalPrice") != null && Convert.toDouble(params.get("endTotalPrice")) != 0.0, VStatInvinfo::getTotalPrice, Convert.toBigDecimal(params.get("endTotalPrice")));

        lqw.eq(bo.getRecFlagName() != null, VStatInvinfo::getRecFlagName, bo.getRecFlagName());
        lqw.like(bo.getCountry() != null, VStatInvinfo::getCountry, bo.getCountry());
        lqw.like(bo.getRefranceno() != null, VStatInvinfo::getRefranceno, bo.getRefranceno());
        lqw.eq(bo.getEmpId() != null, VStatInvinfo::getEmpId, bo.getEmpId());
        lqw.eq(bo.getJsempid() != null, VStatInvinfo::getJsempid, bo.getJsempid());
        lqw.eq(bo.getAgentType() != null, VStatInvinfo::getAgentType, bo.getAgentType());

        lqw.between(params.get("beginFintakeoverdate") != null && params.get("endFintakeoverdate") != null,
            VStatInvinfo::getFinTakeoverDate, params.get("beginFintakeoverdate"), StrUtil.format("{} 23:59:59",params.get("endFintakeoverdate")));

        lqw.eq(bo.getIsjs() != null, VStatInvinfo::getIsjs, bo.getIsjs());
        lqw.eq(bo.getIsts() != null, VStatInvinfo::getIsts, bo.getIsts());

        lqw.between(params.get("beginInvoiceDate") != null && params.get("endInvoiceDate") != null,
            VStatInvinfo::getInvoiceDate, params.get("beginInvoiceDate"), StrUtil.format("{} 23:59:59",params.get("endInvoiceDate")));

        lqw.eq(bo.getEmployeeId() != null, VStatInvinfo::getInvEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getDeptid() != null, VStatInvinfo::getDeptId, bo.getDeptid());
//        lqw.eq(bo.getAuditStatus() != null, VStatInvinfo::getAuditStatus, bo.getAuditStatus());
        lqw.in(StrUtil.isNotBlank(Convert.toStr(params.get("AUDITSTATUArr"))), VStatInvinfo::getAuditStatus, StrUtil.split((String) params.get("AUDITSTATUArr"), ","));

        lqw.between(params.get("beginInvTakeoverDate") != null && params.get("endInvTakeoverDate") != null,
            VStatInvinfo::getInvTakeoverDate, params.get("beginInvTakeoverDate"), StrUtil.format("{} 23:59:59",params.get("endInvTakeoverDate")));

        return lqw;
    }

    /**
     * 新增开票信息
     *
     * @param bo 开票信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(VStatInvinfoBo bo) {
        VStatInvinfo add = MapstructUtils.convert(bo, VStatInvinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
//            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改开票信息
     *
     * @param bo 开票信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(VStatInvinfoBo bo) {
        VStatInvinfo update = MapstructUtils.convert(bo, VStatInvinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(VStatInvinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除开票信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param VStatInvinfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<VStatInvinfoBo> VStatInvinfoBos) {
        List<VStatInvinfo> VStatInvinfos = BeanUtil.copyToList(VStatInvinfoBos, VStatInvinfo.class);
        return baseMapper.saveBatchCom(VStatInvinfos);
    }


    @Autowired
    private CommFuncServiceImpl commFuncServicebean;

    /**
     * 未开票预警列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<JSONObject> querynokplist(JSONObject bo, PageQuery pageQuery) {
        Long employeeid = bo.getLong("employeeid",null);
        Long deptid = bo.getLong("deptid",null);
        String nokp = bo.getStr("nokp",null);
        String objectno = "SD31";
        Integer empid = Convert.toInt(LoginHelper.getLoginUser().getEmployeeid());
        String sd01 = commFuncServicebean.getDatashareSyntax(objectno, empid, "v_stat_invinfo.invemployeeid", "v_stat_invinfo.invempid");
//        String IniQuerySyntax1 = commFuncServicebean.getIniQuerySyntax1(objectno);

        String where2 = StrUtil.format(" exists(select  * from hr_employeex emp where emp.employeeid = invemployeeid and emp.employeetypeid in (20) and (strength = {} or jobdutyid = {} or exists(select 1 from pub_datashares share   where share.objectno = 'VD06' and share.sharingmanid = {} and (share.deptflag = '2' or share.deptflag = '1' and share.deptid = emp.deptid  or share.deptflag = '0' and exists(select 1 from pub_datasharegrpm member  where share.sharegrpid = member.sharegrpid   and (member.sharedmanid = emp.strength or member.sharedmanid = emp.jobdutyid))))))",empid,empid,empid);

        String where = StrUtil.format("(SUBSTRING(auditstatus, 1, 1) = 'Y' \n" +
            "AND status != 'S' \n" +
            "AND agenttype = '否' \n" +
            "AND isjs = '否') and {} and {}",sd01,where2);

//        sd01 = null;
//        where = null;

        Page<JSONObject> result = baseMapper.querynokplist(where,pageQuery.build(),employeeid,deptid,nokp);
        return TableDataInfo.build(result);
    }
}
