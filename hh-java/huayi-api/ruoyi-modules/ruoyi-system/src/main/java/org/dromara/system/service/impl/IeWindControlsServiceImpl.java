package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.base.Preconditions;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeWindControls;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.IeWindControlsVo;
import org.dromara.system.domain.vo.IeWindcontrolPdtVo;
import org.dromara.system.domain.vo.IeWindcontrolReasonVo;
import org.dromara.system.mapper.IeWindControlsMapper;
import org.dromara.system.service.IIeWindControlsService;
import org.dromara.system.service.IIeWindcontrolAttentionService;
import org.dromara.system.service.IIeWindcontrolPdtService;
import org.dromara.system.service.IIeWindcontrolReasonService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 风控单Service业务层处理
 *
 * @author skype
 * @date 2025-03-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeWindControlsServiceImpl extends ServiceImpl<IeWindControlsMapper, IeWindControls> implements IIeWindControlsService {

    private final IeWindControlsMapper baseMapper;

    @Autowired
    private final CommFuncServiceImpl commFuncService;

    @Autowired
    IIeWindcontrolPdtService iIeWindcontrolPdtService;


    @Autowired
    IIeWindcontrolReasonService ieWindcontrolReasonService;

    @Autowired
    private final IIeWindcontrolAttentionService iIeWindcontrolAttentionService;

    private final IeFilesuploadServiceImpl ieFilesuploadService;


    /**
     * 查询风控单
     *
     * @param docid 主键
     * @return 风控单
     */
    @Override
    public IeWindControlsVo queryById(Long docid){
        IeWindControlsVo ieWindControlsVo = baseMapper.queryVoById(docid);
        if(ObjectUtils.isNotEmpty(ieWindControlsVo.getAuditflag())) {
            if (1 == ieWindControlsVo.getAuditflag()) {
                ieWindControlsVo.setAuditflagStr("同意");
            } else {
                ieWindControlsVo.setAuditflagStr("不同意");
            }
        }
        IeWindcontrolPdtBo ieWindcontrolPdtBo = new IeWindcontrolPdtBo();
        ieWindcontrolPdtBo.setFpkid(docid);
        List<IeWindcontrolPdtVo> ieWindcontrolPdtVos = iIeWindcontrolPdtService.queryList(ieWindcontrolPdtBo);
        ieWindControlsVo.setIeWindcontrolPdts(ieWindcontrolPdtVos);

        IeWindcontrolReasonBo ieWindcontrolReasonBo = new IeWindcontrolReasonBo();
        ieWindcontrolReasonBo.setFpkid(docid);
        List<IeWindcontrolReasonVo> ieWindcontrolReasonVos = ieWindcontrolReasonService.queryList(ieWindcontrolReasonBo);
        ieWindControlsVo.setIeWindcontrolReasons(ieWindcontrolReasonVos);

        IeWindcontrolAttentionBo ieWindcontrolAttentionBo = new IeWindcontrolAttentionBo();
        ieWindcontrolAttentionBo.setFpkid(docid);
        ieWindControlsVo.setIeWindcontrolAttentions(iIeWindcontrolAttentionService.queryList(ieWindcontrolAttentionBo));

        return ieWindControlsVo;
    }

    /**
     * 分页查询风控单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控单分页列表
     */
    @Override
    public TableDataInfo<IeWindControlsVo> queryPageList(IeWindControlsBo bo, PageQuery pageQuery) {
        String objectno ="FK01";
        LoginUser loginUser = LoginHelper.getLoginUser();
        LambdaQueryWrapper<IeWindControls> lqw = buildQueryWrapper(bo);


        if (StrUtil.isNotBlank(lqw.getSqlSegment())) {
//            如果有查询条件

        } else {
            //没有查询条件  一般情况下
            lqw.apply("(getdate( ) - t.docdate < 60)");
        }

        String sd01 = commFuncService.getDatashareSyntax(objectno, loginUser.getUserId().intValue(), "ie_windcontrols.employeeid",
            "ie_windcontrols.empid");
        if(StringUtils.isNotBlank(sd01)){
            String replace = sd01.replace("ie_windcontrols", "t");
            lqw.apply(replace);
        }


        Page<IeWindControlsVo> result = baseMapper.queryPageList(pageQuery.build(), lqw);
        List<IeWindControlsVo> listre = result.getRecords();
        listre.stream().forEach(item -> {
            if(ObjectUtils.isNotEmpty(item.getAuditflag())) {
                if (1 == item.getAuditflag()) {
                    item.setAuditflagStr("同意");
                } else {
                    item.setAuditflagStr("不同意");
                }
            }
        });
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风控单列表
     *
     * @param bo 查询条件
     * @return 风控单列表
     */
    @Override
    public List<IeWindControlsVo> queryList(IeWindControlsBo bo) {
        LambdaQueryWrapper<IeWindControls> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeWindControls> buildQueryWrapper(IeWindControlsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeWindControls> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getDocid() != null, IeWindControls::getDocid, bo.getDocid());
        lqw.eq(StringUtils.isNotBlank(bo.getDocno()), IeWindControls::getDocno, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getSourcetype()), IeWindControls::getSourcetype, bo.getSourcetype());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IeWindControls::getInvoiceno, bo.getInvoiceno());
        lqw.eq(bo.getAmount() != null, IeWindControls::getAmount, bo.getAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrycode()), IeWindControls::getCountrycode, bo.getCountrycode());
        lqw.like(StringUtils.isNotBlank(bo.getCountryname()), IeWindControls::getCountryname, bo.getCountryname());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrynamee()), IeWindControls::getCountrynamee, bo.getCountrynamee());
        lqw.like(StringUtils.isNotBlank(bo.getVendorname()), IeWindControls::getVendorname, bo.getVendorname());
        lqw.eq(bo.getAuditflag() != null, IeWindControls::getAuditflag, bo.getAuditflag());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditopinion()), IeWindControls::getAuditopinion, bo.getAuditopinion());
        lqw.eq(bo.getAuditdate() != null, IeWindControls::getAuditdate, bo.getAuditdate());
