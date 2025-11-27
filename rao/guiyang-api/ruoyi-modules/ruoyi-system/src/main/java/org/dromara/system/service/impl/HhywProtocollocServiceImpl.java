package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.dromara.common.core.exception.ServiceException;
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
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.constant.HhywConstant;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.IePurchaseordersVo;
import org.dromara.system.service.IIeFileprocessService;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.vo.HhywProtocollocVo;
import org.dromara.system.mapper.HhywProtocollocMapper;
import org.dromara.system.service.IHhywProtocollocService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 协议相关信息存储Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywProtocollocServiceImpl extends ServiceImpl<HhywProtocollocMapper, HhywProtocolloc> implements IHhywProtocollocService {

    private final HhywProtocollocMapper baseMapper;
    private final IeFilesuploadServiceImpl ieFilesuploadService;
    private final IIeFileprocessService ieFileprocessService;
    private final CommFuncServiceImpl commFuncServiceImpl;

    /**
     * 查询协议相关信息存储
     *
     * @param pkid 主键
     * @return 协议相关信息存储
     */
    @Override
    public HhywProtocollocVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询协议相关信息存储列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 协议相关信息存储分页列表
     */
    @Override
    public TableDataInfo<HhywProtocollocVo> queryPageList(HhywProtocollocBo bo, PageQuery pageQuery) {
        //原先代码
//        LambdaQueryWrapper<HhywProtocolloc> lqw = buildQueryWrapper(bo);
//        Page<HhywProtocollocVo> result = baseMapper.selectPageVo(pageQuery.build(), lqw);
//        List<HhywProtocollocVo> listre = result.getRecords();
//        //去除字符串属性的前后空格
//        if (CollectionUtils.isEmpty(listre)) {
//            return TableDataInfo.build(result);
//        }
//
//        conversion(listre);
//
//        //去除字符串属性的前后空格
//        CommTools.clearStrBlank(listre);
//        TableDataInfo<HhywProtocollocVo> hhywProtocollocVoTableDataInfo = TableDataInfo.build(listre);
//        hhywProtocollocVoTableDataInfo.setTotal(result.getTotal());
//        return hhywProtocollocVoTableDataInfo;
        //新增的，有问题的话就删除
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        Long userid = loginUser.getEmployeeid();
        Map<String, Object> params = bo.getParams();
        QueryWrapper<HhywProtocolloc> qw = new QueryWrapper<>();
        LambdaQueryWrapper<HhywProtocolloc> lqw = buildQueryWrapper(bo);
        qw.apply(lqw.getCustomSqlSegment());
        // 判断是否传了 noPagination 参数，值为 1 则不分页
        if (!LoginHelper.isSuperAdmin()) {
            qw.eq("h.employeeid", loginUser.getEmployeeid());
        }
        Object noPaginationObj = params.get("noPagination");
        boolean noPagination = noPaginationObj != null && "1".equals(noPaginationObj.toString());

        List<HhywProtocollocVo> listre;
        long total;

        if (noPagination) {
            listre = baseMapper.selectVoList(qw);
            total = listre.size(); // 或者写死 -1 表示不关注
        } else {
            Page<HhywProtocollocVo> result = baseMapper.selectPageVo(pageQuery.build(), qw);
            listre = result.getRecords();
            total = result.getTotal();
        }
//
//        Page<HhywProtocollocVo> result = baseMapper.selectPageVo(pageQuery.build(), lqw);
//        List<HhywProtocollocVo> listre = result.getRecords();

        //去除字符串属性的前后空格
//        if (CollectionUtils.isEmpty(listre)) {
//            return TableDataInfo.build(result);
//        }
        // 字符串去空格处理
        if (CollectionUtils.isNotEmpty(listre)) {
            conversion(listre);
            CommTools.clearStrBlank(listre);
        }

        conversion(listre);

        //去除字符串属性的前后空格
//        CommTools.clearStrBlank(listre);
//        TableDataInfo<HhywProtocollocVo> hhywProtocollocVoTableDataInfo = TableDataInfo.build(listre);
//        hhywProtocollocVoTableDataInfo.setTotal(result.getTotal());
//        return hhywProtocollocVoTableDataInfo;
        TableDataInfo<HhywProtocollocVo> data = TableDataInfo.build(listre);
        data.setTotal(total);
        return data;
        //删到这里
    }

    /**
     * 响应数据转换
     */
    private void conversion(List<HhywProtocollocVo> listre) {
        listre.forEach(item -> {
            if (ObjectUtils.isNotEmpty(item.getFeerate())) {
                item.setFeerate(item.getFeerate().stripTrailingZeros());
            }
        });
    }

    /**
     * 查询符合条件的协议相关信息存储列表
     *
     * @param bo 查询条件
     * @return 协议相关信息存储列表
     */
    @Override
    public List<HhywProtocollocVo> queryList(HhywProtocollocBo bo) {
        LambdaQueryWrapper<HhywProtocolloc> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywProtocolloc> buildQueryWrapper(HhywProtocollocBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywProtocolloc> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywProtocolloc::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getProtocolno()), HhywProtocolloc::getProtocolno, bo.getProtocolno());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), HhywProtocolloc::getConamejc, bo.getConamejc());
