package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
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
import org.dromara.system.domain.VIeInvoices;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeLcdocBo;
import org.dromara.system.domain.vo.IeLcdocVo;
import org.dromara.system.domain.IeLcdoc;
import org.dromara.system.mapper.IeLcdocMapper;
import org.dromara.system.service.IIeLcdocService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 出口信用证Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-08
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeLcdocServiceImpl extends ServiceImpl<IeLcdocMapper, IeLcdoc> implements IIeLcdocService {

    private final IeLcdocMapper baseMapper;

    /**
     * 查询出口信用证
     *
     * @param CreditNo 主键
     * @return 出口信用证
     */
    @Override
    public IeLcdocVo queryById(String CreditNo){
        IeLcdocBo bo = new IeLcdocBo();
        bo.setCreditNo(CreditNo);
        LambdaQueryWrapper<IeLcdoc> lqw = buildQueryWrapper(bo);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);
        Page<IeLcdocVo> ieLcdocVoPage = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        return ieLcdocVoPage.getRecords().get(0);
    }

    /**
     * 分页查询出口信用证列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口信用证分页列表
     */
    @Override
    public TableDataInfo<IeLcdocVo> queryPageList(IeLcdocBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeLcdoc> lqw = buildQueryWrapper(bo);
        Page<IeLcdocVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        List<IeLcdocVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的出口信用证列表
     *
     * @param bo 查询条件
     * @return 出口信用证列表
     */
    @Override
    public List<IeLcdocVo> queryList(IeLcdocBo bo) {
        LambdaQueryWrapper<IeLcdoc> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeLcdoc> buildQueryWrapper(IeLcdocBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeLcdoc> lqw = Wrappers.lambdaQuery();
        lqw.eq(StrUtil.isNotBlank(bo.getCreditNo()), IeLcdoc::getCreditNo, bo.getCreditNo());
        lqw.eq(StrUtil.isNotBlank(bo.getBillType()), IeLcdoc::getBillType, bo.getBillType());
        lqw.like(StrUtil.isNotBlank(bo.getConamejc()), IeLcdoc::getConamejc, bo.getConamejc());
        lqw.like(StrUtil.isNotBlank(bo.getConamee()), IeLcdoc::getConamee, bo.getConamee());
        lqw.like(StrUtil.isNotBlank(bo.getIssuingBank()), IeLcdoc::getIssuingBank, bo.getIssuingBank());
        lqw.eq(StrUtil.isNotBlank(bo.getCurrencyCode()), IeLcdoc::getCurrencyCode, bo.getCurrencyCode());
        lqw.between(params.get("beginissueDate") != null && params.get("endissueDate") != null,
            IeLcdoc::getIssueDate, params.get("beginissueDate"), StrUtil.format("{} 23:59:59",params.get("endissueDate")));

        lqw.between(params.get("beginexpdate") != null && params.get("endexpdate") != null,
            IeLcdoc::getIssueDate, params.get("beginexpdate"), StrUtil.format("{} 23:59:59",params.get("endexpdate")));

        lqw.between(params.get("beginlastShipDate") != null && params.get("endlastShipDate") != null,
            IeLcdoc::getIssueDate, params.get("beginlastShipDate"), StrUtil.format("{} 23:59:59",params.get("endlastShipDate")));


        lqw.ge(bo.getBeginTotalLCAmount() != null && bo.getBeginTotalLCAmount() != 0, IeLcdoc::getLCAmount, bo.getBeginTotalLCAmount());
        lqw.le(bo.getEndTotalLCAmount() != null && bo.getEndTotalLCAmount() != 0, IeLcdoc::getLCAmount, bo.getEndTotalLCAmount());

        lqw.eq(bo.getLyempid() != null, IeLcdoc::getLyempid, bo.getLyempid());
        lqw.eq(bo.getLydeptno() != null, IeLcdoc::getLydeptno, bo.getLydeptno());
        lqw.eq(bo.getEmployeeid()!=null, IeLcdoc::getEmployeeid, bo.getEmployeeid());
        lqw.eq(bo.getEmpId()!=null, IeLcdoc::getEmpId, bo.getEmpId());
        lqw.eq(bo.getStatusFlag()!=null, IeLcdoc::getStatusFlag, bo.getStatusFlag());
        lqw.like(StringUtils.isNotBlank(bo.getPortDes()), IeLcdoc::getPortDes, bo.getPortDes());

        return lqw;
    }

    /**
     * 新增出口信用证
     *
     * @param bo 出口信用证
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeLcdocBo bo) {

        //判断主键字段是否唯一
        long count = this.count(new LambdaQueryWrapper<>(IeLcdoc.class).eq(IeLcdoc::getCreditNo, bo.getCreditNo()));
        if (count > 0){
            throw new ServiceException("信用证号已经存在");
        }

        IeLcdoc add = MapstructUtils.convert(bo, IeLcdoc.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCreditNo(add.getCreditNo());
        }
        return flag;
    }

    /**
     * 修改出口信用证
     *
     * @param bo 出口信用证
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeLcdocBo bo) {
        IeLcdoc update = MapstructUtils.convert(bo, IeLcdoc.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeLcdoc entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除出口信用证信息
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


}
