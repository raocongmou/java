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
import org.dromara.system.domain.IeCertOriginRegForms;
import org.dromara.system.domain.bo.IeCertOriginRegFormsBo;
import org.dromara.system.domain.vo.IeCertOriginRegFormsVo;
import org.dromara.system.mapper.IeCertOriginRegFormsMapper;
import org.dromara.system.service.IIeCertOriginRegFormsService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 产地登记Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-26
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeCertOriginRegFormsServiceImpl extends ServiceImpl<IeCertOriginRegFormsMapper, IeCertOriginRegForms> implements IIeCertOriginRegFormsService {

    private final IeCertOriginRegFormsMapper baseMapper;

    @Autowired
    private final CommFuncServiceImpl commFuncService;

    /**
     * 查询产地登记
     *
     * @param pkid 主键
     * @return 产地登记
     */
    @Override
    public IeCertOriginRegFormsVo queryById(Long pkid){
        return baseMapper.queryById(pkid);
    }

    /**
     * 分页查询产地登记列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 产地登记分页列表
     */
    @Override
    public TableDataInfo<IeCertOriginRegFormsVo> queryPageList(IeCertOriginRegFormsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeCertOriginRegForms> lqw = buildQueryWrapper(bo);
        Page<IeCertOriginRegFormsVo> result = baseMapper.selectPageVo(pageQuery.build(), lqw);
        List<IeCertOriginRegFormsVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的产地登记列表
     *
     * @param bo 查询条件
     * @return 产地登记列表
     */
    @Override
    public List<IeCertOriginRegFormsVo> queryList(IeCertOriginRegFormsBo bo) {
        LambdaQueryWrapper<IeCertOriginRegForms> lqw = buildQueryWrapper(bo);
        List<IeCertOriginRegFormsVo> list = baseMapper.selectExcelList(lqw);

        list.forEach(item -> {
            SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd");
            if (ObjectUtils.isNotEmpty(item.getSigndate())) {
                item.setSignDateStr(format.format(item.getSigndate()));
            }
        });

        return list;
    }

    private LambdaQueryWrapper<IeCertOriginRegForms> buildQueryWrapper(IeCertOriginRegFormsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeCertOriginRegForms> lqw = Wrappers.lambdaQuery();

        lqw.eq(bo.getPkid() != null, IeCertOriginRegForms::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getDocno()), IeCertOriginRegForms::getDocno, bo.getDocno());
        lqw.eq(StringUtils.isNotBlank(bo.getCertorino()), IeCertOriginRegForms::getCertorino, bo.getCertorino());
        lqw.eq(StringUtils.isNotBlank(bo.getCertno()), IeCertOriginRegForms::getCertno, bo.getCertno());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IeCertOriginRegForms::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), IeCertOriginRegForms::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeCertOriginRegForms::getRemark, bo.getRemark());
        lqw.eq(ObjectUtils.isNotEmpty(bo.getEmployeeid()), IeCertOriginRegForms::getEmployeeid, bo.getEmployeeid());
        lqw.eq(ObjectUtils.isNotEmpty(bo.getEmpid1()), IeCertOriginRegForms::getEmpid1, bo.getEmpid1());
        lqw.eq(ObjectUtils.isNotEmpty(bo.getEmpid()), IeCertOriginRegForms::getEmpid, bo.getEmpid());

        if (ObjectUtils.isNotEmpty(params.get("beginSigndate")) && ObjectUtils.isNotEmpty(params.get("endSigndate"))) {
            lqw.between(IeCertOriginRegForms::getSigndate, params.get("beginSigndate"), params.get("endSigndate"));
        }

        if (ObjectUtils.isNotEmpty(bo.getBeginamount1()) && ObjectUtils.isNotEmpty(bo.getEndamount1())) {
            lqw.between(IeCertOriginRegForms::getAmount1, bo.getBeginamount1(), bo.getEndamount1());
        }

        if (ObjectUtils.isNotEmpty(bo.getBeginamount2()) && ObjectUtils.isNotEmpty(bo.getEndamount2())) {
            lqw.between(IeCertOriginRegForms::getAmount2, bo.getBeginamount2(), bo.getEndamount2());
        }

        return lqw;
    }

    /**
     * 新增产地登记
     *
     * @param bo 产地登记
     * @return 是否新增成功
     */
    @Override
    public Long insertByBo(IeCertOriginRegFormsBo bo) throws UnsupportedEncodingException {
        IeCertOriginRegForms add = MapstructUtils.convert(bo, IeCertOriginRegForms.class);
        validEntityBeforeSave(add);
        Object nextObjno = commFuncService.getNextObjno("SU11", "");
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
     * 修改产地登记
     *
     * @param bo 产地登记
     * @return 是否修改成功
     */
    @Override
    public Long updateByBo(IeCertOriginRegFormsBo bo) {
        IeCertOriginRegForms update = MapstructUtils.convert(bo, IeCertOriginRegForms.class);
        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        return update.getPkid();
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeCertOriginRegForms entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除产地登记信息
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
     * @param IeCertOriginRegFormsBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeCertOriginRegFormsBo> IeCertOriginRegFormsBos) {
        List<IeCertOriginRegForms> IeCertOriginRegFormss = BeanUtil.copyToList(IeCertOriginRegFormsBos, IeCertOriginRegForms.class);
        return baseMapper.saveBatchCom(IeCertOriginRegFormss);
    }
}