//        lqw.eq(bo.getBzrate() != null, HhywProtocolloc::getBzrate, bo.getBzrate());
        lqw.between(bo.getBeginBzrate() != null && bo.getEndBzrate() != null, HhywProtocolloc::getBzrate, bo.getBeginBzrate(), bo.getEndBzrate());
        lqw.eq(bo.getValiddate1() != null, HhywProtocolloc::getValiddate1, bo.getValiddate1());
        lqw.eq(bo.getDeptid() != null, HhywProtocolloc::getDeptid, bo.getDeptid());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywProtocolloc::getRemark, bo.getRemark());
        lqw.eq(bo.getSysdate() != null, HhywProtocolloc::getSysdate, bo.getSysdate());
        lqw.eq(bo.getAuditorid() != null, HhywProtocolloc::getAuditorid, bo.getAuditorid());
        lqw.eq(bo.getAuditdate() != null, HhywProtocolloc::getAuditdate, bo.getAuditdate());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno1()), HhywProtocolloc::getRefno1, bo.getRefno1());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno2()), HhywProtocolloc::getRefno2, bo.getRefno2());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno3()), HhywProtocolloc::getRefno3, bo.getRefno3());
        lqw.eq(bo.getFlag1() != null, HhywProtocolloc::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywProtocolloc::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, HhywProtocolloc::getFlag3, bo.getFlag3());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), HhywProtocolloc::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getEmployeeid() != null, HhywProtocolloc::getEmployeeid, bo.getEmployeeid());
        lqw.eq(bo.getFeetype() != null, HhywProtocolloc::getFeetype, bo.getFeetype());
//        lqw.eq(bo.getFeerate() != null, HhywProtocolloc::getFeerate, bo.getFeerate());
        lqw.between(bo.getBeginFeerate() != null && bo.getEndFeerate() != null, HhywProtocolloc::getFeerate, bo.getBeginFeerate(), bo.getEndFeerate());
        lqw.between(bo.getBeginFee() != null && bo.getEndFee() != null, HhywProtocolloc::getFee, bo.getBeginFee(), bo.getEndFee());
        lqw.eq(bo.getValiddate2() != null, HhywProtocolloc::getValiddate2, bo.getValiddate2());
        lqw.eq(bo.getSaleperson() != null, HhywProtocolloc::getSaleperson, bo.getSaleperson());
        lqw.eq(bo.getEmpid() != null, HhywProtocolloc::getEmpid, bo.getEmpid());
//        lqw.eq(bo.getInputdate() != null, HhywProtocolloc::getInputdate, bo.getInputdate());
        lqw.between(params.get("beginInputdate") != null && params.get("endInputdate") != null, HhywProtocolloc::getInputdate, params.get("beginInputdate"), params.get("endInputdate"));
//        lqw.eq(bo.getAmount1() != null, HhywProtocolloc::getAmount1, bo.getAmount1());
        lqw.between(bo.getBeginAmount1() != null && bo.getEndAmount1() != null, HhywProtocolloc::getAmount1, bo.getBeginAmount1(), bo.getEndAmount1());
