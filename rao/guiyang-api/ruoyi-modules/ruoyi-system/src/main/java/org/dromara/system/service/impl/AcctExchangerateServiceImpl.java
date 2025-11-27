package org.dromara.system.service.impl;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.exception.base.BaseException;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.AcctExchangerate;
import org.dromara.system.domain.bo.AcctExchangerateBo;
import org.dromara.system.domain.vo.AcctCurrencyDictVo;
import org.dromara.system.domain.vo.AcctExchangerateVo;
import org.dromara.system.enums.NumberEnum;
import org.dromara.system.mapper.AcctExchangerateMapper;
import org.dromara.system.service.IAcctCurrencyDictService;
import org.dromara.system.service.IAcctExchangerateService;
import org.dromara.system.tools.CommTools;
import org.dromara.system.utils.ExchangeRateCrawlerUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 汇率Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Slf4j
@RequiredArgsConstructor
@Service
@DS("kingbase")
@Transactional(rollbackFor = Exception.class)
public class AcctExchangerateServiceImpl extends ServiceImpl<AcctExchangerateMapper, AcctExchangerate> implements IAcctExchangerateService {

    private final AcctExchangerateMapper baseMapper;
    private final IAcctCurrencyDictService currencyDictService;

    /**
     * 查询汇率
     *
     * @param pkid 主键
     * @return 汇率
     */
    @Override
    public AcctExchangerateVo queryById(Long pkid){
        AcctExchangerateVo acctExchangerateVo = baseMapper.selectVoById(pkid);
        CommTools.clearStrBlankone(acctExchangerateVo);
        return acctExchangerateVo;
    }

    /**
     * 分页查询汇率列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 汇率分页列表
     */
    @Override
    public TableDataInfo<AcctExchangerateVo> queryPageList(AcctExchangerateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AcctExchangerate> lqw = buildQueryWrapper(bo);
        Page<AcctExchangerateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<AcctExchangerateVo> records = result.getRecords();

        Map<String, String> map = queryCurrencyNameMap();
        records.forEach(item -> {
            if (ObjectUtil.isNotEmpty(item.getCurrencycode()) && map.containsKey(item.getCurrencycode())) {
                item.setCurrencyname(map.get(item.getCurrencycode()));
            }
            if (ObjectUtil.isNotEmpty(item.getRateforrmb1())) {
                item.setRateforrmb1(item.getRateforrmb1().setScale(4, RoundingMode.HALF_UP));
            }
            if (ObjectUtil.isNotEmpty(item.getRateforrmb3())) {
                item.setRateforrmb3(item.getRateforrmb3().setScale(4, RoundingMode.HALF_UP));
            }
            if (ObjectUtil.isNotEmpty(item.getRateforusd1())) {
                item.setRateforusd1(item.getRateforusd1().setScale(4, RoundingMode.HALF_UP));
            }
            if (ObjectUtil.isNotEmpty(item.getRateforusd2())) {
                item.setRateforusd2(item.getRateforusd2().setScale(4, RoundingMode.HALF_UP));
            }
        });

        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的汇率列表
     *
     * @param bo 查询条件
     * @return 汇率列表
     */
    @Override
    public List<AcctExchangerateVo> queryList(AcctExchangerateBo bo) {
        LambdaQueryWrapper<AcctExchangerate> lqw = buildQueryWrapper(bo);
        List<AcctExchangerateVo> acctExchangerateVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(acctExchangerateVos);
        return acctExchangerateVos;
    }

    private LambdaQueryWrapper<AcctExchangerate> buildQueryWrapper(AcctExchangerateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AcctExchangerate> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCurrencycode()), AcctExchangerate::getCurrencycode, bo.getCurrencycode());
        lqw.eq(ObjectUtil.isNotEmpty(bo.getRatedate()), AcctExchangerate::getRatedate, bo.getRatedate());
        lqw.eq(bo.getRateforrmb1() != null, AcctExchangerate::getRateforrmb1, bo.getRateforrmb1());
        lqw.between(params.get("beginInputdate") != null && params.get("endInputdate") != null, AcctExchangerate::getInputdate, params.get("beginInputdate"), params.get("endInputdate"));
        lqw.between(params.get("beginRatedate") != null && params.get("endRatedate") != null, AcctExchangerate::getRatedate, params.get("beginRatedate"), params.get("endRatedate"));

