package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.IeCustomers;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.IeCustomersBo;
import org.dromara.system.domain.vo.IeCustomersVo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
import org.dromara.system.mapper.IeCustomersMapper;
import org.dromara.system.service.IIeCustomersService;
import org.dromara.system.service.VAdminService;
import org.dromara.system.service.VEmpService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 境外客户信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-22
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeCustomersServiceImpl extends ServiceImpl<IeCustomersMapper, IeCustomers> implements IIeCustomersService {

    private final IeCustomersMapper baseMapper;

    private final CommFuncServiceImpl commFuncService;

    /**
     * 查询境外客户信息
     *
     * @param custno 主键
     * @return 境外客户信息
     */
    @Override
    public IeCustomersVo queryById(String custno) {
        return baseMapper.selectIeCustomersVoById(custno);
    }

    /**
     * 分页查询境外客户信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 境外客户信息分页列表
     */
    @Override
    public TableDataInfo<IeCustomersVo> queryPageList(IeCustomersBo bo, PageQuery pageQuery) {
//        LambdaQueryWrapper<IeCustomers> lqw = buildQueryWrapper(bo);
//        Page<IeCustomersVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        Page<IeCustomersVo> result = baseMapper.selectIeCustomersVoPage(pageQuery.build(), bo);
        List<IeCustomersVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的境外客户信息列表
     *
     * @param bo 查询条件
     * @return 境外客户信息列表
     */
    @Override
    public List<IeCustomersVo> queryList(IeCustomersBo bo) {
        LambdaQueryWrapper<IeCustomers> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeCustomers> buildQueryWrapper(IeCustomersBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeCustomers> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), IeCustomers::getCustno, bo.getCustno());
        lqw.eq(StringUtils.isNotBlank(bo.getConamee()), IeCustomers::getConamee, bo.getConamee());
        lqw.eq(StringUtils.isNotBlank(bo.getAbbreviation()), IeCustomers::getAbbreviation, bo.getAbbreviation());
        lqw.eq(StringUtils.isNotBlank(bo.getCoaddre()), IeCustomers::getCoaddre, bo.getCoaddre());
        lqw.eq(StringUtils.isNotBlank(bo.getCountrye()), IeCustomers::getCountrye, bo.getCountrye());
        lqw.eq(StringUtils.isNotBlank(bo.getCountryc()), IeCustomers::getCountryc, bo.getCountryc());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IeCustomers::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), IeCustomers::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), IeCustomers::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getBp()), IeCustomers::getBp, bo.getBp());
        return lqw;
    }

    /**
     * 新增境外客户信息
     *
     * @param bo 境外客户信息
     * @return 是否新增成功
     */
    @Override
    public String insertByBo(IeCustomersBo bo) {
        IeCustomers add = MapstructUtils.convert(bo, IeCustomers.class);
        validEntityBeforeSave(add);
        // 生成公司号
        String cst04 = Convert.toStr(commFuncService.getNextObjno("CST04", ""));
        add.setCustno(cst04);
        // 业务员和管理员为空时默认当前操作用户
        int userId = LoginHelper.getLoginUser().getEmployeeid().intValue();
        if(add.getEmployeeID() == null){
            add.setEmployeeID(userId);
        }
        if(add.getManagerid()==null){
            add.setManagerid(userId);
        }
        // 录入人默认当前操作人员
        add.setEmpid(userId);
        // 部门ID默认当前操作人员部门ID
        VEmpService vEmpService = SpringUtils.getBean(VEmpService.class);
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, userId);

        VEmp emp = vEmpService.getOne(vEmpLambdaQueryWrapper, false);
        add.setDeptID(emp.getDeptid());
         baseMapper.insert(add);
        return cst04;
    }

    /**
     * 修改境外客户信息
     *
     * @param bo 境外客户信息
     * @return 是否修改成功
     */
    @Override
    public String updateByBo(IeCustomersBo bo) {
        IeCustomers update = MapstructUtils.convert(bo, IeCustomers.class);
        validEntityBeforeSave(update);

        IeCustomers ieCustomers = baseMapper.selectById(update.getCustno());
        // 后端限制不允许修改 录入人和录入时间,默认取原来的值
        update.setEmpid(ieCustomers.getEmpid());
        update.setIssuedate(ieCustomers.getIssuedate());
        baseMapper.updateById(update);
        return update.getCustno();
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeCustomers entity) {
        //TODO 做一些数据校验,如唯一约束
        if (entity == null) {
            throw new IllegalArgumentException("参数不能为空");
        }


    }

    /**
     * 校验并批量删除境外客户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeCustomersBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeCustomersBo> IeCustomersBos) {
        List<IeCustomers> IeCustomerss = BeanUtil.copyToList(IeCustomersBos, IeCustomers.class);
        return baseMapper.saveBatchCom(IeCustomerss);
    }

    @Override
    public IeInvcontactinfoVo getInfoByAbbreviation(IeCustomersBo bo) {
//        LambdaQueryWrapper<IeCustomers> lqw = buildQueryWrapper(bo);
        return CommTools.clearStrBlankone(baseMapper.queryLastinfo(bo.getAbbreviation()));
    }

    @Override
    public Boolean checkCompanyName(String companyName) {
        LambdaQueryWrapper<IeCustomers> lqw = new LambdaQueryWrapper<>();
        lqw.eq(IeCustomers::getConamee, companyName);
        return baseMapper.selectCount(lqw) > 0;
    }

}