//        lqw.eq(bo.getSigndate() != null, HhywProtocolloc::getSigndate, bo.getSigndate());
        lqw.between(params.get("beginSigndate") != null && params.get("endSigndate") != null, HhywProtocolloc::getSigndate, params.get("beginSigndate"), params.get("endSigndate"));
        lqw.eq(StringUtils.isNotBlank(bo.getSignsite()), HhywProtocolloc::getSignsite, bo.getSignsite());
//        lqw.eq(StringUtils.isNotBlank(bo.getAuditstatus()), HhywProtocolloc::getAuditstatus, bo.getAuditstatus());
        lqw.in(ObjectUtil.isNotEmpty(params.get("AUDITSTATUArr")),  HhywProtocolloc::getAuditstatus, StrUtil.split(((String) params.get("AUDITSTATUArr")), ","));
        // 查询当前时间在 D1（有效开始）和 D2（有效结束）之间的记录，使用 CURRENT_TIMESTAMP 包含时间和日期
        if (StringUtils.isNotBlank(bo.getCurrentDateKey())&&("1".equals(bo.getCurrentDateKey()))){
            lqw.apply(" LOCALTIMESTAMP BETWEEN validdate1 AND validdate2");
        }
        lqw.like(StringUtils.isNotBlank(bo.getMainproduct()), HhywProtocolloc::getMainproduct, bo.getMainproduct());
        return lqw;
    }

    /**
     * 新增协议相关信息存储
     *
     * @param bo 协议相关信息存储
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywProtocollocBo bo) {
        HhywProtocolloc add = MapstructUtils.convert(bo, HhywProtocolloc.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改协议相关信息存储
     *
     * @param bo 协议相关信息存储
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywProtocollocBo bo) {
        HhywProtocolloc update = MapstructUtils.convert(bo, HhywProtocolloc.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywProtocolloc entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除协议相关信息存储信息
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
     * @param HhywProtocollocBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywProtocollocBo> HhywProtocollocBos) {
        List<HhywProtocolloc> HhywProtocollocs = BeanUtil.copyToList(HhywProtocollocBos, HhywProtocolloc.class);
        return baseMapper.saveBatchCom(HhywProtocollocs);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public HhywProtocollocBo add(JSONObject param, boolean b) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        HhywProtocollocBo hhywProtocollocBo = BeanUtil.toBean(param.getJSONObject("HhywProtocolloc"), HhywProtocollocBo.class);
        //调用获取返回编号
        hhywProtocollocBo.setProtocolno(genProtocolNo());
        //判断协议号protocolno是否重复
        LambdaQueryWrapper<HhywProtocolloc> lqwcheckprotocolno = Wrappers.lambdaQuery(HhywProtocolloc.class);
        lqwcheckprotocolno.eq(HhywProtocolloc::getProtocolno, hhywProtocollocBo.getProtocolno());
        long count = Db.count(lqwcheckprotocolno);
        if (count >= 1) {
            throw new ServiceException("数据库存在重复协议号");
        }

        //添加主表数据
        hhywProtocollocBo.setEmpid(loginUser.getEmployeeid());
        Boolean add = this.insertByBo(hhywProtocollocBo);

        //  添加附件数据
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(hhywProtocollocBo.getPkid());
                obj.setObjno(hhywProtocollocBo.getProtocolno());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }
        return  hhywProtocollocBo;

    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int edit(JSONObject param) {
        HhywProtocollocBo hhywProtocollocBo = BeanUtil.toBean(param.getJSONObject("HhywProtocolloc"), HhywProtocollocBo.class);
        //修改主表数据
        this.updateByBo(hhywProtocollocBo);

        //附件
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(hhywProtocollocBo.getPkid());
                obj.setObjno(hhywProtocollocBo.getProtocolno());
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }
        return 1;
    }

    /**
     * 提交审批
     *
     * @param spf
     * @param userId
     * @return
     */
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

            LambdaUpdateWrapper<HhywProtocolloc> upw = Wrappers.lambdaUpdate(HhywProtocolloc.class);
            upw.eq(HhywProtocolloc::getProtocolno, spf.getObjno());
            upw.eq(HhywProtocolloc::getPkid, spf.getObjid());
            upw.set(HhywProtocolloc::getAuditstatus, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<HhywProtocolloc> upw = Wrappers.lambdaUpdate(HhywProtocolloc.class);
            upw.eq(HhywProtocolloc::getProtocolno, spf.getObjno());
            upw.eq(HhywProtocolloc::getPkid, spf.getObjid());
            upw.set(HhywProtocolloc::getAuditstatus, auditstatus);
            return Db.update(upw);
        }

        return false;

    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        HhywProtocollocVo hhywProtocollocVo = baseMapper.selectVoOne(new LambdaQueryWrapper<HhywProtocolloc>().eq(HhywProtocolloc::getProtocolno, spf.getObjno()));

        //只有状态不等于 同意无需审批 的时候
        if (ObjectUtil.notEqual(hhywProtocollocVo.getAuditstatus(),"Y2")){
            ieFileprocessService.undo(spf,userId);
        }
        return true;
    }

    @Override
    public HhywProtocollocVo selectDetail(Long pkid) {
        return baseMapper.selectDetail(pkid);
    }

    @Override
    public Boolean remove(Long[] pkids, Long userId) {
        //先查询,只有未申请审批的才能删除
        LambdaQueryWrapper<HhywProtocolloc> lqw = Wrappers.lambdaQuery(HhywProtocolloc.class);
        lqw.in(HhywProtocolloc::getPkid, pkids);
        List<HhywProtocolloc> list = Db.list(lqw);
        if (CollUtil.isNotEmpty(list)) {
            for (int i = 0; i < list.size(); i++) {
                HhywProtocolloc ieInvoices = list.get(i);
                CommTools.clearStrBlankone(ieInvoices);
                if (ObjectUtil.notEqual(ieInvoices.getEmpid(),userId)) {
                    throw new ServiceException("不能删除他人的单据");
                }
                if (ObjectUtil.notEqual(ieInvoices.getAuditstatus(),"D")){
                    throw new ServiceException(ieInvoices.getProtocolno()+"该协议号不可删除");
                }
            }


        }else{
            throw new ServiceException("没有找到对应的进口协议单据");
        }
        return this.deleteWithValidByIds(List.of(pkids),true);
    }

    /**
     * 查询公司简称
     * @param employeeId
     * @return
     */
    @Override
    public String getCoNameJc(Long employeeId) {
        DateTime nowdate = DateUtil.date();
        LambdaQueryWrapper<HhywProtocolloc> lqw = Wrappers.lambdaQuery(HhywProtocolloc.class);
        lqw.eq(HhywProtocolloc::getEmployeeid,employeeId);
        lqw.ge(HhywProtocolloc::getValiddate2,nowdate);
        lqw.le(HhywProtocolloc::getValiddate1,nowdate);
        HhywProtocollocVo vo = baseMapper.getCoNameJc(lqw);
        if (ObjectUtil.isEmpty(vo)){
            return "";
        }
        return vo.getConamejc();
    }

    /**
     * 生成协议号
     * @return
     */
    public String genProtocolNo() {
        Object pm30 = commFuncServiceImpl.getNextObjno(HhywConstant.PM30, "");
        if (Objects.isNull(pm30)) {
            throw new ServiceException("生成进口协议号失败!");
        }
        return pm30.toString();
    }

    /**
     * 检查当前用户是否可以获取信息
     */
    @Override
    public boolean checkUser(Map<String, String> map) {
        String pkid = Convert.toStr(map.get("pkid"));
        if (ObjectUtil.isNull(pkid)){
            throw new ServiceException("请输入正确的发票号");
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        HhywProtocollocBo bo = new HhywProtocollocBo();
        bo.setPkid(Convert.toLong(pkid));

        TableDataInfo<HhywProtocollocVo> res = this.queryPageList(bo, pageQuery);
        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return false;
    }
}
