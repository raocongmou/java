package org.dromara.system.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeInvoices1;
import org.dromara.system.domain.bo.IeInvoices1Bo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeInvoices1Vo;
import org.dromara.system.mapper.IeInvoices1Mapper;
import org.dromara.system.service.IIeInvoices1Service;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 出口单证附加信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-07
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeInvoices1ServiceImpl implements IIeInvoices1Service {

    private final IeInvoices1Mapper baseMapper;

    /**
     * 查询出口单证附加信息
     *
     * @param InvoiceNo 主键
     * @return 出口单证附加信息
     */
    @Override
    public IeInvoices1Vo queryById(String InvoiceNo){
        return baseMapper.selectVoById(InvoiceNo);
    }

    /**
     * 分页查询出口单证附加信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口单证附加信息分页列表
     */
    @Override
    public TableDataInfo<IeInvoices1Vo> queryPageList(IeInvoices1Bo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoices1> lqw = buildQueryWrapper(bo);
        Page<IeInvoices1Vo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInvoices1Vo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口单证附加信息列表
     *
     * @param bo 查询条件
     * @return 出口单证附加信息列表
     */
    @Override
    public List<IeInvoices1Vo> queryList(IeInvoices1Bo bo) {
        LambdaQueryWrapper<IeInvoices1> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvoices1> buildQueryWrapper(IeInvoices1Bo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvoices1> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceNo()), IeInvoices1::getInvoiceNo, bo.getInvoiceNo());
        lqw.eq(StringUtils.isNotBlank(bo.getShippLine()), IeInvoices1::getShippLine, bo.getShippLine());
        lqw.eq(bo.getInsurPlus() != null, IeInvoices1::getInsurPlus, bo.getInsurPlus());
        lqw.eq(StringUtils.isNotBlank(bo.getFreightNo()), IeInvoices1::getFreightNo, bo.getFreightNo());
        lqw.eq(StringUtils.isNotBlank(bo.getShipper()), IeInvoices1::getShipper, bo.getShipper());
        lqw.eq(StringUtils.isNotBlank(bo.getConsignee()), IeInvoices1::getConsignee, bo.getConsignee());
        lqw.eq(StringUtils.isNotBlank(bo.getNotifyparty()), IeInvoices1::getNotifyparty, bo.getNotifyparty());
        lqw.eq(StringUtils.isNotBlank(bo.getFreightfee()), IeInvoices1::getFreightfee, bo.getFreightfee());
        lqw.eq(StringUtils.isNotBlank(bo.getTransTool()), IeInvoices1::getTransTool, bo.getTransTool());
        lqw.like(StringUtils.isNotBlank(bo.getOutVesselName()), IeInvoices1::getOutVesselName, bo.getOutVesselName());
        lqw.eq(bo.getShippFee() != null, IeInvoices1::getShippFee, bo.getShippFee());
        lqw.eq(StringUtils.isNotBlank(bo.getBlnum()), IeInvoices1::getBlnum, bo.getBlnum());
        lqw.eq(StringUtils.isNotBlank(bo.getAssured()), IeInvoices1::getAssured, bo.getAssured());
        lqw.eq(bo.getEstimInsurFee() != null, IeInvoices1::getEstimInsurFee, bo.getEstimInsurFee());
        lqw.like(StringUtils.isNotBlank(bo.getInsurCoName()), IeInvoices1::getInsurCoName, bo.getInsurCoName());
        lqw.eq(StringUtils.isNotBlank(bo.getApplicant()), IeInvoices1::getApplicant, bo.getApplicant());
        lqw.eq(StringUtils.isNotBlank(bo.getAppTel()), IeInvoices1::getAppTel, bo.getAppTel());
        lqw.eq(StringUtils.isNotBlank(bo.getClaimAddr()), IeInvoices1::getClaimAddr, bo.getClaimAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getRefranceNo()), IeInvoices1::getRefranceNo, bo.getRefranceNo());
        lqw.eq(bo.getExportDate() != null, IeInvoices1::getExportDate, bo.getExportDate());
        lqw.like(StringUtils.isNotBlank(bo.getDealCoName()), IeInvoices1::getDealCoName, bo.getDealCoName());
        lqw.eq(StringUtils.isNotBlank(bo.getConfirmNo()), IeInvoices1::getConfirmNo, bo.getConfirmNo());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxproperty()), IeInvoices1::getTaxproperty, bo.getTaxproperty());
        lqw.eq(StringUtils.isNotBlank(bo.getPermissionNo()), IeInvoices1::getPermissionNo, bo.getPermissionNo());
        lqw.eq(StringUtils.isNotBlank(bo.getDocuments()), IeInvoices1::getDocuments, bo.getDocuments());
        lqw.eq(StringUtils.isNotBlank(bo.getManufactory()), IeInvoices1::getManufactory, bo.getManufactory());
        lqw.eq(bo.getPackingCost() != null, IeInvoices1::getPackingCost, bo.getPackingCost());
        lqw.eq(bo.getDomFrghtCharge() != null, IeInvoices1::getDomFrghtCharge, bo.getDomFrghtCharge());
        lqw.eq(bo.getOtherCost() != null, IeInvoices1::getOtherCost, bo.getOtherCost());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherChar1()), IeInvoices1::getOtherChar1, bo.getOtherChar1());
        lqw.eq(StringUtils.isNotBlank(bo.getControlb()), IeInvoices1::getControlb, bo.getControlb());
        lqw.eq(bo.getInsurAmount() != null, IeInvoices1::getInsurAmount, bo.getInsurAmount());
        lqw.eq(bo.getPreIncidental() != null, IeInvoices1::getPreIncidental, bo.getPreIncidental());
        lqw.eq(bo.getISOtherFee() != null, IeInvoices1::getISOtherFee, bo.getISOtherFee());
        lqw.eq(bo.getShortage() != null, IeInvoices1::getShortage, bo.getShortage());
        lqw.eq(StringUtils.isNotBlank(bo.getPackageType()), IeInvoices1::getPackageType, bo.getPackageType());
        lqw.eq(StringUtils.isNotBlank(bo.getBillman()), IeInvoices1::getBillman, bo.getBillman());
        lqw.eq(bo.getIsChecked() != null, IeInvoices1::getIsChecked, bo.getIsChecked());
        lqw.eq(bo.getIsModified() != null, IeInvoices1::getIsModified, bo.getIsModified());
        lqw.eq(StringUtils.isNotBlank(bo.getCheckedDes()), IeInvoices1::getCheckedDes, bo.getCheckedDes());
        lqw.eq(StringUtils.isNotBlank(bo.getModifiedDes()), IeInvoices1::getModifiedDes, bo.getModifiedDes());
        lqw.eq(bo.getSbdate() != null, IeInvoices1::getSbdate, bo.getSbdate());
        lqw.eq(bo.getTddate() != null, IeInvoices1::getTddate, bo.getTddate());
        lqw.eq(bo.getUniqueid() != null, IeInvoices1::getUniqueid, bo.getUniqueid());
        lqw.eq(StringUtils.isNotBlank(bo.getTransCoNo()), IeInvoices1::getTransCoNo, bo.getTransCoNo());
        return lqw;
    }

    /**
     * 新增出口单证附加信息
     *
     * @param bo 出口单证附加信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvoices1Bo bo) {

//        bo.setContral("Y");

        IeInvoices1 add = MapstructUtils.convert(bo, IeInvoices1.class);
        add.setContral("Y");
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInvoiceNo(add.getInvoiceNo());
        }
        return flag;
    }

    /**
     * 设置默认信息
     * @param obj
     */
    @Override
    public void setDefinfo(IeInvoices1Bo obj, IeInvoicesBo ieInvoicesBo){

    }

    /**
     * 修改出口单证附加信息
     *
     * @param bo 出口单证附加信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvoices1Bo bo) {
        IeInvoices1 update = MapstructUtils.convert(bo, IeInvoices1.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvoices1 entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口单证附加信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    @Override
    public IeInvoices1Vo queryByNo(String invoiceNo) {
        LambdaQueryWrapper<IeInvoices1> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInvoices1::getInvoiceNo, invoiceNo);
        IeInvoices1Vo ieInvoices1Vo = baseMapper.selectVoOne(lqw);

        return ieInvoices1Vo;
    }

    @Override
    public void checkConfirmNoUnique(IeInvoices1 ieInvoices1Bo) {
        QueryWrapper<IeInvoices1> objectQueryWrapper = new QueryWrapper<>();
        String confirmNo = ieInvoices1Bo.getConfirmNo();
        if(StrUtil.isEmpty(confirmNo)){
            return;
        }
        objectQueryWrapper.eq("ConfirmNo",ieInvoices1Bo.getConfirmNo());
        objectQueryWrapper.ne("uniqueid",ieInvoices1Bo.getUniqueid());
        boolean exists = baseMapper.exists(objectQueryWrapper);
        if(exists){
            throw new ServiceException("内部编号重复");
        }
    }

    /**
     * 更新
     * @param ieInvoices1
     * @return
     */
    @Override
    public boolean update(IeInvoices1 ieInvoices1) {
        //检查
        this.checkConfirmNoUnique(ieInvoices1);

        UpdateWrapper<IeInvoices1> qw = new UpdateWrapper<>();
        qw.eq("uniqueid", ieInvoices1.getUniqueid());
        IeInvoices1 clone = ObjectUtil.clone(ieInvoices1);
        clone.setUniqueid(null);
        return baseMapper.update(clone, qw) > 0;
    }

    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvoices1> qw = new QueryWrapper<>();
        qw.in("InvoiceNo", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }
}
