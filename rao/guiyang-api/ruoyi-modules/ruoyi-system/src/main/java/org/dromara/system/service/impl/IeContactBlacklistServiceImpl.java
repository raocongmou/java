package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeContactBlacklist;
import org.dromara.system.domain.IeForwardsets;
import org.dromara.system.domain.bo.IeContactBlacklistBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeContactBlacklistVo;
import org.dromara.system.domain.vo.IeForwardsetsVo;
import org.dromara.system.enums.AuditStatusEnum;
import org.dromara.system.enums.ContactBlackListTypeEnum;
import org.dromara.system.enums.YesNoEnum;
import org.dromara.system.mapper.IeContactBlacklistMapper;
import org.dromara.system.service.IIeContactBlacklistService;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 非实时结汇客户Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-05
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeContactBlacklistServiceImpl extends ServiceImpl<IeContactBlacklistMapper, IeContactBlacklist> implements IIeContactBlacklistService {

    private final IeContactBlacklistMapper baseMapper;


    @Autowired
    private final IIeFileprocessService ieFileprocessService;

    @Autowired
    private final CommFuncServiceImpl commFuncService;


    /**
     * 查询非实时结汇客户
     *
     * @param docid 主键
     * @return 非实时结汇客户
     */
    @Override
    public IeContactBlacklistVo queryById(Long docid){
        return baseMapper.selectVoByDocid(docid);
    }

    /**
     * 分页查询非实时结汇客户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 非实时结汇客户分页列表
     */
    @Override
    public TableDataInfo<IeContactBlacklistVo> queryPageList(IeContactBlacklistBo bo, PageQuery pageQuery) {

        String objectno = ContactBlackListTypeEnum.getByCode(bo.getDoctype()).getDesc();
        LoginUser loginUser = LoginHelper.getLoginUser();
        String sd01 = commFuncService.getDatashareSyntax(objectno, loginUser.getEmployeeid().intValue(), "ie_contact_blacklist.employeeid",
            "ie_contact_blacklist.empid");
        String iniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        if(StringUtils.isNotBlank(sd01)){
            String replace = sd01.replace("ie_contact_blacklist", "t");
            bo.setSd01(replace);
        }
        if (StringUtils.isNotBlank(iniQuerySyntax1)){
            bo.setIniQuerySyntax1(iniQuerySyntax1);
        }
        LambdaQueryWrapper<IeContactBlacklist> lqw = buildQueryWrapper(bo);
        Page<IeContactBlacklistVo> result = baseMapper.selectPageVo(lqw,pageQuery.build());
        List<IeContactBlacklistVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的非实时结汇客户列表
     *
     * @param bo 查询条件
     * @return 非实时结汇客户列表
     */
    @Override
    public List<IeContactBlacklistVo> queryList(IeContactBlacklistBo bo) {
        LambdaQueryWrapper<IeContactBlacklist> lqw = buildQueryWrapper(bo);
        List<IeContactBlacklistVo> ieContactBlacklistVos = baseMapper.selectVoList(lqw);
        ieContactBlacklistVos.forEach(item -> {
            item.setAuditStatusName(AuditStatusEnum.getByCode(item.getAuditstatus()).getDesc());
            if(1L == item.getFlag1()){
                item.setFlagName("是");
            }else {
                item.setFlagName("否");
            }

        });
        return ieContactBlacklistVos;
    }

    private LambdaQueryWrapper<IeContactBlacklist> buildQueryWrapper(IeContactBlacklistBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeContactBlacklist> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getDocid() != null, IeContactBlacklist::getDocid, bo.getDocid());
        lqw.eq(StringUtils.isNotBlank(bo.getDoctype()), IeContactBlacklist::getDoctype, bo.getDoctype());
        lqw.like(StringUtils.isNotBlank(bo.getConame()), IeContactBlacklist::getConame, bo.getConame());
        lqw.apply(bo.getDeptid() != null, "t.deptid=" + bo.getDeptid());
        lqw.eq(bo.getDocdate() != null, IeContactBlacklist::getDocdate, bo.getDocdate());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditstatus()), IeContactBlacklist::getAuditstatus, bo.getAuditstatus());
        lqw.eq(bo.getFlag1() != null, IeContactBlacklist::getFlag1, bo.getFlag1());
        lqw.like(StringUtils.isNotBlank(bo.getRemark()), IeContactBlacklist::getRemark, bo.getRemark());
        lqw.apply(bo.getEmployeeid() != null, "t.employeeid=" + bo.getEmployeeid());
        lqw.apply(bo.getEmpid() != null,"t.empid="+bo.getEmpid());
