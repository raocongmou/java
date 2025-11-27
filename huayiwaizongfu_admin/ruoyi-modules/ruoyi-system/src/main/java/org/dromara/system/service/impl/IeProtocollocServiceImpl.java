package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeProtocolloc;
import org.dromara.system.domain.IeProtocolrate;
import org.dromara.system.domain.bo.IeProtocollocBo;
import org.dromara.system.domain.vo.IeProtocollocExcelVo;
import org.dromara.system.domain.vo.IeProtocollocVo;
import org.dromara.system.domain.vo.IeProtocolrateVo;
import org.dromara.system.enums.JsTypeEnum;
import org.dromara.system.mapper.IeProtocollocMapper;
import org.dromara.system.mapper.IeProtocolrateMapper;
import org.dromara.system.service.IIeProtocollocService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 出口协议Service业务层处理
 *
 * @author renke
 * @date 2025-01-25
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeProtocollocServiceImpl extends ServiceImpl<IeProtocollocMapper, IeProtocolloc> implements IIeProtocollocService {

    private final IeProtocollocMapper baseMapper;
    private final IeProtocolrateMapper ieProtocolrateMapper;
    private final CommFuncServiceImpl commFuncServiceImpl;

    /**
     * 查询出口协议
     *
     * @param protocolID 主键
     * @return 出口协议
     */
    @Override
    public IeProtocollocVo queryById(Long protocolID) {
        IeProtocollocVo ieProtocollocVo = baseMapper.queryById(protocolID);
        List<IeProtocollocVo> ieProtocollocVoList = List.of(ieProtocollocVo);
        conversion(ieProtocollocVoList);
        ieProtocollocVo = ieProtocollocVoList.get(0);

        LambdaQueryWrapper<IeProtocolrate> wrapper = new LambdaQueryWrapper<IeProtocolrate>()
            .eq(IeProtocolrate::getProtocolID, ieProtocollocVo.getProtocolID());
        List<IeProtocolrateVo> list = ieProtocolrateMapper.selectVoList(wrapper);
        ieProtocollocVo.setIeProtocolrateVoList(list);
        return ieProtocollocVo;
    }

    /**
     * 分页查询出口协议列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口协议分页列表
     */
    @Override
    public TableDataInfo<IeProtocollocVo> queryPageList(IeProtocollocBo bo, PageQuery pageQuery, boolean flag) {
        LambdaQueryWrapper<IeProtocolloc> lqw = buildQueryWrapper(bo);
        Page<IeProtocollocVo> result;
        if (flag) {
            result = baseMapper.selectPageVo(pageQuery.build(), lqw);
        } else {
            result = baseMapper.selectPageVoS(pageQuery.build(), lqw, bo.getJobDutyId());
        }

        List<IeProtocollocVo> listre = result.getRecords();

        if (CollectionUtils.isEmpty(listre)) {
            return TableDataInfo.build(result);
        }

        conversion(listre);

        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        TableDataInfo<IeProtocollocVo> ieProtocollocVoTableDataInfo = TableDataInfo.build(listre);
        ieProtocollocVoTableDataInfo.setTotal(result.getTotal());
        return ieProtocollocVoTableDataInfo;
    }

    /**
     * 响应数据转换
     */
    private void conversion(List<IeProtocollocVo> listre) {
        listre.forEach(item -> {
            if (ObjectUtils.isNotEmpty(item.getMinagentfee())) {
                item.setMinagentfee(item.getMinagentfee().setScale(2, RoundingMode.HALF_UP));
            }
            if (ObjectUtils.isNotEmpty(item.getCommrate())) {
                item.setCommrate(item.getCommrate().stripTrailingZeros());
            }
            if (ObjectUtils.isNotEmpty(item.getFeerate())) {
                item.setFeerate(item.getFeerate().stripTrailingZeros());
            }
            if (ObjectUtils.isNotEmpty(item.getJzrate())) {
                item.setJzrate(item.getJzrate().stripTrailingZeros());
            }
        });
    }

    /**
     * 查询符合条件的出口协议列表
     *
     * @param bo 查询条件
     * @return 出口协议列表
     */
    @Override
    public List<IeProtocollocExcelVo> queryList(IeProtocollocBo bo) {
        LambdaQueryWrapper<IeProtocolloc> lqw = buildQueryWrapper(bo);
        List<IeProtocollocVo> listre = baseMapper.selectExcelList(lqw);

        conversion(listre);
        CommTools.clearStrBlank(listre);

        List<IeProtocollocExcelVo> ieProtocollocExcelVoList = new ArrayList<>();
        listre.forEach(item -> {
            IeProtocollocExcelVo bean = BeanUtil.toBean(item, IeProtocollocExcelVo.class);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
            if (ObjectUtils.isNotEmpty(item.getInputdate())) {
                bean.setInputDateStr(simpleDateFormat.format(item.getInputdate()));
            }
            if (ObjectUtils.isNotEmpty(item.getBegindate())) {
                bean.setBegindateStr(simpleDateFormat.format(item.getBegindate()));
            }
            if (ObjectUtils.isNotEmpty(item.getEnddate())) {
                bean.setEnddateStr(simpleDateFormat.format(item.getEnddate()));
            }
            if (ObjectUtils.isNotEmpty(item.getJstype())) {
                bean.setJstype(JsTypeEnum.getInfoByCode(item.getJstype()));
            }

            List<IeProtocolrateVo> list = item.getIeProtocolrateVoList();
            list.forEach(vo -> {
                IeProtocollocExcelVo newBean = BeanUtil.toBean(bean, IeProtocollocExcelVo.class);
                BeanUtil.copyProperties(vo, newBean);
                ieProtocollocExcelVoList.add(newBean);
            });
        });

        return ieProtocollocExcelVoList;
    }

    private LambdaQueryWrapper<IeProtocolloc> buildQueryWrapper(IeProtocollocBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeProtocolloc> lqw = Wrappers.lambdaQuery();

        if (Objects.nonNull(bo.getEmployeeID())) {
            lqw.apply("p.EmployeeID = {0}", bo.getEmployeeID());
        }
        lqw.between(ObjectUtils.isNotEmpty(bo.getBeginTotalyeamount()) && ObjectUtils.isNotEmpty(bo.getBeginTotalyeamount()),
            IeProtocolloc::getYeamount, bo.getBeginTotalyeamount(), bo.getEndTotalyeamount());
        lqw.between(ObjectUtils.isNotEmpty(bo.getBeginTotalsxfrate()) && ObjectUtils.isNotEmpty(bo.getEndTotalsxfrate()),
            IeProtocolloc::getSxfrate, bo.getBeginTotalsxfrate(), bo.getEndTotalsxfrate());
        lqw.between(ObjectUtils.isNotEmpty(bo.getBeginTotaljzrate()) && ObjectUtils.isNotEmpty(bo.getEndTotaljzrate()),
            IeProtocolloc::getJzrate, bo.getBeginTotaljzrate(), bo.getEndTotaljzrate());
        lqw.between(ObjectUtils.isNotEmpty(bo.getBeginTotalminagentfee()) && ObjectUtils.isNotEmpty(bo.getEndTotalminagentfee()),
            IeProtocolloc::getMinagentfee, bo.getBeginTotalminagentfee(), bo.getEndTotalminagentfee());
        lqw.between(ObjectUtils.isNotEmpty(bo.getBeginTotalcommrate()) && ObjectUtils.isNotEmpty(bo.getEndTotalcommrate()),
            IeProtocolloc::getCommrate, bo.getBeginTotalcommrate(), bo.getEndTotalcommrate());
        lqw.between(ObjectUtils.isNotEmpty(bo.getBeginTotalfeerate()) && ObjectUtils.isNotEmpty(bo.getEndTotalfeerate()),
            IeProtocolloc::getFeerate, bo.getBeginTotalfeerate(), bo.getEndTotalfeerate());
        lqw.ge(ObjectUtils.isNotEmpty(params.get("begindata")), IeProtocolloc::getBegindate, params.get("begindata"));
        lqw.le(ObjectUtils.isNotEmpty(params.get("enddata")), IeProtocolloc::getEnddate, params.get("enddata"));
        lqw.ge(ObjectUtils.isNotEmpty(params.get("beginInputdate")), IeProtocolloc::getInputdate, params.get("beginInputdate"));
        lqw.le(ObjectUtils.isNotEmpty(params.get("endInputdate")), IeProtocolloc::getInputdate, params.get("endInputdate"));
        lqw.eq(ObjectUtils.isNotEmpty(bo.getEmpID()), IeProtocolloc::getEmpID, bo.getEmpID());
        lqw.eq(StringUtils.isNotBlank(bo.getProtocolNo()), IeProtocolloc::getProtocolNo, bo.getProtocolNo());
        lqw.like(StringUtils.isNotBlank(bo.getProtocolText()), IeProtocolloc::getProtocolText, bo.getProtocolText());
        lqw.eq(StringUtils.isNotBlank(bo.getRefNo()), IeProtocolloc::getRefNo, bo.getRefNo());
        lqw.eq(StringUtils.isNotBlank(bo.getJstype()), IeProtocolloc::getJstype, bo.getJstype());
        lqw.eq(bo.getSxfrate() != null, IeProtocolloc::getSxfrate, bo.getSxfrate());
        lqw.eq(bo.getYeamount() != null, IeProtocolloc::getYeamount, bo.getYeamount());
        lqw.eq(StringUtils.isNotBlank(bo.getConamejc()), IeProtocolloc::getConamejc, bo.getConamejc());
        lqw.eq(bo.getJzrate() != null, IeProtocolloc::getJzrate, bo.getJzrate());
        lqw.eq(bo.getMinagentfee() != null, IeProtocolloc::getMinagentfee, bo.getMinagentfee());
        lqw.eq(bo.getCommrate() != null, IeProtocolloc::getCommrate, bo.getCommrate());
        lqw.eq(bo.getFeerate() != null, IeProtocolloc::getFeerate, bo.getFeerate());
        if (Objects.nonNull(bo.getDeptID())) {
            lqw.apply("p.DeptID = {0}", bo.getDeptID());
        }

        return lqw;
    }

    /**
     * 新增出口协议
     *
     * @param param 出口协议
     * @return 是否新增成功
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long insertByBo(JSONObject param) {
        JSONObject ieProtocolloc = param.getJSONObject("IeProtocolloc");
        IeProtocolloc add = BeanUtil.toBean(ieProtocolloc, IeProtocolloc.class);

        validEntityBeforeSave(add, false);

        Object docno = commFuncServiceImpl.getNextObjno("PM31", "");
        if (ObjectUtils.isNotEmpty(docno)) {
            add.setProtocolNo(docno.toString());
        }

        add.setProtocaltype("PM31");
        baseMapper.add(add);

        if (ObjectUtils.isNotEmpty(param.getJSONObject("IeProtocolRate"))){
            List<IeProtocolrate> ieProtocolrateList = BeanUtil.copyToList(param.getJSONObject("IeProtocolRate").getJSONArray("insertRecords"), IeProtocolrate.class);
            if (CollectionUtils.isNotEmpty(ieProtocolrateList)) {
                ieProtocolrateList.forEach(ieProtocolrate -> ieProtocolrate.setProtocolID(add.getProtocolID()));
                ieProtocolrateMapper.saveBatchCom(ieProtocolrateList);
            }
        }



        return add.getProtocolID();
    }

    /**
     * 修改出口协议
     *
     * @param param 出口协议
     * @return 是否修改成功
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean updateByBo(JSONObject param) {
        JSONObject ieProtocolloc = param.getJSONObject("IeProtocolloc");
        IeProtocolloc update = BeanUtil.toBean(ieProtocolloc, IeProtocolloc.class);
        validEntityBeforeSave(update, true);
        Boolean flag = baseMapper.updateById(update) > 0;

        if (ObjectUtil.isNotEmpty(param.getJSONObject("IeProtocolRate"))){
            List<IeProtocolrate> insertRecords = BeanUtil.copyToList(param.getJSONObject("IeProtocolRate").getJSONArray("insertRecords"), IeProtocolrate.class);
            if (CollectionUtils.isNotEmpty(insertRecords)) {
                insertRecords.forEach(ieProtocolrate -> ieProtocolrate.setProtocolID(update.getProtocolID()));
                ieProtocolrateMapper.saveBatchCom(insertRecords);
            }

            List<IeProtocolrate> updateRecords = BeanUtil.copyToList(param.getJSONObject("IeProtocolRate").getJSONArray("updateRecords"), IeProtocolrate.class);
            if (CollectionUtils.isNotEmpty(updateRecords)) {
                ieProtocolrateMapper.updateById(updateRecords);
            }

            List<Long> ids = BeanUtil.copyToList(param.getJSONObject("IeProtocolRate").getJSONArray("removeRecords"), Long.class);
            if (CollectionUtils.isNotEmpty(ids)) {
                ieProtocolrateMapper.deleteByIds(ids);
            }
        }


        return flag;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeProtocolloc entity, Boolean flag) {
        //TODO 做一些数据校验,如唯一约束
        if (entity.getEnddate().before(entity.getBegindate())) {
            throw new ServiceException("委托结束日期不能早于委托开始日期");
        }

        List<IeProtocolloc> list = this.lambdaQuery()
            .eq(IeProtocolloc::getEmployeeID, entity.getEmployeeID())
            .eq(IeProtocolloc::getConamejc, entity.getConamejc()).list();

        if (CollectionUtils.isNotEmpty(list)) {
            // 修改过滤掉当前修改的数据
            if (flag) {
                list = list.stream()
                    .filter(item -> !item.getProtocolID().equals(entity.getProtocolID()))
                    .toList();
            }

            list.forEach(item -> {
                if (item.getBegindate().before(entity.getEnddate()) && item.getEnddate().after(entity.getBegindate())) {
                    throw new ServiceException("当前业务员在该委托时间内已被委托");
                }
            });
        }

//        if ("R".equals(entity.getJstype()) || "K".equals(entity.getJstype())) {
//            if (ObjectUtils.isNotEmpty(entity.getCommrate()) && ObjectUtils.isNotEmpty(entity.getFeerate())) {
//                throw new BaseException("结算方式为" + JsTypeEnum.getInfoByCode(entity.getJstype()) + "时，佣金率、实收费率只能存在一项，请处理！");
//            }
//        }
    }

    /**
     * 校验并批量删除出口协议信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        baseMapper.deleteByIds(ids);

        LambdaQueryWrapper<IeProtocolrate> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(IeProtocolrate::getProtocolID, ids);
        ieProtocolrateMapper.delete(wrapper);

        return true;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeProtocollocBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeProtocollocBo> IeProtocollocBos) {
        List<IeProtocolloc> IeProtocollocs = BeanUtil.copyToList(IeProtocollocBos, IeProtocolloc.class);
        return baseMapper.saveBatchCom(IeProtocollocs);
    }
}
