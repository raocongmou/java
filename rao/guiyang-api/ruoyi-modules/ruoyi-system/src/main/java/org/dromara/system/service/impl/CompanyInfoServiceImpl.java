package org.dromara.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.CompanyInfoBo;
import org.dromara.system.domain.vo.CompanyInfoVo;
import org.dromara.system.enums.NumberEnum;
import org.dromara.system.mapper.*;
import org.dromara.system.service.ICompanyInfoService;
import org.dromara.system.tools.CommTools;
import org.dromara.system.utils.DataValidatorUtil;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author LionLi
 * @date 2025-08-06
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class CompanyInfoServiceImpl extends ServiceImpl<CompanyInfoMapper, CompanyInfo> implements ICompanyInfoService {

    private final CompanyInfoMapper baseMapper;
    private final IeProtocollocMapper ieProtocollocMapper;
    private final IePaymentsMapper iePaymentsMapper;
    private final IeSettlementsMapper ieSettlementsMapper;
    private final IeInvoicesMapper ieInvoicesMapper;
    private final IePoinvoicesMapper iePoinvoicesMapper;
    private final IePurchaseordersMapper iePurchaseordersMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 主键
     * @return 【请填写功能名称】
     */
    @Override
    public CompanyInfoVo queryById(Long id){
        LambdaQueryWrapper<CompanyInfo> lqw = Wrappers.lambdaQuery();
        LambdaQueryWrapper<CompanyInfo> wrapper = lqw.eq(CompanyInfo::getId, id);

        return baseMapper.selectVoOne(wrapper);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<CompanyInfoVo> queryPageList(CompanyInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CompanyInfo> lqw = buildQueryWrapper(bo);
        Page<CompanyInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<CompanyInfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<CompanyInfoVo> queryList(CompanyInfoBo bo) {
        LambdaQueryWrapper<CompanyInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<CompanyInfo> buildQueryWrapper(CompanyInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<CompanyInfo> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getConame()), CompanyInfo::getConame, bo.getConame());
        lqw.eq(StringUtils.isNotBlank(bo.getConamee()), CompanyInfo::getConamee, bo.getConamee());
        lqw.like(StringUtils.isNotBlank(bo.getCountryname()), CompanyInfo::getCountryname, bo.getCountryname());
        lqw.like(StringUtils.isNotBlank(bo.getStatename()), CompanyInfo::getStatename, bo.getStatename());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrynamee()), CompanyInfo::getCountrynamee, bo.getCountrynamee());
        lqw.eq(StringUtils.isNotBlank(bo.getStatenamee()), CompanyInfo::getStatenamee, bo.getStatenamee());
        lqw.like(StringUtils.isNotBlank(bo.getCityname()), CompanyInfo::getCityname, bo.getCityname());
        lqw.eq(StringUtils.isNotBlank(bo.getCitynamee()), CompanyInfo::getCitynamee, bo.getCitynamee());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), CompanyInfo::getAddr, bo.getAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getAddre()), CompanyInfo::getAddre, bo.getAddre());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), CompanyInfo::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), CompanyInfo::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getZipcode()), CompanyInfo::getZipcode, bo.getZipcode());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), CompanyInfo::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), CompanyInfo::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getCocode()), CompanyInfo::getCocode, bo.getCocode());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxcode()), CompanyInfo::getTaxcode, bo.getTaxcode());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), CompanyInfo::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), CompanyInfo::getTaxno, bo.getTaxno());
        lqw.like(StringUtils.isNotBlank(bo.getBankname()), CompanyInfo::getBankname, bo.getBankname());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(CompanyInfoBo bo) {
        CompanyInfo add = MapstructUtils.convert(bo, CompanyInfo.class);
        validEntityBeforeSave(add);
        add.setContinfotype(NumberEnum.ONE.getCode());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(CompanyInfoBo bo) {
        CompanyInfo update = MapstructUtils.convert(bo, CompanyInfo.class);
        validEntityBeforeSave(update);
        verify(List.of(bo.getConamejc()));
        return baseMapper.updateById(update) > 0;
    }

    private void verify(List<String> conamejcList) {
        LambdaQueryWrapper<IeProtocolloc> wrapper = Wrappers.lambdaQuery();
        wrapper.in(IeProtocolloc::getConamejc, conamejcList);
        if (ieProtocollocMapper.selectCount(wrapper) > 0) {
            throw new BaseException("公司简称被出口协议使用");
        }

        LambdaQueryWrapper<IePayments> wrapper1 = Wrappers.lambdaQuery();
        wrapper1.in(IePayments::getCoNameJc, conamejcList);
        if (iePaymentsMapper.selectCount(wrapper1) > 0) {
            throw new BaseException("公司简称被付款通知单使用");
        }

        LambdaQueryWrapper<IeSettlements> wrapper2 = Wrappers.lambdaQuery();
        wrapper2.in(IeSettlements::getConamejc, conamejcList);
        if (ieSettlementsMapper.selectCount(wrapper2) > 0) {
            throw new BaseException("公司简称被收汇水单使用");
        }

        LambdaQueryWrapper<IeInvoices> wrapper3 = Wrappers.lambdaQuery();
        wrapper3.in(IeInvoices::getConamejc, conamejcList);
        if (ieInvoicesMapper.selectCount(wrapper3) > 0) {
            throw new BaseException("公司简称被出口单证使用");
        }

        LambdaQueryWrapper<IePoinvoices> wrapper4 = Wrappers.lambdaQuery();
        wrapper4.in(IePoinvoices::getConamejc, conamejcList);
        if (iePoinvoicesMapper.selectCount(wrapper4) > 0) {
            throw new BaseException("公司简称被采购发票登记使用");
        }

        LambdaQueryWrapper<IePurchaseorders> wrapper5 = Wrappers.lambdaQuery();
        wrapper5.in(IePurchaseorders::getConamejc, conamejcList);
        if (iePurchaseordersMapper.selectCount(wrapper5) > 0) {
            throw new BaseException("公司简称被采购合同使用");
        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(CompanyInfo entity){
        LambdaQueryWrapper<CompanyInfo> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(CompanyInfo::getConame, entity.getConame());
        wrapper.ne(entity.getId() != null, CompanyInfo::getId, entity.getId());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BaseException("公司名称已存在");
        }

        String regex = "^[0-9A-HJ-NPQRTUWXY]{2}\\d{6}[0-9A-HJ-NPQRTUWXY]{10}$";
        if (!entity.getTaxcode().matches(regex)) {
            throw new BaseException("格式应为18位信用社用代码");
        }

        wrapper.clear();
        wrapper.eq(CompanyInfo::getTaxcode, entity.getTaxcode());
        wrapper.ne(entity.getId() != null, CompanyInfo::getId, entity.getId());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BaseException("社会信用代码已存在");
        }

        wrapper.clear();
        wrapper.eq(CompanyInfo::getConamejc, entity.getConamejc());
        wrapper.ne(entity.getId() != null, CompanyInfo::getId, entity.getId());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new BaseException("公司简称已存在");
        }

        if (!DataValidatorUtil.isValidPhoneOrFixed(entity.getPhone())) {
            throw new BaseException("手机号格式不正确");
        }
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public void deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        LambdaQueryWrapper<CompanyInfo> wrapper = Wrappers.lambdaQuery();
        wrapper.in(CompanyInfo::getId, ids);
        wrapper.select(CompanyInfo::getConamejc);
        List<String> conamejcList = baseMapper.selectVoList(wrapper).stream()
            .map(CompanyInfoVo::getConamejc)
            .filter(Objects::nonNull)
            .distinct()
            .toList();

        verify(conamejcList);

        baseMapper.deleteByIds(ids);

    }
}