        if (ObjectUtil.isNotEmpty(bo.getReleaseTime())) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String queryDateStr = sdf.format(bo.getReleaseTime());
            lqw.apply("TO_CHAR(release_time, 'YYYY-MM-DD') = {0}", queryDateStr);
        }

        if (ObjectUtil.isNotEmpty(params.get("begindateRangeInvoiceDate")) && ObjectUtil.isNotEmpty(params.get("enddateRangeInvoiceDate"))) {
            if (ObjectUtil.equal(params.get("begindateRangeInvoiceDate"), params.get("enddateRangeInvoiceDate"))) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                lqw.between(AcctExchangerate::getReleaseTime, LocalDate.parse(params.get("begindateRangeInvoiceDate").toString()).atStartOfDay().format(formatter),
                    LocalDate.parse(params.get("enddateRangeInvoiceDate").toString()).atTime(23, 59, 59).format(formatter));
            } else {
                lqw.between(AcctExchangerate::getReleaseTime, params.get("begindateRangeInvoiceDate"), params.get("enddateRangeInvoiceDate"));
            }
        }

        lqw.orderByDesc(AcctExchangerate::getReleaseTime);
        return lqw;
    }

    /**
     * 新增汇率
     *
     * @param bo 汇率
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AcctExchangerateBo bo) {
        AcctExchangerate add = MapstructUtils.convert(bo, AcctExchangerate.class);
        validEntityBeforeSave(add);
        add.setInputdate(new Date());
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCurrencycode(add.getCurrencycode());
        }
        return flag;
    }

    /**
     * 修改汇率
     *
     * @param bo 汇率
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AcctExchangerateBo bo) {
        AcctExchangerate update = MapstructUtils.convert(bo, AcctExchangerate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AcctExchangerate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除汇率信息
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
    @Autowired
    private CommFuncServiceImpl commFuncService;
    @Override
    public HashMap<String, Object> queryBycode(String code) {

        HashMap<String, Object> exchangeRate = commFuncService.getExchangeRate("to", code);
        return exchangeRate;
    }

    /**
     * 查询今日更新汇率数量
     */
    @Override
    public boolean queryTodayCount() {
        LambdaQueryWrapper<AcctExchangerate> wrapper = Wrappers.lambdaQuery();
        wrapper.likeRight(AcctExchangerate::getReleaseTime, LocalDate.now());
        wrapper.eq(AcctExchangerate::getIsLatest, Long.valueOf(NumberEnum.ONE.getCode()));
        return ObjectUtil.equals(baseMapper.selectCount(wrapper), baseMapper.queryCount());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean refeash() {
        AcctExchangerateBo bo = new AcctExchangerateBo();
        bo.setReleaseTime(DateUtils.getTodayMidnightDate());
        LambdaQueryWrapper<AcctExchangerate> lqw = buildQueryWrapper(bo);
        List<AcctExchangerate> acctExchangerateList = baseMapper.selectList(lqw);

        if (CollectionUtils.isNotEmpty(acctExchangerateList)) {
            removeBatchByIds(acctExchangerateList.stream()
                .map(AcctExchangerate::getPkid)
                .distinct() // 去重
                .collect(Collectors.toList()));
        }

        //baseMapper.updatetLatestStatus();
        //Long count = baseMapper.queryCount();
        List<AcctExchangerate> exchangeRatesList = ExchangeRateCrawlerUtils.crawlExchangeRates();

        AcctExchangerate usdRate = exchangeRatesList.stream()
            .filter(rate -> "美元".equals(rate.getCurrencycode()))
            .findFirst()
            .orElseThrow(() -> new BaseException("未找到美元汇率数据"));

        LocalTime weekdayThreshold = LocalTime.of(9, 30);
        LocalTime weekendThreshold = LocalTime.of(10, 30);

        for (AcctExchangerate rate : exchangeRatesList) {
            Date releaseTime = rate.getReleaseTime();
            if (ObjectUtil.isNotNull(releaseTime)) {
                LocalDateTime rateDateTime = LocalDateTime.ofInstant(
                    releaseTime.toInstant(),
                    ZoneId.systemDefault()
                );

                DayOfWeek dayOfWeek = rateDateTime.getDayOfWeek();
                boolean isWeekday = dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY;
                if (isWeekday) {
                    if (rateDateTime.toLocalTime().isBefore(weekdayThreshold)) {
                        return false;
                    }
                } else {
                    if (rateDateTime.toLocalTime().isBefore(weekendThreshold)) {
                        return false;
                    }
                }
            }
        }

        if (ObjectUtil.isEmpty(usdRate.getRateforrmb1())) {
            throw new BaseException("美元的现汇买入价没有取到");
        }
        if (ObjectUtil.isEmpty(usdRate.getRateforrmb3())) {
            throw new BaseException("美元的现汇卖出价没有取到");
        }

        if (CollectionUtils.isNotEmpty(exchangeRatesList)) {
            Map<String, String> dicMapresult = getTransDicReverse();
            exchangeRatesList.forEach(item -> {
                item.setCurrencycode(item.getCurrencycode());
                item.setCurrencycode(dicMapresult.get(item.getCurrencycode()));
                //item.setCurrencysym(item.getCurrencycode());
                item.setIsLatest(NumberEnum.ONE.getCode());
                if (ObjectUtil.isNotEmpty(item.getRateforrmb1()) && !ObjectUtil.equal(item.getRateforrmb1(), BigDecimal.ZERO)) {
                    item.setRateforusd1(usdRate.getRateforrmb1().divide(item.getRateforrmb1(), 4, RoundingMode.HALF_UP));
                }
                if (ObjectUtil.isNotEmpty(item.getRateforrmb3()) && !ObjectUtil.equal(item.getRateforrmb3(), BigDecimal.ZERO)) {
                    item.setRateforusd2(usdRate.getRateforrmb3().divide(item.getRateforrmb3(), 4, RoundingMode.HALF_UP));
                }
            });

            List<AcctExchangerate> list = exchangeRatesList.stream()
                .filter(item -> ObjectUtil.isNotEmpty(item.getCurrencycode()))
                .collect(Collectors.toCollection(ArrayList::new));;

            saveRmb(list, usdRate);

            log.info("{}, 新增的汇率数据：{}", LocalDateTime.now(), list);
            return baseMapper.insertBatch(list);//&& ObjectUtil.equals(count, (long) list.size())
        }

        return false;
    }

    private void saveRmb(List<AcctExchangerate> list, AcctExchangerate usdRate) {
        AcctExchangerate rate = new AcctExchangerate();
        rate.setCurrencycode("RMB");
        rate.setRateforrmb1(BigDecimal.ONE);
        rate.setRateforrmb3(BigDecimal.ONE);
        if (ObjectUtil.isNotEmpty(usdRate.getRateforrmb1())) {
            rate.setRateforusd1(usdRate.getRateforrmb1());
        }
        if (ObjectUtil.isNotEmpty(usdRate.getRateforrmb3())) {
            rate.setRateforusd2(usdRate.getRateforrmb3());
        }
        rate.setReleaseTime(usdRate.getReleaseTime());
        rate.setIsLatest(NumberEnum.ONE.getCode());
        list.add(rate);
    }

    /**
     * 翻译字典
     *
     * @return
     */
    private Map<String, String> getTransDicReverse() {
        List<AcctCurrencyDictVo> listDatas = currencyDictService.listDatas(false);
        if (CollectionUtils.isEmpty(listDatas)) {
            return MapUtil.newHashMap();
        }
        return listDatas.stream()
            .collect(Collectors.toMap(
                AcctCurrencyDictVo::getCurrencyName,       // 键：id
                AcctCurrencyDictVo::getCurrencyCode,     // 值：name
                (existing, replacement) -> existing  // 处理键冲突的策略（保留现有值）
            ));
    }

    /**
     * 根据币符获取币种
     */
    private Map<String, String> queryCurrencyNameMap() {
        List<AcctCurrencyDictVo> listDatas = currencyDictService.listDatas(false);
        if (CollectionUtils.isEmpty(listDatas)) {
            return MapUtil.newHashMap();
        }
        return listDatas.stream()
            .collect(Collectors.toMap(
                AcctCurrencyDictVo::getCurrencyCode,       // 键：id
                AcctCurrencyDictVo::getCurrencyName,     // 值：name
                (existing, replacement) -> existing  // 处理键冲突的策略（保留现有值）
            ));
    }
}
