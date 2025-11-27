package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IePolicyRegForms;
import org.dromara.system.domain.bo.IePolicyRegFormsBo;
import org.dromara.system.domain.vo.IePolicyRegFormsVo;
import org.dromara.system.mapper.IePolicyRegFormsMapper;
import org.dromara.system.service.IIePolicyRegFormsService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 保单登记Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-26
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IePolicyRegFormsServiceImpl extends ServiceImpl<IePolicyRegFormsMapper, IePolicyRegForms> implements IIePolicyRegFormsService {

    private final IePolicyRegFormsMapper baseMapper;


    @Autowired
    private final CommFuncServiceImpl commFuncService;

    /**
     * 查询保单登记
     *
     * @param pkid 主键
     * @return 保单登记
     */
    @Override
    public IePolicyRegFormsVo queryById(Long pkid){
        return baseMapper.queryById(pkid);
    }

    /**
     * 分页查询保单登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保单登记分页列表
     */
    @Override
    public TableDataInfo<IePolicyRegFormsVo> queryPageList(IePolicyRegFormsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePolicyRegForms> lqw = buildQueryWrapper(bo);
        Page<IePolicyRegFormsVo> result = baseMapper.selectPageVo(pageQuery.build(), lqw);
        List<IePolicyRegFormsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的保单登记列表
     *
     * @param bo 查询条件
     * @return 保单登记列表
     */
    @Override
    public List<IePolicyRegFormsVo> queryList(IePolicyRegFormsBo bo) {
        LambdaQueryWrapper<IePolicyRegForms> lqw = buildQueryWrapper(bo);
        List<IePolicyRegFormsVo> list = baseMapper.selectExcelList(lqw);

        list.forEach(item -> {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
            if (ObjectUtils.isNotEmpty(item.getFeedate())) {
                item.setFeeDateStr(simpleDateFormat.format(item.getFeedate()));
            }
            if (ObjectUtils.isNotEmpty(item.getDocdate())) {
                item.setDocDateStr(simpleDateFormat.format(item.getDocdate()));
            }
        });

        return list;
    }

    private LambdaQueryWrapper<IePolicyRegForms> buildQueryWrapper(IePolicyRegFormsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePolicyRegForms> lqw = Wrappers.lambdaQuery();

        lqw.eq(bo.getPkid() != null, IePolicyRegForms::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getDocno()), IePolicyRegForms::getDocno, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), IePolicyRegForms::getCustno, bo.getCustno());
        lqw.like(StringUtils.isNotBlank(bo.getCustname()), IePolicyRegForms::getCustname, bo.getCustname());
        lqw.eq(StringUtils.isNotBlank(bo.getPoinvno()), IePolicyRegForms::getPoinvno, bo.getPoinvno());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IePolicyRegForms::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getPono()), IePolicyRegForms::getPono, bo.getPono());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), IePolicyRegForms::getCurrencycode, bo.getCurrencycode());
        lqw.eq(ObjectUtils.isNotEmpty(bo.getEmpid()), IePolicyRegForms::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IePolicyRegForms::getRemark, bo.getRemark());

        if (ObjectUtils.isNotEmpty(bo.getEndamount1()) && ObjectUtils.isNotEmpty(bo.getBeginamount1())) {
            lqw.between(IePolicyRegForms::getAmount1, bo.getBeginamount1(), bo.getEndamount1());
        }

        if (ObjectUtils.isNotEmpty(bo.getEndamount2()) && ObjectUtils.isNotEmpty(bo.getBeginamount2())) {
            lqw.between(IePolicyRegForms::getAmount2, bo.getBeginamount2(), bo.getEndamount2());
        }

        if (ObjectUtils.isNotEmpty(params.get("beginFeedate")) && ObjectUtils.isNotEmpty(params.get("endFeedate"))) {
            lqw.between(IePolicyRegForms::getFeedate, params.get("beginFeedate"), params.get("endFeedate"));
        }

        if (ObjectUtils.isNotEmpty(params.get("beginDocdate")) && ObjectUtils.isNotEmpty(params.get("endDocdate"))) {
            lqw.between(IePolicyRegForms::getDocdate, params.get("beginDocdate"), params.get("endDocdate"));
        }

        return lqw;
    }

    /**
     * 新增保单登记
     *
     * @param bo 保单登记
     * @return 是否新增成功
     */
    @Override
    public Long insertByBo(IePolicyRegFormsBo bo) throws UnsupportedEncodingException {
        IePolicyRegForms add = MapstructUtils.convert(bo, IePolicyRegForms.class);
        validEntityBeforeSave(add);
        Object nextObjno = commFuncService.getNextObjno("SU09", "");
        add.setDocno(nextObjno.toString());

        if (ObjectUtils.isNotEmpty(bo.getRemark())) {
            if (bo.getRemark().getBytes("GBK").length > 255) {
                throw new BaseException("备注长度不能超过255个字符");
            }
        }

        baseMapper.insert(add);
        return add.getPkid();
    }

    /**
     * 修改保单登记
     *
     * @param bo 保单登记
     * @return 是否修改成功
     */
    @Override
    public Long updateByBo(IePolicyRegFormsBo bo) {
        IePolicyRegForms update = MapstructUtils.convert(bo, IePolicyRegForms.class);
        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        return update.getPkid();
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePolicyRegForms entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除保单登记信息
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
     * @param IePolicyRegFormsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IePolicyRegFormsBo> IePolicyRegFormsBos) {
        List<IePolicyRegForms> IePolicyRegFormss = BeanUtil.copyToList(IePolicyRegFormsBos, IePolicyRegForms.class);
        return baseMapper.saveBatchCom(IePolicyRegFormss);
    }
}
