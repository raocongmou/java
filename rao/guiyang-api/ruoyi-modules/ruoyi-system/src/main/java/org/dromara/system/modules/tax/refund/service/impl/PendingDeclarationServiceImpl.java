package org.dromara.system.modules.tax.refund.service.impl;

import cn.hutool.core.lang.Assert;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import com.baomidou.lock.executor.RedissonLockExecutor;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.system.modules.tax.refund.domain.bo.*;
import org.dromara.system.modules.tax.refund.domain.dto.TsCkhw;
import org.dromara.system.modules.tax.refund.domain.dto.TsJxhw;
import org.dromara.system.modules.tax.refund.domain.dto.GenerateTsSbDbFuncDto;
import org.dromara.system.modules.tax.refund.domain.vo.*;
import org.dromara.system.modules.tax.refund.mapper.PendingDeclarationMapper;
import org.dromara.system.modules.tax.refund.service.ITsCkhwService;
import org.dromara.system.modules.tax.refund.service.ITsJxhwService;
import org.dromara.system.modules.tax.refund.service.PendingDeclarationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.text.DecimalFormat;
import java.time.DateTimeException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
@DS("kingbase")
@Slf4j
public class PendingDeclarationServiceImpl implements PendingDeclarationService {

    @Resource
    private PendingDeclarationMapper pendingDeclarationMapper;

    private static final String CACHE_BATCH_DATA = "DeclarationBatchData:";

    private static final String CACHE_BATCH_LATEST = "DeclarationBatchLatest:";

    @Resource
    private ITsCkhwService tsCkhwService;

    @Resource
    private ITsJxhwService tsJxhwService;

    /**
     * xsx
     * 官方已经不再推荐使用LockTemplate了，可以使用Version注解，或者使用 RedissonClient 来实现锁
     * RedissonClient client = RedisUtils.getClient();
     * RLock lock = client.getLock("lock");
     * lock.unlock();
     */
    @Autowired
    private LockTemplate lockTemplate;


    @Override
    public TableDataInfo<PendingDeclarationVo> selectPendingDeclarationListByPage(PendingDeclarationBo bo) {
        Page<PendingDeclarationVo> page = new Page<>(bo.getPageNum(), bo.getPageSize());
        return TableDataInfo.build(pendingDeclarationMapper.selectPendingDeclarationListByPage(page, bo));
    }

    @Override
    public void updateInvoicingAndTaxRefund(PendingDeclarationVo vo) {
        pendingDeclarationMapper.updateInvoicingAndTaxRefund(vo);
    }


    @Override
    public TempDeclarationListVo createDeclarationBatch(CreateDeclarationBatchBo bo) {
        checkYearMonth(bo.getYearMonth());
        // 调用sqlserver 函数生成数据
        return getTempDeclarationListVo(bo);

    }


    private void updateLatestBatchNo(String yearMonth, Integer newBatchNo) {
        // 锁定新批次号
        LockInfo lockInfo = lockTemplate.lock(yearMonth + newBatchNo, 3000, 3000, RedissonLockExecutor.class);
        RedisUtils.setCacheObject(buildCacheBatchLatestKeyPrefix(yearMonth), newBatchNo);
        lockTemplate.releaseLock(lockInfo);
    }


    /**
     * 调用sqlserver 数据库函数生成数据
     *
     * @param bo
     * @return
     */
    private TempDeclarationListVo getTempDeclarationListVo(CreateDeclarationBatchBo bo) {
        // 调用数据库函数生成数据
        TempDeclarationListVo result = new TempDeclarationListVo();
        result.setBatchNo(bo.getBatchNo());
        result.setYearMonth(bo.getYearMonth());
        List<CreateDeclarationBatchDetailBo> details = bo.getDetails();
        details.forEach(
            b ->
            {
                List<GenerateTsSbDbFuncDto> generateTsSbDbFuncDto = pendingDeclarationMapper.createDeclarationBatch(bo.getYearMonth(), bo.getBatchNo(), b.getIndex(), b.getExportInvoiceNo());
                Optional.ofNullable(generateTsSbDbFuncDto).orElse(new ArrayList<>()).forEach(generateTsSbDbFuncDto1 ->
                    resolveDeclarationBatch(generateTsSbDbFuncDto1, result)
                );
            });

        return result;
    }


    private String buildCacheBatchLatestKeyPrefix(String yearMonth) {
        return CACHE_BATCH_LATEST + yearMonth;
    }

