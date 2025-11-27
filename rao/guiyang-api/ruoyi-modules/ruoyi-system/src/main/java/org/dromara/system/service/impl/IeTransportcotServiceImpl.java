package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.base.Preconditions;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeBanks;
import org.dromara.system.domain.IeTable3x;
import org.dromara.system.domain.IeTransportcot;
import org.dromara.system.domain.bo.IeBanksBo;
import org.dromara.system.domain.bo.IeInvoices1Bo;
import org.dromara.system.domain.bo.IePaymentsBo;
import org.dromara.system.domain.bo.IeTransportcotBo;
import org.dromara.system.domain.condition.BaseValueCondition;
import org.dromara.system.domain.vo.IeBanksVo;
import org.dromara.system.domain.vo.IeInvoices1Vo;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.domain.vo.IeTransportcotVo;
import org.dromara.system.enums.IeTransportcotItemEnum;
import org.dromara.system.mapper.IeBanksMapper;
import org.dromara.system.mapper.IeTable3xMapper;
import org.dromara.system.mapper.IeTransportcotMapper;
import org.dromara.system.service.IIeInvoices1Service;
import org.dromara.system.service.IIePaymentsService;
import org.dromara.system.service.IIeTransportcotService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 运输公司资料Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-27
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeTransportcotServiceImpl extends ServiceImpl<IeTransportcotMapper, IeTransportcot> implements IIeTransportcotService {

    private final IeTransportcotMapper baseMapper;


    @Autowired
    private final CommFuncServiceImpl commFuncService;


    private final IeBanksMapper ieBanksMapper;


    @Autowired
    private IIePaymentsService iePaymentsService;


    @Autowired
    private final IIeInvoices1Service ieInvoices1Service;

    private final IeTable3xMapper ieTable3xMapper;

    private final String WHERESQL="SELECT eid FROM ( " +
        "  SELECT distinct (eid) FROM ie_vendors_qxb_item_log WHERE readflag = 0 AND eid IS NOT NULL " +
        "  UNION " +
        "  SELECT distinct (eid) FROM ie_vendors_qxb_log WHERE readflag = 0 AND eid IS NOT NULL " +
        ") unread_tbl";


    /**
     * 查询运输公司
     *
     * @param TransCoNo 主键
     * @return 运输公司
     */
    @Override
    public IeTransportcotVo queryById(String TransCoNo) {
        IeTransportcotVo ieTransportcotVo = baseMapper.selectVoById(TransCoNo);
        LambdaQueryWrapper<IeBanks> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeBanks::getCustNo, ieTransportcotVo.getTransCoNo());
        List<IeBanksVo> ieBanksVos = ieBanksMapper.selectVoList(lqw);
        ieTransportcotVo.setAccountNoList(ieBanksVos);
        CommTools.clearStrBlankone(ieTransportcotVo);
        return ieTransportcotVo;
    }

    /**
     * 分页查询运输公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 运输公司分页列表
     */
    @Override
    public TableDataInfo<IeTransportcotVo> queryPageList(IeTransportcotBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeTransportcot> lqw = buildQueryWrapper(bo);
        // 添加已读状态筛选逻辑
        if (bo.getReadStatus()!= null) {
            if (bo.getReadStatus() == 0) { // 筛选有未读变更的公司
                lqw.inSql(IeTransportcot::getEid,WHERESQL
                    );
            } else if (bo.getReadStatus() == 1) { // 筛选全部已读的公司
                lqw.notInSql(IeTransportcot::getEid,
                    WHERESQL);
            }
        }
        Page<IeTransportcotVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        LambdaQueryWrapper<IeTable3x> table3xLqw = Wrappers.lambdaQuery();
        List<IeTable3x> table3xList = ieTable3xMapper.selectList(table3xLqw);
        CommTools.clearStrBlank(table3xList);
        Map<String, List<IeTable3x>> tableMap = table3xList.stream().collect(Collectors.groupingBy(IeTable3x::getRefObj, Collectors.toList()));
        List<IeTransportcotVo> listre = result.getRecords();
        CommTools.clearStrBlank(listre);
        listre.forEach(ieTransportcotVo -> {
            ieTransportcotVo.setTransCoType(getRefValue(tableMap, "TransCoType", ieTransportcotVo.getTransCoType()));
            ieTransportcotVo.setShipVia(getRefValue(tableMap, "ShipVia", ieTransportcotVo.getShipVia()));
        });
        return TableDataInfo.build(result);
    }


    public String getRefValue(Map<String, List<IeTable3x>> tableMap, String refObj, String refvalueE){
        List<IeTable3x> ieTable3xes = tableMap.get(refObj);
        if(CollectionUtils.isNotEmpty(ieTable3xes)){
            Map<String, String> collect = ieTable3xes.stream().collect(Collectors.toMap(IeTable3x::getRefvalueE, IeTable3x::getRefValue));
            return collect.get(refvalueE);
        }
        return "";
    }

    /**
     * 查询符合条件的运输公司列表
     *
     * @param bo 查询条件
     * @return 运输公司列表
     */
    @Override
    public List<IeTransportcotVo> queryList(IeTransportcotBo bo) {
        LambdaQueryWrapper<IeTransportcot> lqw = buildQueryWrapper(bo);
        List<IeTransportcotVo> ieTransportcotVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(ieTransportcotVos);
        return ieTransportcotVos;
    }

    private LambdaQueryWrapper<IeTransportcot> buildQueryWrapper(IeTransportcotBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeTransportcot> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getTransCoNo()), IeTransportcot::getTransCoNo, bo.getTransCoNo());
        lqw.like(StringUtils.isNotBlank(bo.getCoNameE()), IeTransportcot::getCoNameE, bo.getCoNameE());
        lqw.like(StringUtils.isNotBlank(bo.getCoNameC()), IeTransportcot::getCoNameC, bo.getCoNameC());
        lqw.like(StringUtils.isNotBlank(bo.getCoAddrE()), IeTransportcot::getCoAddrE, bo.getCoAddrE());
        lqw.like(StringUtils.isNotBlank(bo.getCoAddrC()), IeTransportcot::getCoAddrC, bo.getCoAddrC());
        lqw.like(StringUtils.isNotBlank(bo.getCityE()), IeTransportcot::getCityE, bo.getCityE());
        lqw.like(StringUtils.isNotBlank(bo.getCityC()), IeTransportcot::getCityC, bo.getCityC());
        lqw.like(StringUtils.isNotBlank(bo.getStateE()), IeTransportcot::getStateE, bo.getStateE());
        lqw.like(StringUtils.isNotBlank(bo.getStateC()), IeTransportcot::getStateC, bo.getStateC());
        lqw.like(StringUtils.isNotBlank(bo.getCountryE()), IeTransportcot::getCountryE, bo.getCountryE());
        lqw.like(StringUtils.isNotBlank(bo.getCountryC()), IeTransportcot::getCountryC, bo.getCountryC());
        lqw.like(StringUtils.isNotBlank(bo.getPhone()), IeTransportcot::getPhone, bo.getPhone());
        lqw.like(StringUtils.isNotBlank(bo.getFax()), IeTransportcot::getFax, bo.getFax());
        lqw.like(StringUtils.isNotBlank(bo.getEmail()), IeTransportcot::getEmail, bo.getEmail());
        lqw.like(StringUtils.isNotBlank(bo.getWWW()), IeTransportcot::getWWW, bo.getWWW());
        lqw.like(StringUtils.isNotBlank(bo.getZipCode()), IeTransportcot::getZipCode, bo.getZipCode());
        lqw.like(StringUtils.isNotBlank(bo.getContact()), IeTransportcot::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getTransCoType()), IeTransportcot::getTransCoType, bo.getTransCoType());
        lqw.eq(StringUtils.isNotBlank(bo.getShipVia()), IeTransportcot::getShipVia, bo.getShipVia());
        lqw.eq(StringUtils.isNotBlank(bo.getWeightUOM()), IeTransportcot::getWeightUOM, bo.getWeightUOM());
        lqw.eq(StringUtils.isNotBlank(bo.getVolumeUOM()), IeTransportcot::getVolumeUOM, bo.getVolumeUOM());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IeTransportcot::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getControl2()), IeTransportcot::getControl2, bo.getControl2());
        lqw.like(StringUtils.isNotBlank(bo.getComshortening()), IeTransportcot::getComshortening, bo.getComshortening());
        lqw.like(StringUtils.isNotBlank(bo.getBankName()), IeTransportcot::getBankName, bo.getBankName());
        lqw.eq(StringUtils.isNotBlank(bo.getAccountNo()), IeTransportcot::getAccountNo, bo.getAccountNo());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), IeTransportcot::getTaxno, bo.getTaxno());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnbank()), IeTransportcot::getOwnbank, bo.getOwnbank());
        lqw.eq(bo.getFlag1() != null, IeTransportcot::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, IeTransportcot::getFlag2, bo.getFlag2());
        return lqw;
    }

    /**
     * 新增运输公司
     *
     * @param bo 运输公司
     * @return 是否新增成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public String insertByBo(IeTransportcotBo bo) {
        IeTransportcot add = MapstructUtils.convert(bo, IeTransportcot.class);
        Object nextObjno = commFuncService.getNextObjno("TR01", "");
        add.setTransCoNo(nextObjno.toString());
        List<IeBanksBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(accountNoList, IeBanks.class);
            convert.forEach(item -> {
                item.setCustNo(add.getTransCoNo());
                Long nextObjid = (Long) commFuncService.getNextObjid("IE_BANKS_ID");
                item.setBandNo(nextObjid);
                item.setItem1(IeTransportcotItemEnum.TRANSPORTCOT_ITEM.getCode());
            });
            add.setAccountNo(convert.get(0).getAccountNo());
            ieBanksMapper.saveBatchCom(convert);
        }
        validEntityBeforeSave(add);
        baseMapper.insert(add);
        bo.setTransCoNo(add.getTransCoNo());
        return add.getTransCoNo();
    }

    /**
     * 修改运输公司
     *
     * @param bo 运输公司
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public Map<String, Object> updateByBo(IeTransportcotBo bo) {
        Map<String, Object> map = new HashMap<>();
        IeTransportcot update = MapstructUtils.convert(bo, IeTransportcot.class);
        List<IeBanksBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(accountNoList, IeBanks.class);
            convert.forEach(item -> {
                item.setCustNo(update.getTransCoNo());
                Long nextObjid = (Long) commFuncService.getNextObjid("IE_BANKS_ID");
                item.setBandNo(nextObjid);
                item.setItem1(IeTransportcotItemEnum.TRANSPORTCOT_ITEM.getCode());
            });
            ieBanksMapper.saveBatchCom(convert);
        }
        List<IeBanksBo> updateAccountNoList = bo.getUpdateAccountNoList();
        if (CollectionUtils.isNotEmpty(updateAccountNoList)) {
            List<IeBanks> convert = MapstructUtils.convert(updateAccountNoList, IeBanks.class);
            ieBanksMapper.updateBatchById(convert);
        }
        List<String> deleteAccountNoList = bo.getDeleteAccountNoList();
        if (CollectionUtils.isNotEmpty(deleteAccountNoList)) {
            ieBanksMapper.deleteBatchIds(deleteAccountNoList);
        }
        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        map.put("transCoNo", update.getTransCoNo());
        map.put("eid", update.getEid());
        return map;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeTransportcot entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除运输公司信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
            ids.forEach(id -> {
                IePaymentsBo iePaymentsBo = new IePaymentsBo();
                iePaymentsBo.setCompanyNo(id);
                iePaymentsBo.setCotype("T");
                List<IePaymentsVo> iePaymentsVos = iePaymentsService.queryList(iePaymentsBo);
                if(CollectionUtils.isNotEmpty(iePaymentsVos)){
                    Preconditions.checkNotNull(false, "该运输公司号：" + id + "已被付款单:" + iePaymentsVos.get(0).getPayNo() + "使用，不能删除");
                }
                IeInvoices1Bo ieInvoices1Bo = new IeInvoices1Bo();
                ieInvoices1Bo.setTransCoNo(id);
                List<IeInvoices1Vo> ieInvoices1Vos = ieInvoices1Service.queryList(ieInvoices1Bo);
                if(CollectionUtils.isNotEmpty(ieInvoices1Vos)){
                    Preconditions.checkNotNull(false, "该运输公司号：" + id + "已被出口单证：" + ieInvoices1Vos.get(0).getInvoiceNo() + "使用，不能删除");
                }
            });
        }
        return baseMapper.deleteByIds(ids)>0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeTransportcotBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeTransportcotBo> IeTransportcotBos) {
        List<IeTransportcot> IeTransportcots = BeanUtil.copyToList(IeTransportcotBos, IeTransportcot.class);
        return baseMapper.saveBatchCom(IeTransportcots);
    }

    public Page<IeTransportcot> selectPageForPay(BaseValueCondition baseValueCondition) {
        Page<IeTransportcot> page = new Page<>(baseValueCondition.getPageNum(), baseValueCondition.getPageSize());
        QueryWrapper<IeTransportcot> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(baseValueCondition.getValue())) {
            queryWrapper.like("TransCoNo", baseValueCondition.getValue())
                .or().like("CoNameC", baseValueCondition.getValue());
        }
        return page(page, queryWrapper);
    }

    public IeTransportcot selectByNameNo(String companyNo, String rcvCoName) {
        QueryWrapper<IeTransportcot> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("TransCoNo", companyNo).eq("CoNameC", rcvCoName);
        return getOne(queryWrapper);
    }
}
