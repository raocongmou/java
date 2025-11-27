package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeCrmCustomers;
import org.dromara.system.domain.bo.IeCrmCustomersBo;
import org.dromara.system.domain.vo.IeCrmCustomersVo;
import org.dromara.system.mapper.IeCrmCustomersMapper;
import org.dromara.system.service.IIeCrmCustomersService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 客户资料Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-22
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeCrmCustomersServiceImpl extends ServiceImpl<IeCrmCustomersMapper, IeCrmCustomers> implements IIeCrmCustomersService {

    private final IeCrmCustomersMapper baseMapper;

    /**
     * 查询客户资料
     *
     * @param pkid 主键
     * @return 客户资料
     */
    @Override
    public IeCrmCustomersVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询客户资料列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 客户资料分页列表
     */
    @Override
    public TableDataInfo<IeCrmCustomersVo> queryPageList(IeCrmCustomersBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeCrmCustomers> lqw = buildQueryWrapper(bo);
        Page<IeCrmCustomersVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeCrmCustomersVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的客户资料列表
     *
     * @param bo 查询条件
     * @return 客户资料列表
     */
    @Override
    public List<IeCrmCustomersVo> queryList(IeCrmCustomersBo bo) {
        LambdaQueryWrapper<IeCrmCustomers> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeCrmCustomers> buildQueryWrapper(IeCrmCustomersBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeCrmCustomers> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeCrmCustomers::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), IeCrmCustomers::getCustno, bo.getCustno());
        lqw.eq(StringUtils.isNotBlank(bo.getAbbr()), IeCrmCustomers::getAbbr, bo.getAbbr());
        lqw.eq(StringUtils.isNotBlank(bo.getConamec()), IeCrmCustomers::getConamec, bo.getConamec());
        lqw.eq(StringUtils.isNotBlank(bo.getConamee()), IeCrmCustomers::getConamee, bo.getConamee());
        lqw.eq(bo.getEmployeeid() != null, IeCrmCustomers::getEmployeeid, bo.getEmployeeid());
        lqw.eq(StringUtils.isNotBlank(bo.getSource()), IeCrmCustomers::getSource, bo.getSource());
        lqw.eq(bo.getRegisterdate() != null, IeCrmCustomers::getRegisterdate, bo.getRegisterdate());
        lqw.eq(bo.getEmpid() != null, IeCrmCustomers::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), IeCrmCustomers::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTradetype()), IeCrmCustomers::getTradetype, bo.getTradetype());
        lqw.eq(StringUtils.isNotBlank(bo.getRegion()), IeCrmCustomers::getRegion, bo.getRegion());
        lqw.eq(StringUtils.isNotBlank(bo.getCountry()), IeCrmCustomers::getCountry, bo.getCountry());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), IeCrmCustomers::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), IeCrmCustomers::getAddr, bo.getAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getZipcode()), IeCrmCustomers::getZipcode, bo.getZipcode());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IeCrmCustomers::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), IeCrmCustomers::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getWebsite()), IeCrmCustomers::getWebsite, bo.getWebsite());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), IeCrmCustomers::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessscope()), IeCrmCustomers::getBusinessscope, bo.getBusinessscope());
        lqw.eq(StringUtils.isNotBlank(bo.getMarketcoverage()), IeCrmCustomers::getMarketcoverage, bo.getMarketcoverage());
        lqw.eq(bo.getRegistercapital() != null, IeCrmCustomers::getRegistercapital, bo.getRegistercapital());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinesslicense()), IeCrmCustomers::getBusinesslicense, bo.getBusinesslicense());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxregistration()), IeCrmCustomers::getTaxregistration, bo.getTaxregistration());
        lqw.eq(bo.getAnnualsales() != null, IeCrmCustomers::getAnnualsales, bo.getAnnualsales());
        lqw.eq(bo.getAnnualpurchase() != null, IeCrmCustomers::getAnnualpurchase, bo.getAnnualpurchase());
        lqw.eq(StringUtils.isNotBlank(bo.getMarketchannel()), IeCrmCustomers::getMarketchannel, bo.getMarketchannel());
        lqw.eq(StringUtils.isNotBlank(bo.getMarketposition()), IeCrmCustomers::getMarketposition, bo.getMarketposition());
        lqw.eq(StringUtils.isNotBlank(bo.getQualityrequirement()), IeCrmCustomers::getQualityrequirement, bo.getQualityrequirement());
        lqw.eq(StringUtils.isNotBlank(bo.getCompetitor()), IeCrmCustomers::getCompetitor, bo.getCompetitor());
        lqw.eq(StringUtils.isNotBlank(bo.getMajorcustomers()), IeCrmCustomers::getMajorcustomers, bo.getMajorcustomers());
        lqw.eq(StringUtils.isNotBlank(bo.getMajorvendor()), IeCrmCustomers::getMajorvendor, bo.getMajorvendor());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherequire()), IeCrmCustomers::getOtherequire, bo.getOtherequire());
        lqw.eq(StringUtils.isNotBlank(bo.getMemo()), IeCrmCustomers::getMemo, bo.getMemo());
        lqw.eq(StringUtils.isNotBlank(bo.getContacts()), IeCrmCustomers::getContacts, bo.getContacts());
        lqw.eq(StringUtils.isNotBlank(bo.getDuty()), IeCrmCustomers::getDuty, bo.getDuty());
        lqw.eq(bo.getValiddate() != null, IeCrmCustomers::getValiddate, bo.getValiddate());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IeCrmCustomers::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getEmpno()), IeCrmCustomers::getEmpno, bo.getEmpno());
        lqw.eq(StringUtils.isNotBlank(bo.getPrepay()), IeCrmCustomers::getPrepay, bo.getPrepay());
        lqw.eq(StringUtils.isNotBlank(bo.getPrereport()), IeCrmCustomers::getPrereport, bo.getPrereport());
        lqw.eq(StringUtils.isNotBlank(bo.getOffenline()), IeCrmCustomers::getOffenline, bo.getOffenline());
        return lqw;
    }

    /**
     * 新增客户资料
     *
     * @param bo 客户资料
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeCrmCustomersBo bo) {
        IeCrmCustomers add = MapstructUtils.convert(bo, IeCrmCustomers.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改客户资料
     *
     * @param bo 客户资料
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeCrmCustomersBo bo) {
        IeCrmCustomers update = MapstructUtils.convert(bo, IeCrmCustomers.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeCrmCustomers entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除客户资料信息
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
     * @param IeCrmCustomersBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeCrmCustomersBo> IeCrmCustomersBos) {
        List<IeCrmCustomers> IeCrmCustomerss = BeanUtil.copyToList(IeCrmCustomersBos, IeCrmCustomers.class);
        return baseMapper.saveBatchCom(IeCrmCustomerss);
    }
}