//        lqw.eq(bo.getEmployeeid() != null, IeContactBlacklist::getEmployeeid, bo.getEmployeeid());
        lqw.eq(bo.getTeamid() != null, IeContactBlacklist::getTeamid, bo.getTeamid());
        lqw.apply(bo.getDeptTeam() != null && bo.getDeptTeam().length()>0,"e.dept_team = '"+bo.getDeptTeam()+"'");
        lqw.in(ObjectUtils.isNotNull(params.get("AUDITSTATUArr")), IeContactBlacklist::getAuditstatus, params.get("AUDITSTATUArr"));
        lqw.between(ObjectUtils.isNotNull(params.get("beginDocdate")) && ObjectUtils.isNotNull(params.get("endDocdate")), IeContactBlacklist::getDocdate, params.get("beginDocdate"), params.get("endDocdate"));
        lqw.apply(bo.getIniQuerySyntax1() != null,"("+bo.getIniQuerySyntax1()+")");
        lqw.apply(bo.getSd01() != null,bo.getSd01());
        return lqw;
    }

    /**
     * 新增非实时结汇客户
     *
     * @param bo 非实时结汇客户
     * @return 是否新增成功
     */
    @Override
    public Long insertByBo(IeContactBlacklistBo bo) {
        IeContactBlacklist add = MapstructUtils.convert(bo, IeContactBlacklist.class);
        validEntityBeforeSave(add);
        baseMapper.insertVo(add);
        return  add.getDocid();
    }

    /**
     * 修改非实时结汇客户
     *
     * @param bo 非实时结汇客户
     * @return 是否修改成功
     */
    @Override
    public Long updateByBo(IeContactBlacklistBo bo) {
        IeContactBlacklist update = MapstructUtils.convert(bo, IeContactBlacklist.class);
        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        return  update.getDocid();
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeContactBlacklist entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除非实时结汇客户信息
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
     * @param IeContactBlacklistBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeContactBlacklistBo> IeContactBlacklistBos) {
        List<IeContactBlacklist> IeContactBlacklists = BeanUtil.copyToList(IeContactBlacklistBos, IeContactBlacklist.class);
        return baseMapper.saveBatchCom(IeContactBlacklists);
    }

    @Override
    public boolean auditapply(spFileaudit spf, Long userId) {
        spf.setApplytype(1);
        spf.setAuditclass(1);
        List<HashMap<String, Object>> hashMaps = ieFileprocessService.spGetAuditgroup(spf);
        HashMap<String, Object> adg =hashMaps.get(0);
        Integer flag = Convert.toInt(adg.get("flag"));
        if (flag <= 0){
            throw new ServiceException(Convert.toStr(adg.get("memo")));
        }

        String auditstatus = "";
        if (flag == 1 || flag == 2){
            //更新ie_invoices表 直接更新ie_invoices表
            auditstatus = "Y2";

            LambdaUpdateWrapper<IeContactBlacklist> upw = Wrappers.lambdaUpdate(IeContactBlacklist.class);
            upw.eq(IeContactBlacklist::getDocid, spf.getObjid());
            upw.set(IeContactBlacklist::getAuditstatus, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<IeContactBlacklist> upw = Wrappers.lambdaUpdate(IeContactBlacklist.class);
            upw.eq(IeContactBlacklist::getDocid, spf.getObjid());
            upw.set(IeContactBlacklist::getAuditstatus, auditstatus);
            return Db.update(upw);
        }
        return false;
    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {

        IeContactBlacklistVo ieContactBlacklistVo = this.queryById(Long.valueOf(spf.getObjid()));
        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(ieContactBlacklistVo.getAuditstatus(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }


        //更新ie_invoices表
//        LambdaUpdateWrapper<IeInvoices> upw = Wrappers.lambdaUpdate(IeInvoices.class);
//        upw.eq(IeInvoices::getInvoiceNo, spf.getObjno());
//        upw.set(IeInvoices::getAUDITSTATU, "UN");
//        Db.update(upw);
        return false;
    }

    @Override
    public boolean updateFlag1(Long docid, Long flag1) {
        IeContactBlacklist update = new IeContactBlacklist();
        update.setDocid(docid);
        update.setFlag1(flag1 != null && flag1.equals(1L) ? 0L : 1L);
        return baseMapper.updateFlag1(update) > 0;
    }
}