    private void resolveDeclarationBatch(GenerateTsSbDbFuncDto generateTsSbDbFuncDto, TempDeclarationListVo declarationBatch) {
        Assert.notNull(generateTsSbDbFuncDto, "系统异常,请联系管理员");
        if (generateTsSbDbFuncDto.getFlag() == -1) {
            String msg = generateTsSbDbFuncDto.getMsg();
            if (msg == null) {
                throw new BaseException("生成数据失败");
            }
            throw new ServiceException(msg);
        }
        // 表示（-1：错误；1：出货明细；2：进货明细）
        if (generateTsSbDbFuncDto.getFlag() == 1) {
            declarationBatch.getTsCkhwVos().add(toTsCkhwsVo(generateTsSbDbFuncDto));
        }
        if (generateTsSbDbFuncDto.getFlag() == 2) {
            declarationBatch.getTsJxhwVos().add(toTsJxhwVo(generateTsSbDbFuncDto));
        }


    }

    /**
     * 从 GenerateTsSbDbFuncDto 转换为当前对象
     *
     * @param dto 源数据对象
     * @return 填充后的 TsCkhwVo 对象
     */
    public TsCkhwVo toTsCkhwsVo(GenerateTsSbDbFuncDto dto) {

        TsCkhw ts = new TsCkhw();
        // 基础字段直接赋值（名称/类型一致）
        ts.setCocode(dto.getCocode());
        ts.setTaxno(dto.getTaxno());
        ts.setSbym(dto.getSbym());
        ts.setSbpc(dto.getSbpc());
        ts.setXh(dto.getXh());
        ts.setRelno(dto.getRelno());
        ts.setBgd(dto.getBgd());
        ts.setDlzm(dto.getDlzm());
        ts.setInvno(dto.getInvno());
        ts.setGno(dto.getGno());
        ts.setTaxcode(dto.getTaxcode());
        ts.setTaxname(dto.getTaxname());
        ts.setUnit(dto.getUnit());
        ts.setSbcode(dto.getSbcode());
        ts.setSbname(dto.getSbname());
        ts.setQty(dto.getQty());
        ts.setAmt(dto.getAmt());
        ts.setYwlxcode(dto.getYwlxcode());
        ts.setYwlx(dto.getYwlx());
        ts.setNotes(dto.getNotes());
        ts.setInvmid(0L);

        // 类型转换字段（如日期）
        ts.setExpdate(dto.getExpdate()); // 修复原代码中 LocalLocalDate 拼写错误为 LocalDate


        // 特殊标识字段（根据业务逻辑设置默认值）
        ts.setImpFlag(0);      // 导入标识默认0
        ts.setTkFlag(0);      // 退库标识默认0
        ts.setSbFlag(0);        // 申报标识默认0

        // 无对应字段（需手动赋值或留空）
        ts.setSbFlag1(null);      // 申报标识默认为null

        ts.setConamejc(dto.getConamejc());
        return MapstructUtils.convert(ts, TsCkhwVo.class);

    }

    /**
     * 从 GenerateTsSbDbFuncDto 转换为当前对象
     *
     * @param dto 源数据对象
     * @return 填充后的 TsJxhwVo 对象
     */
    public TsJxhwVo toTsJxhwVo(GenerateTsSbDbFuncDto dto) {
        TsJxhw tsJxhw = new TsJxhw();
        // 基础字段直接赋值（名称/类型一致）
        tsJxhw.setCocode(dto.getCocode());
        tsJxhw.setTaxno(dto.getTaxno());
        tsJxhw.setSbym(dto.getSbym());
        tsJxhw.setSbpc(dto.getSbpc());
        tsJxhw.setRelno(dto.getRelno());
//        tsJxhw.setXh(dto.getXh());
        tsJxhw.setInvno(dto.getInvno());
        tsJxhw.setInvmid(dto.getInvmid());
        tsJxhw.setFpdm(dto.getFpdm());
        tsJxhw.setFpno(dto.getFpno());
        tsJxhw.setPoinvno(dto.getPoinvo());
        tsJxhw.setSz(dto.getSz());
        tsJxhw.setPingzfl(dto.getPingzfl());
        tsJxhw.setKpdate(dto.getKpdate());
        tsJxhw.setGftaxno(dto.getGftaxno());
        tsJxhw.setTaxcode(dto.getTaxcode());
        tsJxhw.setTaxname(dto.getTaxname());
        tsJxhw.setUnit(dto.getUnit());
        tsJxhw.setQty(dto.getQty());
        tsJxhw.setAmt(dto.getAmt());
        tsJxhw.setSl(dto.getSl());
        tsJxhw.setTsl(dto.getTsl());
        tsJxhw.setTsAmt(dto.getTsAmt());
        tsJxhw.setNotes(dto.getNotes());
        tsJxhw.setZyfp(dto.getZyfp());
        tsJxhw.setHxAmt(dto.getHxAmt());
        tsJxhw.setGno(dto.getGno());
        tsJxhw.setDetailno(dto.getDetailno());


        return MapstructUtils.convert(tsJxhw, TsJxhwVo.class);
    }


