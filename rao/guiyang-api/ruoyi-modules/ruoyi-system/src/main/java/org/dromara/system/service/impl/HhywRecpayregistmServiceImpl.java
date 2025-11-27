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
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.HhywRecpayregists;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.mapper.HhywRecpayregistsMapper;
import org.dromara.system.mapper.IeInvoicesMapper;
import org.dromara.system.service.IAcctExchangerateService;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywRecpayregistmBo;
import org.dromara.system.domain.vo.HhywRecpayregistmVo;
import org.dromara.system.domain.HhywRecpayregistm;
import org.dromara.system.mapper.HhywRecpayregistmMapper;
import org.dromara.system.service.IHhywRecpayregistmService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 收款登记明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-15
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywRecpayregistmServiceImpl extends ServiceImpl<HhywRecpayregistmMapper, HhywRecpayregistm> implements IHhywRecpayregistmService {

    private final HhywRecpayregistmMapper baseMapper;
    private final HhywRecpayregistsMapper mainMapper;
    private final IAcctExchangerateService exchangeRateService;
    private final CommFuncServiceImpl commFuncServiceImpl;
    private final IeInvoicesMapper ieInvoicesMapper;

    /**
     * 查询收款登记明细
     *
     * @param recmid 主键
     * @return 收款登记明细
     */
    @Override
    public HhywRecpayregistmVo queryById(Long recmid){
//
//        return baseMapper.selectVoById(recmid);
        // 1. 先查出这条明细记录，获取它的 rano
        HhywRecpayregistm raw = baseMapper.selectById(recmid);
        if (raw == null || StrUtil.isBlank(raw.getRano())) {
            throw new ServiceException("未找到明细或明细缺少收款编号（rano）");
        }

        // 2. 使用原有方法，通过 rano 查询所有明细 + 主表信息
        List<HhywRecpayregistmVo> details = baseMapper.selectFullDetailsByRanos(List.of(raw.getRano()));
        if (details == null || details.isEmpty()) {
            throw new ServiceException("未找到收款明细信息");
        }

        // 3. 过滤出当前 recmid 对应的那一条
        return details.stream()
            .filter(d -> d.getRecmid() != null && d.getRecmid().equals(recmid))
            .findFirst()
            .orElseThrow(() -> new ServiceException("未找到对应的明细"));

    }

    /**
     * 分页查询收款登记明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 收款登记明细分页列表
     */
    @Override
    public TableDataInfo<HhywRecpayregistmVo> queryPageList(HhywRecpayregistmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywRecpayregistm> lqw = buildQueryWrapper(bo);
        Page<HhywRecpayregistmVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywRecpayregistmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的收款登记明细列表
     *
     * @param bo 查询条件
     * @return 收款登记明细列表
     */
    @Override
    public List<HhywRecpayregistmVo> queryList(HhywRecpayregistmBo bo) {
        LambdaQueryWrapper<HhywRecpayregistm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywRecpayregistm> buildQueryWrapper(HhywRecpayregistmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywRecpayregistm> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getControl()), HhywRecpayregistm::getControl, bo.getControl());
        lqw.eq(StringUtils.isNotBlank(bo.getItemtype()), HhywRecpayregistm::getItemtype, bo.getItemtype());
        lqw.eq(bo.getAmntfeesum() != null, HhywRecpayregistm::getAmntfeesum, bo.getAmntfeesum());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderno()), HhywRecpayregistm::getOrderno, bo.getOrderno());
        lqw.eq(StringUtils.isNotBlank(bo.getWtCode()), HhywRecpayregistm::getWtCode, bo.getWtCode());
        lqw.like(StringUtils.isNotBlank(bo.getWtName()), HhywRecpayregistm::getWtName, bo.getWtName());
        lqw.eq(bo.getEmpid() != null, HhywRecpayregistm::getEmpid, bo.getEmpid());
        lqw.eq(bo.getCondate() != null, HhywRecpayregistm::getCondate, bo.getCondate());
        lqw.eq(bo.getConperson() != null, HhywRecpayregistm::getConperson, bo.getConperson());
        lqw.eq(bo.getRecmid() != null, HhywRecpayregistm::getRecmid, bo.getRecmid());
        lqw.eq(bo.getDocentry() != null, HhywRecpayregistm::getDocentry, bo.getDocentry());
        lqw.eq(StringUtils.isNotBlank(bo.getRano()), HhywRecpayregistm::getRano, bo.getRano());
        lqw.eq(StringUtils.isNotBlank(bo.getObjectno()), HhywRecpayregistm::getObjectno, bo.getObjectno());
        lqw.eq(bo.getOrdersid() != null, HhywRecpayregistm::getOrdersid, bo.getOrdersid());
        lqw.eq(bo.getAmntfeeasum() != null, HhywRecpayregistm::getAmntfeeasum, bo.getAmntfeeasum());
        lqw.eq(StringUtils.isNotBlank(bo.getComment()), HhywRecpayregistm::getComment, bo.getComment());
        lqw.eq(bo.getDeptid() != null, HhywRecpayregistm::getDeptid, bo.getDeptid());
        lqw.eq(bo.getSaleperson() != null, HhywRecpayregistm::getSaleperson, bo.getSaleperson());
        lqw.eq(bo.getFlag1() != null, HhywRecpayregistm::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywRecpayregistm::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, HhywRecpayregistm::getFlag3, bo.getFlag3());
        lqw.eq(StringUtils.isNotBlank(bo.getRefno1()), HhywRecpayregistm::getRefno1, bo.getRefno1());
        lqw.eq(bo.getSysdate() != null, HhywRecpayregistm::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增收款登记明细
     *
     * @param bo 收款登记明细
     * @return 是否新增成功
     */
    @Override
    public HhywRecpayregistmVo insertByBo(HhywRecpayregistmBo bo) {
//        // 1. Bo 转实体
//        HhywRecpayregistm entity = BeanUtil.toBean(bo, HhywRecpayregistm.class);
//
//        // 2. 插入数据库
//        int rows = baseMapper.insert(entity);
//
//        // 3. 插入失败抛出异常
//        if (rows <= 0) {
//            throw new ServiceException("收款明细插入失败");
//        }
//
//        // 4. 插入成功返回 VO
//        return BeanUtil.toBean(entity, HhywRecpayregistmVo.class);
        HhywRecpayregistm add = MapstructUtils.convert(bo, HhywRecpayregistm.class);
        validEntityBeforeSave(add);
        int rows = baseMapper.insert(add);
        if (rows <= 0) {
            throw new ServiceException("收款明细插入失败");
        }
        bo.setRecmid(add.getRecmid());
        return BeanUtil.toBean(add, HhywRecpayregistmVo.class);
    }
    /**
     * 修改收款登记明细
     *
     * @param bo 收款登记明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywRecpayregistmBo bo) {
        HhywRecpayregistm update = MapstructUtils.convert(bo, HhywRecpayregistm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
//        // 1. 校验订单号
//        String orderNo = bo.getOrderno();
//        if (StrUtil.isBlank(orderNo)) {
//            throw new ServiceException("订单号不能为空！");
//        }
//
//        // 2. 查询订单信息
//        LambdaQueryWrapper<IeInvoices> wrapper = Wrappers.lambdaQuery(IeInvoices.class)
//            .eq(IeInvoices::getOrderNo, orderNo)
//            .last("limit 1");
//
//        IeInvoices invoice = ieInvoicesMapper.selectOne(wrapper);
//        if (invoice == null) {
//            throw new ServiceException("未找到对应的订单信息，请检查订单号是否正确！");
//        }
//
//        // 3. 补全字段（红色字段）
//        bo.setOrdersid(invoice.getInvsid());           // 订单主键
//        bo.setWtCode(invoice.getContractNo());         // 进口订单号
//        bo.setWtName(invoice.getCoNameE());            // 委托方名称
//        bo.setDeptid(invoice.getDeptId());             // 部门
//        bo.setSaleperson(invoice.getEmployeeId());     // 业务员
//
//        // 4. 转换实体 + 更新
//        HhywRecpayregistm entity = MapstructUtils.convert(bo, HhywRecpayregistm.class);
//        validEntityBeforeSave(entity);
//        return baseMapper.updateById(entity) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywRecpayregistm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除收款登记明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
//        if(isValid){
//            //TODO 做一些业务上的校验,判断是否需要校验
//        }
//        return baseMapper.deleteByIds(ids) > 0;
        if (Boolean.TRUE.equals(isValid)) {
            // 校验是否有已确认的主表记录，禁止删除
            Long count = mainMapper.selectCount(
                Wrappers.<HhywRecpayregists>lambdaQuery()
                    .in(HhywRecpayregists::getDocentry, ids)
                    .eq(HhywRecpayregists::getComform, "Y")
            );
            if (count != null && count > 0) {
                throw new ServiceException("存在已确认的记录，无法删除");
            }
        }

        // 查出主表记录，提取出 rano 字段，用于删除子表
        List<HhywRecpayregists> mainList = mainMapper.selectBatchIds(ids);
        List<String> ranoList = mainList.stream()
            .map(HhywRecpayregists::getRano)
            .filter(StrUtil::isNotBlank)
            .toList();

        // 删除子表
        if (!ranoList.isEmpty()) {
            baseMapper.delete(
                Wrappers.<HhywRecpayregistm>lambdaQuery()
                    .in(HhywRecpayregistm::getRano, ranoList)
            );
        }

        // 删除主表
        return mainMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public Boolean deleteOnlyChildrenByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new ServiceException("请选择要删除的子项");
        }

        // 校验主表是否已确认
        List<HhywRecpayregistm> items = baseMapper.selectBatchIds(ids);
        List<String> ranoList = items.stream()
            .map(HhywRecpayregistm::getRano)
            .filter(StrUtil::isNotBlank)
            .distinct()
            .toList();

        if (!ranoList.isEmpty()) {
            Long confirmedCount = mainMapper.selectCount(
                Wrappers.<HhywRecpayregists>lambdaQuery()
                    .in(HhywRecpayregists::getRano, ranoList)
                    .eq(HhywRecpayregists::getComform, "Y")
            );
            if (confirmedCount != null && confirmedCount > 0) {
                throw new ServiceException("存在已确认的主单，不能删除其子项");
            }
        }

        // 删除子表记录
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param HhywRecpayregistmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywRecpayregistmBo> HhywRecpayregistmBos) {
        List<HhywRecpayregistm> HhywRecpayregistms = BeanUtil.copyToList(HhywRecpayregistmBos, HhywRecpayregistm.class);
        return baseMapper.saveBatchCom(HhywRecpayregistms);
    }
}
