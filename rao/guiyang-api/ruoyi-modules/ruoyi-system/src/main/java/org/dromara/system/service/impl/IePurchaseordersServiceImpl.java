package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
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
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.excelvo.IePurchaseordersExcelVo;
import org.dromara.system.domain.vo.*;
import org.dromara.system.mapper.*;
import org.dromara.system.service.IIeFileprocessService;
import org.dromara.system.service.ISysDictTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.service.IIePurchaseordersService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 国内采购合同Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IePurchaseordersServiceImpl extends ServiceImpl<IePurchaseordersMapper, IePurchaseorders> implements IIePurchaseordersService {

    private final IePurchaseordersMapper baseMapper;

    private  final IeVPurchaseOrderSMapper VBaseMapper;

    private final IePoproductmMapper goodsMapper;

    private final IePurchaseSetMapper iePurchaseSetMapper;

    private final IePurchasePayMapper iePurchasePayMapper;

    private final IePocontactinfoMapper iePocontactinfoMapper;

    private final IeFilesuploadServiceImpl ieFilesuploadService;

    private final IeProtocollocMapper ieProtocollocMapper;

    private final ISysDictTypeService dictTypeService;

    @Autowired
    private final IIeFileprocessService ieFileprocessService;

    @Autowired
    private CommFuncServiceImpl commFuncService;




    /**
     * 查询国内采购合同
     *
     * @param PONo 主键
     * @return 国内采购合同
     */
    @Override
    public IePurchaseordersVo queryById(String PONo){

        return CommTools.clearStrBlankone(baseMapper.selectVoById(PONo));
    }
    @Override
    public IeVPurchaseOrderSVO queryVOById(String PONo){
        return CommTools.clearStrBlankone(VBaseMapper.selectVoById(PONo));
    };

    /**
     * 查询国内采购合同-合同内容
     *
     * @param PONo 主键
     * @return 国内采购合同
     */
    @Override
    public IePurchaseordersVo queryConTractById(String PONo){
        //去除字符串属性的前后空格
        return CommTools.clearStrBlankone(baseMapper.selectVoById(PONo));
    }

    /**
     * 分页查询国内采购合同列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同分页列表
     */
    @Override
    public TableDataInfo<IePurchaseordersVo> queryPageList(IePurchaseordersBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        String objectno = "PM02";
        String sd01 = commFuncService.getDatashareSyntax(objectno, Math.toIntExact(loginUser.getEmployeeid()), "ie_v_PurchaseOrderS.EmployeeId", "ie_v_PurchaseOrderS.Empid");
        String IniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        String field = "ie_v_PurchaseOrderS.*";
        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<IeVPurchaseOrderS> lqw = buildQueryWrapper(bo);

        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

        }else{
            sd01 = StrUtil.format("(ie_v_PurchaseOrderS.EmployeeId = {} or ie_v_PurchaseOrderS.Empid = {})", loginUser.getEmployeeid(), loginUser.getEmployeeid());

        }


        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            whereOr = StrUtil.replace(sd01, "IE_PurchaseOrderS", "ie_v_PurchaseOrderS");
        } else {
            //没有查询条件  一般情况下

            whereOr = StrUtil.replace(StrUtil.format("{} AND {} ",  StrUtil.trim(IniQuerySyntax1), sd01), "IE_PurchaseOrderS", "ie_v_PurchaseOrderS");
        }



        Page<IePurchaseordersVo> ieInvoicesExcelVos = baseMapper.getvPurchaaseordersList(field, whereOr,pageQuery.build(),lqw);
        CommTools.clearStrBlank(ieInvoicesExcelVos.getRecords());

        if (CollUtil.isEmpty(ieInvoicesExcelVos.getRecords())) {
            return TableDataInfo.build();
        }


        return TableDataInfo.build(ieInvoicesExcelVos);
    }
    @Override
    public List<IePurchaseordersExcelVo> exportList(IePurchaseordersBo bo){
        LoginUser loginUser = LoginHelper.getLoginUser();
        String objectno = "PM02";
        String sd01 = commFuncService.getDatashareSyntax(objectno, Math.toIntExact(loginUser.getEmployeeid()), "ie_v_PurchaseOrderS.EmployeeId", "ie_v_PurchaseOrderS.Empid");
        String IniQuerySyntax1 = commFuncService.getIniQuerySyntax1(objectno);
        String field = "ie_v_PurchaseOrderS.*";
        String whereOr = "";
        Map<String, Object> params = bo.getParams();

        LambdaQueryWrapper<IeVPurchaseOrderS> lqw = buildQueryWrapper(bo);
        if (StrUtil.isNotBlank(lqw.getSqlSegment()) || StrUtil.isNotBlank(Convert.toStr(params.get("searchall")))) {
//            如果有查询条件
            whereOr = StrUtil.replace(sd01, "IE_PurchaseOrderS", "ie_v_PurchaseOrderS");
        } else {
            //没有查询条件  一般情况下

            whereOr = StrUtil.replace(StrUtil.format("{} AND {} ",  StrUtil.trim(IniQuerySyntax1), sd01), "IE_PurchaseOrderS", "ie_v_PurchaseOrderS");
        }
        List<IePurchaseordersExcelVo> list = baseMapper.getExportList(field, whereOr,lqw);
        CommTools.clearStrBlank(list);
//        List<SysDictDataVo> data = dictTypeService.selectDictDataByType("audit_status");
//        list.forEach(vo->{
//            vo.setAuditStatus(data.stream().filter(d->d.getDictValue().equals(vo.getAuditStatus())).map(SysDictDataVo::getDictLabel).toList().get(0));
//        });
        return list ;
    }

    /**
     * 查询符合条件的国内采购合同列表
     *
     * @param bo 查询条件
     * @return 国内采购合同列表
     */
    @Override
    public List<IePurchaseordersVo> queryList(IePurchaseordersBo bo) {
//        LambdaQueryWrapper<IeVPurchaseOrderS> lqw = buildQueryWrapper(bo);
//        return baseMapper.selectVoList(lqw);
        return new ArrayList<>();
    }

    private LambdaQueryWrapper<IeVPurchaseOrderS> buildQueryWrapper(IePurchaseordersBo bo) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVPurchaseOrderS> lqw = Wrappers.lambdaQuery();
        // 执行状态
        //lqw.apply(ObjectUtil.isNotEmpty(bo.getPOStatus()), "ie_v_PurchaseOrderS.POStatus =  {0} ",bo.getPOStatus());
        //要求开票日期
        lqw.between(params.get("beginYQSPDate") != null && params.get("endYQSPDate") != null,
            IeVPurchaseOrderS::getYqspdate, params.get("beginYQSPDate"), params.get("endYQSPDate"));
        //制作日期
        lqw.between(params.get("beginPODate") != null && params.get("endPODate") != null,
            IeVPurchaseOrderS::getPODate, params.get("beginPODate"), params.get("endPODate"));
        //出口日期
        lqw.between(params.get("beginMSD") != null && params.get("endMSD") != null,
            IeVPurchaseOrderS::getMSD, params.get("beginMSD"), params.get("endMSD"));
        //交接日期
        lqw.between(params.get("begintakeoverdate") != null && params.get("endtakeoverdate") != null,
            IeVPurchaseOrderS::getTakeoverdate, params.get("begintakeoverdate"), params.get("endtakeoverdate"));
        //报关美金
        lqw.apply(bo.getBegintotalbgusdamt() != null && bo.getEndtotalbgusdamt() != null,
            "totalbgusdamt BETWEEN {0} AND {1}", bo.getBegintotalbgusdamt(), bo.getEndtotalbgusdamt());
        //合同金额
        lqw.apply(bo.getBeginTotalPOValue() != null && bo.getEndTotalPOValue() != null,
            "TotalPOValue BETWEEN {0} AND {1}", bo.getBeginTotalPOValue(), bo.getEndTotalPOValue());
        //收票完成
        if(Objects.nonNull(bo.getOrderID()) &&  bo.getOrderID() == 1){
            lqw.apply("(COALESCE(ie_v_PurchaseOrderS.TotalPOValue, 0) <> 0 AND COALESCE(ie_v_PurchaseOrderS.TotalPOValue, 0) <= COALESCE((select sum(COALESCE(IE_PoinvoiceM1.noteamount,0)) from IE_PoinvoiceS,IE_PoinvoiceM1 where IE_PoinvoiceS.POInvoiceNo = IE_PoinvoiceM1.POInvoiceNo and IE_PoinvoiceS.AuditStatu like 'Y%' and IE_PoinvoiceM1.PONo = ie_v_PurchaseOrderS.PONo  ),0))");

        }
        if(Objects.nonNull(bo.getOrderID()) &&  bo.getOrderID() == 0){
            lqw.apply("(COALESCE(ie_v_PurchaseOrderS.TotalPOValue, 0) = 0 OR COALESCE(ie_v_PurchaseOrderS.TotalPOValue, 0) > COALESCE((select sum(COALESCE(IE_PoinvoiceM1.noteamount,0)) from IE_PoinvoiceS,IE_PoinvoiceM1 where IE_PoinvoiceS.POInvoiceNo = IE_PoinvoiceM1.POInvoiceNo and IE_PoinvoiceS.AuditStatu like 'Y%' and IE_PoinvoiceM1.PONo = ie_v_PurchaseOrderS.PONo  ),0))");

        }

        lqw.eq(StringUtils.isNotBlank(bo.getPONo()), IeVPurchaseOrderS::getPONo, bo.getPONo());
        lqw.eq(StringUtils.isNotBlank(bo.getPOStatus()), IeVPurchaseOrderS::getPOStatus, bo.getPOStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getAuditStatus()), IeVPurchaseOrderS::getAuditStatus, bo.getAuditStatus());
        lqw.eq(Objects.nonNull(bo.getPODate()), IeVPurchaseOrderS::getPODate, bo.getPODate());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderNo()), IeVPurchaseOrderS::getOrderNo, bo.getOrderNo());
        lqw.eq(StringUtils.isNotBlank(bo.getHxdh()), IeVPurchaseOrderS::getHxdh, bo.getHxdh());
        lqw.eq(StringUtils.isNotBlank(bo.getProtocolno()), IeVPurchaseOrderS::getProtocolno, bo.getProtocolno());
        lqw.like(StringUtils.isNotBlank(bo.getVendorName()), IeVPurchaseOrderS::getVendorName, bo.getVendorName());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IeVPurchaseOrderS::getConamejc, bo.getConamejc());
        lqw.eq(Objects.nonNull(bo.getYqspdate()), IeVPurchaseOrderS::getYqspdate, bo.getYqspdate());
        lqw.eq(StringUtils.isNotBlank(bo.getPayTerm()), IeVPurchaseOrderS::getPayTerm, bo.getPayTerm());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencyCode()), IeVPurchaseOrderS::getCurrencyCode, bo.getCurrencyCode());
        lqw.eq(Objects.nonNull(bo.getMSD()), IePurchaseorders::getMSD, bo.getMSD());
        lqw.eq(StringUtils.isNotBlank(bo.getEmpname()), IeVPurchaseOrderS::getEmpname, bo.getEmpname());
        lqw.eq(StringUtils.isNotBlank(bo.getEmployeeName()), IeVPurchaseOrderS::getEmployeeName, bo.getEmployeeName());
        lqw.eq(StringUtils.isNotBlank(bo.getDeptname()), IeVPurchaseOrderS::getDeptname, bo.getDeptname());
        lqw.eq(Objects.nonNull(bo.getTakeoverman()), IeVPurchaseOrderS::getTakeoverman, bo.getTakeoverman());
        lqw.eq(Objects.nonNull(bo.getIstakeover()), IeVPurchaseOrderS::getIstakeover, bo.getIstakeover());



        return lqw;
    }

    /**
     * 新增国内采购合同
     *
     * @param bo 国内采购合同
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePurchaseordersBo bo) {
        IePurchaseorders add = MapstructUtils.convert(bo, IePurchaseorders.class);
            validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPONo(add.getPONo());
        }
        return flag;
    }

    /**
     * 修改国内采购合同
     *
     * @param bo 国内采购合同
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePurchaseordersBo bo) {
        IePurchaseorders update = MapstructUtils.convert(bo, IePurchaseorders.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePurchaseorders entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内采购合同信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    @DSTransactional
    public Boolean deleteWithValidByIds(String[] ids, Boolean isValid) {
        List<IePurchaseorders> iePurchaseordersList  = baseMapper.selectList(Wrappers.lambdaQuery(IePurchaseorders.class).in(IePurchaseorders::getPONo, Convert.toList(ids)));
        LoginUser loginUser = LoginHelper.getLoginUser();
        iePurchaseordersList.forEach(item->{
            if(!item.getEmpid().equals(loginUser.getEmployeeid())){
                throw  new ServiceException("不能删除他人的单据");
            }
            if (!"D".equals(item.getAuditStatus().trim())){
                throw new ServiceException(item.getPONo()+"该出采购合同不可删除");
            }
        });

        ieFilesuploadService.removeallByinvoiceNos(ids);

        List<IePoproductm> iePoproductms = goodsMapper.selectList(Wrappers.lambdaQuery(IePoproductm.class).in(IePoproductm::getPONo, Convert.toList(ids)));
        if(CollectionUtils.isNotEmpty(iePoproductms)){
            goodsMapper.deleteByIds(iePoproductms.stream().map(IePoproductm::getPOProductID).toList());
        }
        List<IePurchaseSet> iePurchaseSets = iePurchaseSetMapper.selectList(Wrappers.lambdaQuery(IePurchaseSet.class).in(IePurchaseSet::getPono, Convert.toList(ids)));
        if (CollectionUtils.isNotEmpty(iePurchaseSets)){
            iePurchaseSetMapper.deleteByIds(iePurchaseSets.stream().map(IePurchaseSet::getMID).toList());
        }
        List<IePurchasePay> iePurchasePays = iePurchasePayMapper.selectList(Wrappers.lambdaQuery(IePurchasePay.class).in(IePurchasePay::getPono, Convert.toList(ids)));
        if (CollectionUtils.isNotEmpty(iePurchasePays)){
            iePurchasePayMapper.deleteByIds(iePurchasePays.stream().map(IePurchasePay::getMID).toList());
        }
        List<IePocontactinfo> iePocontactinfos = iePocontactinfoMapper.selectList(Wrappers.lambdaQuery(IePocontactinfo.class).in(IePocontactinfo::getPONO, Convert.toList(ids)));
        if (CollectionUtils.isNotEmpty(iePocontactinfos)){
            iePocontactinfoMapper.deleteByIds(iePocontactinfos.stream().map(IePocontactinfo::getPOContactInfoID).toList());
        }



        baseMapper.deleteByIds(Arrays.asList(ids));
        return true;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IePurchaseordersBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IePurchaseordersBo> IePurchaseordersBos) {
//        List<IePurchaseorders> IePurchaseorderss = BeanUtil.copyToList(IePurchaseordersBos, IePurchaseorders.class);
//        return baseMapper.saveBatchCom(IePurchaseorderss);
        return false;
    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    public IePurchaseordersVo insertEntirety(JSONObject param){
        LoginUser loginUser = LoginHelper.getLoginUser();
        //表主体内容
        IePurchaseordersBo iePurchaseorders = BeanUtil.toBean(param.getJSONObject("IePurchaseorders"), IePurchaseordersBo.class);
        if(Objects.isNull(iePurchaseorders)){
            throw  new ServiceException("缺少主体参数");
        }
        Long flag = baseMapper.selectCount(Wrappers.lambdaQuery(IePurchaseorders.class)
            .eq(IePurchaseorders::getPONo, iePurchaseorders.getPONo())
        );
        if(flag > 0){
            throw new ServiceException("采购合同号已存在");
        }
        if (loginUser != null) {
            iePurchaseorders.setEmpid(loginUser.getEmployeeid());
//            iePurchaseorders.setDeptID(loginUser.getDeptId());

        }
        iePurchaseorders.setNeedInspect("Y");
        iePurchaseorders.setTotalPOValueS(iePurchaseorders.getTotalPOValue());
        iePurchaseorders.setPayflag(0L);
        iePurchaseorders.setPotype("1");
        baseMapper.insert(BeanUtil.toBean(iePurchaseorders, IePurchaseorders.class));

//        VBaseMapper.updateById(BeanUtil.toBean(iePurchaseorders, IeVPurchaseOrderS.class));

        //商品列表
        List<IePoproductmBo> goodsInsertRecords = BeanUtil.copyToList(param.getJSONObject("IePoproductm").getJSONArray("insertRecords"), IePoproductmBo.class);
        if(CollectionUtils.isNotEmpty(goodsInsertRecords)){
            for (IePoproductmBo vo : goodsInsertRecords) {
                vo.setPONo(iePurchaseorders.getPONo());
                Long iePoProductMID = Convert.toLong(commFuncService.getNextObjid("IE_POProductMID"));
                vo.setPOProductID(iePoProductMID);
                vo.setSubSumValueS(vo.getSubSumValue().multiply(iePurchaseorders.getExchRate()));

            }
            goodsMapper.insertBatch(BeanUtil.copyToList(goodsInsertRecords, IePoproductm.class));
        }

        //预计收汇情况
        List<IePurchaseSetBo> purchaseSetinsertRecords = BeanUtil.copyToList(param.getJSONObject("IePurchaseSet").getJSONArray("insertRecords"), IePurchaseSetBo.class);
        if(CollectionUtils.isNotEmpty(purchaseSetinsertRecords)){
            for (IePurchaseSetBo vo : purchaseSetinsertRecords){
                vo.setPono(iePurchaseorders.getPONo());
                vo.setSetrmbamount(vo.getSetusdamount().multiply(vo.getExchangerate()));
                iePurchaseSetMapper.insert(BeanUtil.toBean(vo, IePurchaseSet.class));
            }
        }

        //预计付款情况
        List<IePurchasePayBo> purchasePayinsertRecords = BeanUtil.copyToList(param.getJSONObject("IePurchasePay").getJSONArray("insertRecords"), IePurchasePayBo.class);
        if (CollectionUtils.isNotEmpty(purchasePayinsertRecords)){
            for (IePurchasePayBo vo : purchasePayinsertRecords){
                vo.setPono(iePurchaseorders.getPONo());
                iePurchasePayMapper.insert(BeanUtil.toBean(vo, IePurchasePay.class));
            }
        }

        //联系信息
        IePocontactinfoBo iePocontactinfoB = BeanUtil.toBean(param.getJSONObject("IePocontactinfo").getJSONObject("B"), IePocontactinfoBo.class);
        IePocontactinfoBo iePocontactinfoV = BeanUtil.toBean(param.getJSONObject("IePocontactinfo").getJSONObject("V"), IePocontactinfoBo.class);
        iePocontactinfoB.setControla("B");
        iePocontactinfoV.setControla("V");
        iePocontactinfoB.setPONO(iePurchaseorders.getPONo());
        iePocontactinfoV.setPONO(iePurchaseorders.getPONo());
        iePocontactinfoB.setConamejc(iePurchaseorders.getConamejc());
        iePocontactinfoB.setContInfoId(iePurchaseorders.getContinfoid());
        iePocontactinfoMapper.insert(BeanUtil.toBean(iePocontactinfoB, IePocontactinfo.class));
        iePocontactinfoMapper.insert(BeanUtil.toBean(iePocontactinfoV, IePocontactinfo.class));

        //附件操作
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(0L);
                obj.setObjectno("PM02");
                obj.setObjno(iePurchaseorders.getPONo());

                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        return BeanUtil.toBean(iePurchaseorders, IePurchaseordersVo.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public IePurchaseordersVo updateEntirety(JSONObject param){
        LoginUser loginUser = LoginHelper.getLoginUser();
        //表主体内容
        IePurchaseordersBo iePurchaseorders = BeanUtil.toBean(param.getJSONObject("IePurchaseorders"), IePurchaseordersBo.class);
        if(Objects.isNull(iePurchaseorders)){
            throw  new ServiceException("缺少主体参数");
        }
        Long flag = baseMapper.selectCount(Wrappers.lambdaQuery(IePurchaseorders.class)
            .eq(IePurchaseorders::getPONo, iePurchaseorders.getPONo())
        );
        if(flag.compareTo(0L) == 0){
            throw new ServiceException("采购合同号不存在");
        }
        baseMapper.updateById(BeanUtil.toBean(iePurchaseorders, IePurchaseorders.class));


        //商品列表
        List<IePoproductmBo> goodsInsertRecords = BeanUtil.copyToList(param.getJSONObject("IePoproductm").getJSONArray("insertRecords"), IePoproductmBo.class);
        List<IePoproductmBo> goodsUpdateRecords = BeanUtil.copyToList(param.getJSONObject("IePoproductm").getJSONArray("updateRecords"), IePoproductmBo.class);
        List<IePoproductmBo> goodsRemoveRecords = BeanUtil.copyToList(param.getJSONObject("IePoproductm").getJSONArray("removeRecords"), IePoproductmBo.class);
        if(CollectionUtils.isNotEmpty(goodsInsertRecords)){
            for (IePoproductmBo vo : goodsInsertRecords) {
                vo.setPONo(iePurchaseorders.getPONo());
                vo.setSubSumValueS(vo.getSubSumValue().multiply(iePurchaseorders.getExchRate()));
                vo.setPOProductID((Long) commFuncService.getNextObjid("IE_POProductMID"));
            }
            goodsMapper.insertBatch(BeanUtil.copyToList(goodsInsertRecords, IePoproductm.class));
        }
        if(CollectionUtils.isNotEmpty(goodsUpdateRecords)){
            for (IePoproductmBo vo : goodsUpdateRecords) {
                vo.setSubSumValueS(vo.getSubSumValue().multiply(iePurchaseorders.getExchRate()));
            }
            goodsMapper.updateBatchById(BeanUtil.copyToList(goodsUpdateRecords, IePoproductm.class));
        }
        if(CollectionUtils.isNotEmpty(goodsRemoveRecords)){
            List<Long> ids = goodsRemoveRecords.stream().map(IePoproductmBo::getPOProductID).toList();
            goodsMapper.deleteByIds(ids);


        }


        //预计收汇情况
        List<IePurchaseSetBo> purchaseSetinsertRecords = BeanUtil.copyToList(param.getJSONObject("IePurchaseSet").getJSONArray("insertRecords"), IePurchaseSetBo.class);
        List<IePurchaseSetBo> purchaseSetsupdateRecords = BeanUtil.copyToList(param.getJSONObject("IePurchaseSet").getJSONArray("updateRecords"), IePurchaseSetBo.class);
        List<IePurchaseSetBo> purchaseSetremoveRecords = BeanUtil.copyToList(param.getJSONObject("IePurchaseSet").getJSONArray("removeRecords"), IePurchaseSetBo.class);

        if(CollectionUtils.isNotEmpty(purchaseSetinsertRecords)){
            for (IePurchaseSetBo vo : purchaseSetinsertRecords){
                vo.setPono(iePurchaseorders.getPONo());
                vo.setSetrmbamount(vo.getSetusdamount().multiply(vo.getExchangerate()));
                iePurchaseSetMapper.insert(BeanUtil.toBean(vo, IePurchaseSet.class));
            }
//            iePurchaseSetMapper.insertBatch(purchaseSetinsertRecords);

        }
        if(CollectionUtils.isNotEmpty(purchaseSetsupdateRecords)){
            iePurchaseSetMapper.updateBatchById(BeanUtil.copyToList(purchaseSetsupdateRecords, IePurchaseSet.class));
        }
        if (CollectionUtils.isNotEmpty(purchaseSetremoveRecords)){
            List<Long> ids = purchaseSetremoveRecords.stream().map(IePurchaseSetBo::getMID).toList();
            iePurchaseSetMapper.deleteByIds(ids);
        }

        //预计付款情况
        List<IePurchasePayBo> purchasePayinsertRecords = BeanUtil.copyToList(param.getJSONObject("IePurchasePay").getJSONArray("insertRecords"), IePurchasePayBo.class);
        List<IePurchasePayBo> purchasePayupdateRecords = BeanUtil.copyToList(param.getJSONObject("IePurchasePay").getJSONArray("updateRecords"), IePurchasePayBo.class);
        List<IePurchasePayBo> purchasePayremoveRecords = BeanUtil.copyToList(param.getJSONObject("IePurchasePay").getJSONArray("removeRecords"), IePurchasePayBo.class);
        if (CollectionUtils.isNotEmpty(purchasePayinsertRecords)){
            for (IePurchasePayBo vo : purchasePayinsertRecords){
                vo.setPono(iePurchaseorders.getPONo());
                iePurchasePayMapper.insert(BeanUtil.toBean(vo, IePurchasePay.class));
            }
        }
        if (CollectionUtils.isNotEmpty(purchasePayupdateRecords)){
            iePurchasePayMapper.updateBatchById(BeanUtil.copyToList(purchasePayupdateRecords, IePurchasePay.class));
        }
        if(CollectionUtils.isNotEmpty(purchasePayremoveRecords)){
            List<Long> ids = purchasePayremoveRecords.stream().map(IePurchasePayBo::getMID).toList();
            iePurchasePayMapper.deleteByIds(ids);
        }

        //联系信息
        IePocontactinfoBo iePocontactinfoB = BeanUtil.toBean(param.getJSONObject("IePocontactinfo").getJSONObject("B"), IePocontactinfoBo.class);
        IePocontactinfoBo iePocontactinfoV = BeanUtil.toBean(param.getJSONObject("IePocontactinfo").getJSONObject("V"), IePocontactinfoBo.class);
        Long bNum = iePocontactinfoMapper.selectCount(Wrappers.lambdaQuery(IePocontactinfo.class)
            .eq(IePocontactinfo::getPONO, iePurchaseorders.getPONo())
            .eq(IePocontactinfo::getControla, "B")

        );
        Long vNum = iePocontactinfoMapper.selectCount(Wrappers.lambdaQuery(IePocontactinfo.class)
            .eq(IePocontactinfo::getPONO, iePurchaseorders.getPONo())
            .eq(IePocontactinfo::getControla, "V")

        );
        iePocontactinfoB.setConamejc(iePurchaseorders.getConamejc());
        iePocontactinfoB.setContInfoId(iePurchaseorders.getContinfoid());
        if(bNum.compareTo(0L) == 0){
            iePocontactinfoB.setPONO(iePurchaseorders.getPONo());
            iePocontactinfoMapper.insert(BeanUtil.toBean(iePocontactinfoB, IePocontactinfo.class));
        } else{
            iePocontactinfoMapper.updateById(BeanUtil.toBean(iePocontactinfoB, IePocontactinfo.class));
        }
        if(vNum.compareTo(0L) == 0){
            iePocontactinfoV.setPONO(iePurchaseorders.getPONo());
            iePocontactinfoMapper.insert(BeanUtil.toBean(iePocontactinfoV, IePocontactinfo.class));
        } else {
            iePocontactinfoMapper.updateById(BeanUtil.toBean(iePocontactinfoV, IePocontactinfo.class));
        }

        //附件操作
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);
        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setObjectno("PM02");
                obj.setObjno(iePurchaseorders.getPONo());
                obj.setDocentry(0L);
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }


        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }

        return BeanUtil.toBean(iePurchaseorders, IePurchaseordersVo.class);
    }

    @Override
    public void goodsInvoiceAmount(IePurchaseordersBo iePurchaseorders){
        //放在前端计算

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

            LambdaUpdateWrapper<IePurchaseorders> upw = Wrappers.lambdaUpdate(IePurchaseorders.class);
            upw.eq(IePurchaseorders::getPONo, spf.getObjno());
            upw.set(IePurchaseorders::getAuditStatus, auditstatus);
            return Db.update(upw);
        }else if (flag == 3 || flag == 4 || flag == 5){
            auditstatus = "S";

            String auditgroupno = Convert.toStr(adg.get("auditgroupno"));
            if (ObjectUtil.isEmpty(auditgroupno)){
                throw new ServiceException("审批组为空");
            }
            spf.setAuditgroupno(auditgroupno);
            ieFileprocessService.apply(spf,userId);

            LambdaUpdateWrapper<IePurchaseorders> upw = Wrappers.lambdaUpdate(IePurchaseorders.class);
            upw.eq(IePurchaseorders::getPONo, spf.getObjno());
            upw.set(IePurchaseorders::getAuditStatus, auditstatus);
            return Db.update(upw);
        }

        return false;

    }

    @Override
    public boolean auditcancel(spFileaudit spf, Long userId) {
        IePurchaseordersVo vo = this.queryById(spf.getObjno());
        if (ObjectUtil.notEqual(vo.getAuditStatus(),"Y2")){
            ieFileprocessService.undo(spf,userId);
            LambdaUpdateWrapper<IePurchaseorders> upw = Wrappers.lambdaUpdate(IePurchaseorders.class);
            upw.eq(IePurchaseorders::getPONo, spf.getObjno());
            upw.set(IePurchaseorders::getAuditStatus, "UN");
            Db.update(upw);
        }
        return true;
    }

    /**
     * 检查当前用户是否可以获取信息
     */
    @Override
    public boolean checkUser(Map<String, String> map) {
        String PONo = Convert.toStr(map.get("PONo"));
        if (ObjectUtil.isNull(PONo)){
            throw new ServiceException("请输入正确的发票号");
        }
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(1);

        IePurchaseordersBo bo = new IePurchaseordersBo();
        bo.setPONo(PONo);

        TableDataInfo<IePurchaseordersVo> res = this.queryPageList(bo, pageQuery);

        if (res.getTotal() != 1){
            throw new ServiceException("当前用户无权限获取该发票信息");
        }
        return false;
    }
}