    @Override
    public TableDataInfo<ExportImportInvoiceVo> selectExportImportInvoiceVo(String exportInvoiceNo, PageQuery query) {

        return TableDataInfo.build(pendingDeclarationMapper.selectExportImportInvoiceVo(query.build(), exportInvoiceNo));
    }

    @Override
    public TempDeclarationListVo addToCurrentBatch(CreateDeclarationBatchBo bo) {
        // 生成当前数据
        TempDeclarationListVo vo = getTempDeclarationListVo(bo);
        // 查询库中已有数据,并且加入到当前批次中
        vo.getTsCkhwVos().addAll(tsCkhwService.queryList(TsCkhwBo.builder().sbym(bo.getYearMonth()).sbpc(bo.getBatchNo()).build()));
        vo.getTsJxhwVos().addAll(tsJxhwService.queryList(TsJxhwBo.builder().sbym(bo.getYearMonth()).sbpc(bo.getBatchNo()).build()));
        return vo;

    }


    @Override
    public TableDataInfo<QueryLabel> queryInvoiceNoList(String keyword, PageQuery query) {
        return TableDataInfo.build(pendingDeclarationMapper.queryInvoiceNoList(query.build(), keyword));
    }

    @Override
    public TableDataInfo<QueryLabel> queryCustomsDeclarationList(String keyword, PageQuery query) {
        return TableDataInfo.build(pendingDeclarationMapper.queryCustomsDeclarationList(query.build(), keyword));
    }

    @Override
    public List<QueryLabel> queryCompanyShortNameList(String keyword) {
        return pendingDeclarationMapper.queryCompanyShortNameList(keyword);
    }

    @Override
    public HashMap<String, String> getLatestBatchNo(String yearMonth) {

        YearMonth query = StringUtils.isEmpty(yearMonth) ? YearMonth.now() : checkYearMonth(yearMonth);
        String yearMonthStr = formatterYearMonth(query);

        HashMap<String, String> hashMap = new HashMap<>();


        hashMap.put("batch", queryLatestBatchNo(yearMonthStr));
        return hashMap;
    }


    /**
     * 加分布式锁查询最新的批次号
     *
     * @param yearMonth
     * @return
     */
    public String queryLatestBatchNo(String yearMonth) {
//        final LockInfo lockInfo = lockTemplate.lock(yearMonth, 30000L, 5000L, RedissonLockExecutor.class);
//        Integer latestBatch = RedisUtils.getCacheObject(buildCacheBatchLatestKeyPrefix(yearMonth));
//        if (latestBatch == null) {
        Integer latestBatch = pendingDeclarationMapper.getLatestBatchNo(yearMonth);
//            RedisUtils.setCacheObject(buildCacheBatchLatestKeyPrefix(yearMonth), latestBatch+1);
//        }
//        lockTemplate.releaseLock(lockInfo);
        // 初始化批次为1
        if(latestBatch==null){
            latestBatch=1;
        }

        DecimalFormat df = new DecimalFormat("000"); // 固定3位，不足补零

        return df.format(latestBatch + 1);
    }


