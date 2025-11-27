package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.SysCusHsCode;
import org.dromara.system.domain.SysCusHsCodeItems;
import org.dromara.system.domain.TCodes;
import org.dromara.system.domain.bo.SysCusHsCodeBo;
import org.dromara.system.domain.vo.SysCusHsCodeItemsVo;
import org.dromara.system.domain.vo.SysCusHsCodeVo;
import org.dromara.system.domain.vo.TCodesVo;
import org.dromara.system.enums.TCodeMainTypeEnum;
import org.dromara.system.mapper.SysCusHsCodeItemsMapper;
import org.dromara.system.mapper.SysCusHsCodeMapper;
import org.dromara.system.mapper.TCodesMapper;
import org.dromara.system.service.ISysCusHsCodeService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 海关编码Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-10
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class SysCusHsCodeServiceImpl extends ServiceImpl<SysCusHsCodeMapper, SysCusHsCode> implements ISysCusHsCodeService {

    private final SysCusHsCodeMapper baseMapper;


    private final TCodesMapper tCodesMapper;


    private final SysCusHsCodeItemsMapper sysCusHsCodeItemsMapper;

    @Autowired
    private CommFuncServiceImpl commFuncService;
    /**
     * 查询海关编码
     *
     * @param hscode 主键
     * @return 海关编码
     */
    @Override
    public SysCusHsCodeVo queryById(String hscode){
        SysCusHsCodeVo sysCusHsCodeVo = baseMapper.selectVoById(hscode);
        if (sysCusHsCodeVo == null){
            return null;
        }
        CommTools.clearStrBlankone(sysCusHsCodeVo);
        //组装申报要素数据
//        List<Map<String, String>> gModelList = getGModelList(sysCusHsCodeVo.getGModel());
        LambdaQueryWrapper<SysCusHsCodeItems> itemLqw = Wrappers.lambdaQuery();
        itemLqw.eq(SysCusHsCodeItems::getHscode,sysCusHsCodeVo.getHscode());
        itemLqw.orderByAsc(SysCusHsCodeItems::getItemid);
        List<SysCusHsCodeItemsVo> sysCusHsCodeItemsVos = sysCusHsCodeItemsMapper.selectVoList(itemLqw);
        CollUtil.map(sysCusHsCodeItemsVos,(v)->{
            if("品牌类型".equals(v.getItem())){
                v.setDict("pplx");
            }
            if ("出口享惠情况".equals(v.getItem())){
                v.setDict("ckxh");
            }
            return v;
        },false);
        sysCusHsCodeVo.setGModelList(sysCusHsCodeItemsVos);
        // 组装监管条件数据
        LambdaQueryWrapper<TCodes> lqw = Wrappers.lambdaQuery();
        lqw.eq(TCodes::getCodeobj, TCodeMainTypeEnum.CONTROLMA.getCode());
        List<TCodesVo> controlMa = tCodesMapper.selectVoList(lqw);
        List<Map<String, String>> controlMaList = getControlMaList(sysCusHsCodeVo.getControlMa(),controlMa);
        sysCusHsCodeVo.setControlMaList(controlMaList);

        lqw.clear();
        //组装检验检疫数据
        lqw.eq(TCodes::getCodeobj, TCodeMainTypeEnum.CIQCODE.getCode());
        List<TCodesVo> tCodesVos = tCodesMapper.selectVoList(lqw);
        List<Map<String, String>> ciqList = getCIQList(sysCusHsCodeVo.getCiqMa(), tCodesVos);
        sysCusHsCodeVo.setCiqMaList(ciqList);

        //获取统一的税率数据
        LinkedHashMap<String, Object> lhm = commFuncService.fGetHscodeTaxrateNew(sysCusHsCodeVo.getHscode(), DateUtil.now(), 13.00);
        sysCusHsCodeVo.setHsCodeTaxrateNew(lhm);
        return sysCusHsCodeVo;
    }

    /**
     * 分页查询海关编码列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关编码分页列表
     */
    @Override
    public TableDataInfo<SysCusHsCodeVo> queryPageList(SysCusHsCodeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysCusHsCode> lqw = buildQueryWrapper(bo);
        Page<SysCusHsCodeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<SysCusHsCodeVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的海关编码列表
     *
     * @param bo 查询条件
     * @return 海关编码列表
     */
    @Override
    public List<SysCusHsCodeVo> queryList(SysCusHsCodeBo bo) {
        LambdaQueryWrapper<SysCusHsCode> lqw = buildQueryWrapper(bo);
        List<SysCusHsCodeVo> sysCusHsCodeVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(sysCusHsCodeVos);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysCusHsCode> buildQueryWrapper(SysCusHsCodeBo bo) {
        LambdaQueryWrapper<SysCusHsCode> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getHscode()), SysCusHsCode::getHscode, bo.getHscode());
        lqw.like(StringUtils.isNotBlank(bo.getCnName()), SysCusHsCode::getCnName, bo.getCnName());
        lqw.eq(StringUtils.isNotBlank(bo.getExReturnRate()), SysCusHsCode::getExReturnRate, bo.getExReturnRate());
        lqw.eq(StringUtils.isNotBlank(bo.getControlMa()), SysCusHsCode::getControlMa, bo.getControlMa());
        lqw.eq(StringUtils.isNotBlank(bo.getUnit()), SysCusHsCode::getUnit, bo.getUnit());
        return lqw;
    }

    /**
     * 新增海关编码
     *
     * @param bo 海关编码
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysCusHsCodeBo bo) {
        SysCusHsCode add = MapstructUtils.convert(bo, SysCusHsCode.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setHscode(add.getHscode());
        }
        return flag;
    }

    /**
     * 修改海关编码
     *
     * @param bo 海关编码
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysCusHsCodeBo bo) {
        SysCusHsCode update = MapstructUtils.convert(bo, SysCusHsCode.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysCusHsCode entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除海关编码信息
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


    /**
    *
     * @description:  解析海关编码表的g_model字段  申报要素
     * @author: 陈洋(1275)
     * @date: 2025/2/12 12:25
     * @param: [gModel]
     * @return: java.util.List<java.util.Map<java.lang.String,java.lang.String>>
     */

    public List<Map<String,String>> getGModelList(String gModel){
        List<Map<String,String>> getGModelList  = new ArrayList<>();
        if(StringUtils.isNotBlank(gModel)){
            String[] gModelArr = gModel.split("\\|");
            for (String gModelStr : gModelArr) {
                Map<String,String> map = new HashMap<>();
                if(StringUtils.isNotEmpty(gModelStr)){
                    String[] split = gModelStr.split(":");
                    map.put(split[0], split[1]);
                    getGModelList.add(map);
                }
            }
        }
        return getGModelList;
    }


    public List<Map<String,String>> getControlMaList(String controlMa, List<TCodesVo> codesList){
        List<Map<String,String>> getControlMaList  = new ArrayList<>();
        Map<String, String> collect = codesList.stream().collect(Collectors.toMap(TCodesVo::getCode, TCodesVo::getNamec));
        if(StringUtils.isNotBlank(controlMa)){
            String[] controlMaArr = controlMa.split("");
            for (String s : controlMaArr) {
                Map<String,String> map = new HashMap<>();
                if(StringUtils.isNotEmpty(s)){
                    map.put(s, collect.get(s));
                    getControlMaList.add(map);
                }
            }
        }

        return getControlMaList;
    }


    public List<Map<String,String>> getCIQList(String controlMa, List<TCodesVo> codesList){
        List<Map<String,String>> getControlMaList  = new ArrayList<>();
        Map<String, String> collect = codesList.stream().collect(Collectors.toMap(TCodesVo::getCode, TCodesVo::getNamec));
        if(StringUtils.isNotBlank(controlMa)){
            String[] controlMaArr = controlMa.split("/");
            for (String s : controlMaArr) {

                if(s.contains(".")){
                    String[] split = s.split(".");
                    for (String s1 : split) {
                        Map<String,String> map = new HashMap<>();
                        if(StringUtils.isNotEmpty(s1)){
                            map.put(s1, collect.get(s1));
                            getControlMaList.add(map);
                        }
                    }
                }else {
                    Map<String,String> map = new HashMap<>();
                    if(StringUtils.isNotEmpty(s)){
                        map.put(s, collect.get(s));
                        getControlMaList.add(map);
                    }
                }

            }
        }
        return getControlMaList;
    }
}
