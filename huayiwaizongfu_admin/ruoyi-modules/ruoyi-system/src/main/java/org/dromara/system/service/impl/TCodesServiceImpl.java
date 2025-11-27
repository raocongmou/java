package org.dromara.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.TCodes;
import org.dromara.system.domain.bo.TCodesBo;
import org.dromara.system.domain.vo.TCodesVo;
import org.dromara.system.mapper.TCodesMapper;
import org.dromara.system.service.ITCodesService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.lang.reflect.Method;
import java.util.*;

/**
 * 海关基础数据详情Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-09
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class TCodesServiceImpl implements ITCodesService {

    private final TCodesMapper baseMapper;




    /**
     * 查询海关基础数据详情
     *
     * @param pkid 主键
     * @return 海关基础数据详情
     */
    @Override
    public TCodesVo queryById(Long pkid){
        TCodesVo tCodesVo = baseMapper.selectVoById(pkid);
        CommTools.clearStrBlankone(tCodesVo);
        return tCodesVo;
    }

    /**
     * 分页查询海关基础数据详情列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关基础数据详情分页列表
     */
    @Override
    public TableDataInfo<TCodesVo> queryPageList(TCodesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TCodes> lqw = buildQueryWrapper(bo);
        Page<TCodesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<TCodesVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的海关基础数据详情列表
     *
     * @param bo 查询条件
     * @return 海关基础数据详情列表
     */
    @Override
    public List<TCodesVo> queryList(TCodesBo bo) {
        LambdaQueryWrapper<TCodes> lqw = buildQueryWrapper(bo);
        List<TCodesVo> tCodesVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(tCodesVos);
        return tCodesVos;
    }

    private LambdaQueryWrapper<TCodes> buildQueryWrapper(TCodesBo bo) {
        LambdaQueryWrapper<TCodes> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCodeobj()), TCodes::getCodeobj, bo.getCodeobj());
        lqw.like(StringUtils.isNotBlank(bo.getCodeobjdesc()), TCodes::getCodeobjdesc, bo.getCodeobjdesc());
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), TCodes::getCode, bo.getCode());
        lqw.like(StringUtils.isNotBlank(bo.getNamec()), TCodes::getNamec, bo.getNamec());
        lqw.like(StringUtils.isNotBlank(bo.getNamee()), TCodes::getNamee, bo.getNamee());
        lqw.eq(StringUtils.isNotBlank(bo.getAbbr()), TCodes::getAbbr, bo.getAbbr());
        lqw.eq(StringUtils.isNotBlank(bo.getCode1()), TCodes::getCode1, bo.getCode1());
        lqw.like(StringUtils.isNotBlank(bo.getNamec1()), TCodes::getNamec1, bo.getNamec1());
        lqw.like(StringUtils.isNotBlank(bo.getNamee1()), TCodes::getNamee1, bo.getNamee1());
        lqw.eq(StringUtils.isNotBlank(bo.getAbbr1()), TCodes::getAbbr1, bo.getAbbr1());
        lqw.eq(bo.getRate() != null, TCodes::getRate, bo.getRate());
        lqw.eq(bo.getFlag1() != null, TCodes::getFlag1, bo.getFlag1());
        lqw.eq(StringUtils.isNotBlank(bo.getAttr1()), TCodes::getAttr1, bo.getAttr1());
        return lqw;
    }




    /**
     * 新增海关基础数据详情
     *
     * @param bo 海关基础数据详情
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TCodesBo bo) {
        TCodes add = MapstructUtils.convert(bo, TCodes.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改海关基础数据详情
     *
     * @param bo 海关基础数据详情
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TCodesBo bo) {
        TCodes update = MapstructUtils.convert(bo, TCodes.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TCodes entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除海关基础数据详情信息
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
     * 根据codeobj获取海关基础数据详情列表
     * 通过反射机制来调用对应的回参组装方法
     * @param codeobj
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<Map<String,String>>  getTCodesMap(String codeobj,String searchv,PageQuery pageQuery) {

        try {
            List<Map<String,String>> itemMap = new ArrayList<>();
            LambdaQueryWrapper<TCodes> lqw = buildQueryWrapperByCodeObj(codeobj,searchv);
            Page<TCodesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
            List<TCodesVo> tCodesVos = result.getRecords();
            CommTools.clearStrBlank(tCodesVos);
            Class<?> clazz = this.getClass();
            Method method = clazz.getMethod("get"+codeobj,List.class, List.class);
            method.invoke(this,itemMap,tCodesVos);
            Page<Map<String, String>> mapPage = transformPage(result, itemMap);
            return TableDataInfo.build(mapPage);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to invoke getOpenPort reflectively", e);
        }
    }


    public Page<Map<String,String>> transformPage(Page<TCodesVo> result,List<Map<String,String>> list) {
        Page<Map<String, String>> tPage = new Page<>();
        tPage.setRecords(list);
        tPage.setTotal(result.getTotal());
        tPage.setCurrent(result.getCurrent());
        return tPage;
    }


    public LambdaQueryWrapper<TCodes> buildQueryWrapperByCodeObj(String codeobj,String searchv){

        return Wrappers.lambdaQuery(TCodes.class).eq(TCodes::getCodeobj, codeobj).like(StrUtil.isNotBlank(searchv),TCodes::getNamec,searchv);
    }


    /**
     * 获取OpenPort(港口)对应的map
     * code+namec+namee
     * @param
     * @return
     */
    public void getOpenPort(List<Map<String,String> > itemMap, List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }



    /**
     * 获取Port(口岸)对应的map
     *
     * @param
     * @return
     */
    public  void getPort(List<Map<String,String> > itemMap, List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }



    /**
     * 获取DomesticRegion(国内地区)对应的map
     *
     * @param
     * @return
     */
    public void getDomesticRegion(List<Map<String,String> > itemMap, List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取DocStatus(单据状态)对应的map
     *
     * @param
     * @return
     */
    public void getDocStatus(List<Map<String,String> > itemMap, List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }



    /**
     * 获取 Origin(原产地地区)对应的map
     *
     * @param
     * @return
     */
    public void getOrigin(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 TaxMode(征免性质)对应的map
     *
     * @param
     * @return
     */
    public void getTaxMode(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }

    /**
     * 获取 Region(行政区)对应的map
     *
     * @param
     * @return
     */
    public void getRegion(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }

    /**
     * 获取 InspectOrg(检验检疫机构)对应的map
     *
     * @param
     * @return
     */
    public void getInspectOrg(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 RelatedReason(关联理由)对应的map
     *
     * @param
     * @return
     */
    public void getRelatedReason(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 Supervise(监管方式)对应的map
     *
     * @param
     * @return
     */
    public void getSupervise(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 Region(货物属性)对应的map
     *
     * @param
     * @return
     */
    public void getCargoAttribute(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 Dlvterm(成交方式)对应的map
     *
     * @param
     * @return
     */
    public void getDlvterm(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 TaxReduction(征减免税方式)对应的map
     *
     * @param
     * @return
     */
    public void getTaxReduction(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }



    /**
     * 获取 Use(用途)对应的map
     *
     * @param
     * @return
     */
    public void getUse(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }



    /**
     * 获取 Customs(关区代码)对应的map
     *
     * @param
     * @return
     */
    public void getCustoms(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }



    /**
     * 获取 TransMode(运输方式)对应的map
     *
     * @param
     * @return
     */
    public void getTransMode(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }



    /**
     * 获取 Country(国别地区)对应的map
     *
     * @param
     * @return
     */
    public void getCountry(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 package(包装种类)对应的map
     *
     * @param
     * @return
     */
    public void getpackage(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 Unit(计量单位)对应的map
     *
     * @param
     * @return
     */
    public void getUnit(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 ywlx(业务类型)对应的map
     *
     * @param
     * @return
     */
    public void getywlx(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 Currency(货币)对应的map
     *
     * @param
     * @return
     */
    public void getCurrency(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 LicenseType(企业产品许可类别)对应的map
     *
     * @param
     * @return
     */
    public void getLicenseType(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 Container(集装箱规格)对应的map
     *
     * @param
     * @return
     */
    public void getContainer(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }


    /**
     * 获取 DangerPackage(危包规格)对应的map
     *
     * @param
     * @return
     */
    public void getDangerPackage(List<Map<String,String> > itemMap,  List<TCodesVo> tCodesVos){
        tCodesVos.forEach(item -> {
            Map<String, String> itemMap1 = new HashMap<>();
            itemMap1.put("code", item.getCode());
            itemMap1.put("namec", item.getNamec());
            itemMap1.put("namee", item.getNamee());
            itemMap.add(itemMap1);
        });
    }









}