    private YearMonth checkYearMonth(String input) {
        try {
            // 使用严格模式解析（ResolverStyle.STRICT）
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");
            return YearMonth.parse(input, formatter);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("Invalid yearMonth format: " + input);
        }

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TempDeclarationListVo saveCurrentBatch(TempDeclarationListVo vo) {
        // 加锁,锁定当前批次,
        final LockInfo lockInfo = lockTemplate.lock(vo.getYearMonth() + vo.getBatchNo(), 30000L, 5000L, RedissonLockExecutor.class);
        // 判断当前数据属于新增还是修改
        if(!checkDataUpdate(vo)){
            // 判断库中是否已经有了当前批次的数据
            TsCkhwBo bo = TsCkhwBo.builder().sbpc(vo.getBatchNo()).sbym(vo.getYearMonth()).build();
            bo.setSbym(vo.getYearMonth());
            bo.setSbpc(vo.getBatchNo());
            Long nums = tsCkhwService.queryCount(bo);
            if (nums > 0) {
                lockTemplate.releaseLock(lockInfo);
                throw new ServiceException("当前批次数据已经存在!");
            }
        }
        // 修改最新的批次号 无需缓存数据
//        updateLatestBatchNo(vo.getYearMonth(), Integer.parseInt(vo.getBatchNo()));

        // 写入库中
        // 校验当前申报数据属于新增还是修改
        vo.setTsCkhwVos(tsCkhwService.insertOrUpdateBatchVo(vo.getTsCkhwVos()));
        vo.setTsJxhwVos(tsJxhwService.insertOrUpdateBatchVo(vo.getTsJxhwVos()));

        // 释放锁
        lockTemplate.releaseLock(lockInfo);
        return vo;

    }

    private boolean checkDataUpdate(TempDeclarationListVo vo) {
        return vo.getTsCkhwVos().stream().anyMatch(tsCkhwVo -> tsCkhwVo.getPkid() != null);
    }


    @Override
    public void officialDeclarationBatch(List<Integer> ids) {
        // 修改数据库状态 包含申报标识   和  申报日期
        tsCkhwService.officialDeclarationBatch(ids);
    }

    @Override
    public void revocationDeclarationBatch(List<Integer> ids) {
        // 修改数据库状态 包含申报标识   和  申报日期
        tsCkhwService.revocationDeclarationBatch(ids);
    }



    @Override
    public void checkExportInvoiceNo(String exportInvoiceNo) {
        ExportInvoiceCheckVo exportInvoiceCheckVo = pendingDeclarationMapper.checkExportInvoiceNo(exportInvoiceNo);
        if (exportInvoiceCheckVo.getFlag() == -1) {
            throw new ServiceException(exportInvoiceCheckVo.getMsg());
        }

    }


    @Override
    public TempDeclarationTblVo queryDeclarationMatchList(DeclarationMatchListBo bo) {
        TempDeclarationTblVo listVo = new TempDeclarationTblVo();
        TableDataInfo<TsCkhwVo> tsCkhwVoTableDataInfo = tsCkhwService.queryDeclarationMatchList(bo);
        listVo.setUniqueBatchNo(checkBathNoUnique(tsCkhwVoTableDataInfo));
        listVo.setTsCkhwVos(tsCkhwVoTableDataInfo);
        listVo.setTsJxhwVos(tsJxhwService.queryDeclarationMatchList(bo));
        return listVo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeDeclarationMatchList(DeclarationMatchListBo bo) {
        DeclarationMatchListBo query = new DeclarationMatchListBo();
        query.setSbym(bo.getSbym());
        query.setSbpc(bo.getSbpc());
        query.setExportInvoiceNo(bo.getExportInvoiceNo());
        query.setPageNum(-1);
        query.setPageSize(-1);
        TempDeclarationTblVo tempDeclarationTblVo = queryDeclarationMatchList(query);
        if(tempDeclarationTblVo.getTsCkhwVos()==null){
            log.warn("没有数据可删除!");
            return;
        }
        List<TsCkhwVo> ckhwVos = tempDeclarationTblVo.getTsCkhwVos().getRows();
        if(CollectionUtils.isEmpty(ckhwVos)){
            log.warn("没有数据可删除!");
            return;
        }
        tsCkhwService.deleteBatchByIds(ckhwVos.stream().map(TsCkhwVo::getPkid).toList());
        tsJxhwService.deleteBatchByIds(tempDeclarationTblVo.getTsJxhwVos().getRows().stream().map(TsJxhwVo::getPkid).toList());
    }


    private Boolean checkBathNoUnique(TableDataInfo<TsCkhwVo> tsCkhwVoTableDataInfo) {
        if (tsCkhwVoTableDataInfo == null || tsCkhwVoTableDataInfo.getRows() == null) {
            return true;
        }
        return tsCkhwVoTableDataInfo.getRows().stream().map(vo -> vo.getSbym() + vo.getSbpc()).distinct().count() == 1;
    }


    private String formatterYearMonth(YearMonth yearMonth) {
        // 定义格式（例如  "yyyyMM"）
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");
        // 获取当前日期并格式化为字符串
        return formatter.format(yearMonth);
    }

}