//        lqw.eq(StringUtils.isNotBlank(bo.getEmployeeno()), IeWindControls::getEmployeeno, bo.getEmployeeno());
        lqw.apply(bo.getEmployeeno() != null,"t.employeeno = '" + bo.getEmployeeno() + "'");
        lqw.apply(bo.getEmployeeid() != null,"t.employeeid = " + bo.getEmployeeid());
        lqw.apply(bo.getEmpid() != null, "t.empid=" + bo.getEmpid());
        lqw.apply(bo.getDeptid() != null, "t.deptid=" + bo.getDeptid());
//        lqw.eq(bo.getDeptid() != null, IeWindControls::getDeptid, bo.getDeptid());
//        lqw.eq(bo.getEmpid() != null, IeWindControls::getEmpid, bo.getEmpid());
        lqw.eq(bo.getDocdate() != null, IeWindControls::getDocdate, bo.getDocdate());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeWindControls::getRemark, bo.getRemark());
        lqw.eq(bo.getSysdate() != null, IeWindControls::getSysdate, bo.getSysdate());
        lqw.eq(bo.getFlag1() != null, IeWindControls::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, IeWindControls::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, IeWindControls::getFlag3, bo.getFlag3());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno1()), IeWindControls::getRefno1, bo.getRefno1());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno2()), IeWindControls::getRefno2, bo.getRefno2());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno3()), IeWindControls::getRefno3, bo.getRefno3());
        lqw.apply(bo.getIniQuerySyntax1() != null,"("+bo.getIniQuerySyntax1()+")");
        lqw.apply(bo.getSd01() != null,bo.getSd01());
        return lqw;
    }

    /**
     * 新增风控单
     *
     * @param bo 风控单
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String,Object> insertByBo(IeWindControlsBo bo) {
        Map<String,Object> result = new HashMap<>();
        IeWindControls add = MapstructUtils.convert(bo, IeWindControls.class);
        validEntityBeforeSave(add);
        Object nextObjno = commFuncService.getNextObjno("FK01", "");
        add.setDocno(nextObjno.toString());
        add.setDocdate(new Date());
        add.setSysdate(new Date());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setDocid(add.getDocid());
        }
        addControlPdt(bo, add);

        addControlReasons(bo, add);

        addAttentions(bo, add);


        addIeFilesupload(bo);
        result.put("docid",add.getDocid());
        result.put("docno",add.getDocno());

        return result;
    }


    //增加风控商品分类
    public void addControlPdt(IeWindControlsBo bo, IeWindControls add) {
        // 组装商品分类数据
        if (CollectionUtils.isNotEmpty(bo.getInsertIeWindcontrolPdts())) {
            bo.getInsertIeWindcontrolPdts().forEach(item -> {
                item.setFpkid(add.getDocid());
                item.setSysdate(new Date());
            });
            iIeWindcontrolPdtService.insertBatch(bo.getInsertIeWindcontrolPdts());
        }
        if (CollectionUtils.isNotEmpty(bo.getUpdateIeWindcontrolPdts())) {
            iIeWindcontrolPdtService.updateBatch(bo.getUpdateIeWindcontrolPdts());
        }
        if (CollectionUtils.isNotEmpty(bo.getDeleteIeWindcontrolPdtIds())) {
            iIeWindcontrolPdtService.deleteWithValidByIds(bo.getDeleteIeWindcontrolPdtIds(), false);
        }
    }


    //增加风控事由
    public void addControlReasons(IeWindControlsBo bo, IeWindControls add){
        //风控事由数据
        if(CollectionUtils.isNotEmpty(bo.getInsertIeWindcontrolReasons())){
            bo.getInsertIeWindcontrolReasons().forEach(item -> {
                item.setFpkid(add.getDocid());
                Long ieWindReasonid = (Long)commFuncService.getNextObjid("ie_wind_reasonid");
                item.setPkid(ieWindReasonid);
                item.setSysdate(new Date());
                if(CollectionUtils.isNotEmpty(item.getIeWindcontrolReasonDetails())){
                    item.getIeWindcontrolReasonDetails().forEach(detail -> {
                        detail.setDocid(item.getFpkid());
                        detail.setFpkid(item.getPkid());
                        detail.setSysdate(new Date());
                    });
                }
            });
            ieWindcontrolReasonService.insertBatch(bo.getInsertIeWindcontrolReasons());
        }
        if(CollectionUtils.isNotEmpty(bo.getUpdateIeWindcontrolReasons())){
            bo.getUpdateIeWindcontrolReasons().forEach(item -> {
                if(CollectionUtils.isNotEmpty(item.getIeWindcontrolReasonDetails())){
                    item.getIeWindcontrolReasonDetails().forEach(detail -> {
                        detail.setDocid(item.getFpkid());
                        detail.setFpkid(item.getPkid());
                        detail.setSysdate(new Date());
                    });
                }
            });
            ieWindcontrolReasonService.updateBatch(bo.getUpdateIeWindcontrolReasons());
        }
    }


    //增加持续关注
    public void addAttentions(IeWindControlsBo bo,IeWindControls add){
        if(CollectionUtils.isNotEmpty(bo.getInsertIeWindcontrolAttentions())){
            bo.getInsertIeWindcontrolAttentions().forEach(item -> {
                item.setFpkid(add.getDocid());
                item.setSysdate(new Date());
            });
            iIeWindcontrolAttentionService.insertBatch(bo.getInsertIeWindcontrolAttentions());
        }
        if(CollectionUtils.isNotEmpty(bo.getUpdateIeWindcontrolAttentions())){
            iIeWindcontrolAttentionService.updateBatch(bo.getUpdateIeWindcontrolAttentions());
        }
        if(CollectionUtils.isNotEmpty(bo.getDeleteIeWindcontrolAttentionIds())){
            iIeWindcontrolAttentionService.deleteWithValidByIds(bo.getDeleteIeWindcontrolAttentionIds(), false);
        }

    }


    public void addIeFilesupload(IeWindControlsBo bo){
        List<IeFilesuploadBo> ieFilesuploads = bo.getInsertIeFilesuploads();

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(bo.getDocid());
                obj.setObjno(bo.getDocno());
                obj.setObjectno("FK01");
                return obj;
            }, false);
            ieFilesuploadService.addall(ieFilesuploads);
        }
        if (CollUtil.isNotEmpty(bo.getRemoveFilesuploads())) {
            List<IeFilesuploadBo> ieFilesuploads_del = new ArrayList<>();
            for (Long id : bo.getRemoveFilesuploads()) {
                IeFilesuploadBo ieFilesuploadBo = new IeFilesuploadBo();
                ieFilesuploadBo.setOssid(id);
                ieFilesuploads_del.add(ieFilesuploadBo);
            }
            ieFilesuploadService.delall(ieFilesuploads_del);
        }
    }

    /**
     * 修改风控单
     *
     * @param bo 风控单
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String,Object> updateByBo(IeWindControlsBo bo) {
        Map<String,Object> result = new HashMap<>();
        IeWindControls update = MapstructUtils.convert(bo, IeWindControls.class);
        validEntityBeforeSave(update);
        addControlPdt(bo, update);

        addControlReasons(bo, update);

        addAttentions(bo, update);

        addIeFilesupload(bo);
        baseMapper.updateById(update);
        result.put("docid",update.getDocid());
        result.put("docno",update.getDocno());
        return result;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeWindControls entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风控单信息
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
     * @param IeWindControlsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeWindControlsBo> IeWindControlsBos) {
        List<IeWindControls> IeWindControlss = BeanUtil.copyToList(IeWindControlsBos, IeWindControls.class);
        return baseMapper.saveBatchCom(IeWindControlss);
    }

    @Override
    public int cancelAudit(String docno) {
        LambdaQueryWrapper<IeWindControls> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeWindControls::getDocno, docno);
        IeWindControls ieWindControls = baseMapper.selectOne(lqw);
        Preconditions.checkArgument(ieWindControls.getAuditflag() == 1, "风控单未审核通过,无需取消审核!");
        LambdaUpdateWrapper<IeWindControls> ieWindControlsLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        ieWindControlsLambdaUpdateWrapper.eq(IeWindControls::getDocno, docno)
                .set(IeWindControls::getAuditflag, null)
                .set(IeWindControls::getAuditdate, null)
            .set(IeWindControls::getAuditopinion, null);
        return baseMapper.update(ieWindControlsLambdaUpdateWrapper);
    }

    @Override
    public int audit(IeWindControlsBo bo) {
        IeWindControls update = MapstructUtils.convert(bo, IeWindControls.class);
        validEntityBeforeSave(update);

        addAttentions(bo, update);

        addIeFilesupload(bo);
        return baseMapper.updateById(update);
    }

    @Override
    public Boolean selectWindControlsByInvoiceNo(String invoiceNo) {
        return baseMapper.selectWindControlsByInvoiceNo(invoiceNo) > 0;
    }

    @Override
    public String selectWindControlsByVendorname(String vendorname) {
        String s = baseMapper.selectWindControlsByVendorname(vendorname);
        String b = "";
        if(StringUtils.isNotEmpty( s)){
            // （INV：出口单证；JSD：出口结算单；PAY：付款；SET：收汇；QXB：启信宝；TAX：退税）
           if(s.equals("INV")){
               b = "出口单证";
           }else if (s.equals("JSD")){
               b = "出口结算单";
           }else if (s.equals("PAY")){
               b = "付款";
           }else if (s.equals("SET")){
               b = "收汇";
           }else if (s.equals("QXB")){
               b = "启信宝";
           }else if (s.equals("TAX")){
               b = "退税";
           }
        }
        return  b;
    }
}
