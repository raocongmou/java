package org.dromara.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.BankRemittanceRec;
import org.dromara.system.domain.bo.BankRemittanceRecBo;
import org.dromara.system.domain.bo.BankRemittanceRecGenBo;
import org.dromara.system.domain.vo.BankRemittanceRecVo;
import org.dromara.system.mapper.BankRemittanceRecMapper;
import org.dromara.system.service.IBankRemittanceRecService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * CBS收汇对账单Service业务层处理
 *
 * @author Xsx
 * {@code @date} 2025-02-06
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class BankRemittanceRecServiceImpl extends ServiceImpl<BankRemittanceRecMapper, BankRemittanceRec> implements IBankRemittanceRecService {

    private final BankRemittanceRecMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param ORISEQ 主键
     * @return 【请填写功能名称】
     */
    @Override
    public BankRemittanceRecVo queryById(String ORISEQ){
        return baseMapper.selectVoById(ORISEQ);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<BankRemittanceRecVo> queryPageList(BankRemittanceRecBo bo, PageQuery pageQuery) {

        LambdaQueryWrapper<BankRemittanceRec> lqw = buildQueryWrapper(bo);
        //设置默认单据类型是 未完成
        if (StrUtil.isBlank(lqw.getSqlSegment()) &&  !StrUtil.equals(bo.getDoctype(), "99")){
            lqw.eq(BankRemittanceRec::getDoctype, "0");
        }
        lqw.eq(BankRemittanceRec::getITMDIR, 2);

        Page<BankRemittanceRecVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<BankRemittanceRecVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<BankRemittanceRecVo> queryList(BankRemittanceRecBo bo) {
        LambdaQueryWrapper<BankRemittanceRec> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BankRemittanceRec> buildQueryWrapper(BankRemittanceRecBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BankRemittanceRec> lqw = Wrappers.lambdaQuery();

        lqw.like(StringUtils.isNotEmpty(bo.getACTNAM()), BankRemittanceRec::getACTNAM, bo.getACTNAM());
        lqw.like(StringUtils.isNotEmpty(bo.getACTNBR()), BankRemittanceRec::getACTNBR, bo.getACTNBR());
        lqw.like(StringUtils.isNotEmpty(bo.getBNKFLW()), BankRemittanceRec::getBNKFLW, bo.getBNKFLW());
        lqw.like(StringUtils.isNotEmpty(bo.getOTHACT()), BankRemittanceRec::getOTHACT, bo.getOTHACT());
        lqw.like(StringUtils.isNotEmpty(bo.getOTHNAM()), BankRemittanceRec::getOTHNAM, bo.getOTHNAM());
        lqw.like(StringUtils.isNotEmpty(bo.getOTHOPN()), BankRemittanceRec::getOTHOPN, bo.getOTHOPN());
        lqw.like(StringUtils.isNotEmpty(bo.getSetno()), BankRemittanceRec::getSetno, bo.getSetno());
        lqw.like(StringUtils.isNotEmpty(bo.getNUSAGE()), BankRemittanceRec::getNUSAGE, bo.getNUSAGE());
        lqw.eq(StringUtils.isNotEmpty(bo.getConamejc()), BankRemittanceRec::getConamejc, bo.getConamejc());
        lqw.eq(StringUtils.isNotEmpty(bo.getCCYNBR()), BankRemittanceRec::getCCYNBR, bo.getCCYNBR());
        lqw.eq(StrUtil.isNotBlank(bo.getDoctype()) && !StrUtil.equals(bo.getDoctype(), "99"), BankRemittanceRec::getDoctype, Convert.toStr(bo.getDoctype()));
        lqw.between(params.get("beginBNKTIM") != null && params.get("endBNKTIM") != null,
            BankRemittanceRec::getBNKTIM, params.get("beginBNKTIM"), StrUtil.format("{} 23:59:59",params.get("endBNKTIM")));
        lqw.ge(bo.getBeginTRSBAL() != null && bo.getBeginTRSBAL() != 0, BankRemittanceRec::getTRSBAL, bo.getBeginTRSBAL());
        lqw.le(bo.getEndToTRSBAL() != null && bo.getEndToTRSBAL() != 0, BankRemittanceRec::getTRSBAL, bo.getEndToTRSBAL());

        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(BankRemittanceRecBo bo) {
        BankRemittanceRec add = MapstructUtils.convert(bo, BankRemittanceRec.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag && add != null) {
            bo.setORISEQ(add.getORISEQ());
        }
        return flag;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(BankRemittanceRecBo bo) {
        BankRemittanceRec update = MapstructUtils.convert(bo, BankRemittanceRec.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BankRemittanceRec entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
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

    @Override
    public void gen(BankRemittanceRecGenBo bo) {
        //
        JSONArray selectRow = bo.getSelectRow();
        if (CollUtil.isEmpty(selectRow)) {
            throw new ServiceException("请选择要生成水单的行");
        }
        //循环selectRow
        List<String> errorList = new ArrayList<>();
        for (Object obj : selectRow) {
            JSONObject jsonObject = (JSONObject) obj;
            BankRemittanceRec bankRemittanceRec = getOne(
                Wrappers.lambdaQuery(BankRemittanceRec.class)
                    .eq(BankRemittanceRec::getORISEQ, jsonObject.getStr("oriseq"))
            );
            if (Objects.isNull(bankRemittanceRec)) {
                errorList.add(StrUtil.format("银行流水号：{} 错误信息：{}",jsonObject.getStr("oriseq"),"对账单不存在"));
                continue;
//                throw new ServiceException("对账单不存在");
            }
            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("ORISEQ", jsonObject.getStr("oriseq"));
            paramMap.put("rmbRate", Convert.toDouble(bo.getRmbRate()));
            paramMap.put("usdRate", Convert.toDouble(bo.getUsdRate()));
            paramMap.put("BNKFLW", bankRemittanceRec.getBNKFLW());
            paramMap.put("empId", LoginHelper.isSuperAdmin() ? 1988L : LoginHelper.getLoginUser().getEmployeeid());
            Map<String, Object> resultMap = baseMapper.gen(paramMap);
            if (MapUtil.getInt(resultMap, "var_flag") != 1) {
                errorList.add(StrUtil.format("银行流水号：{} 错误信息：{}",jsonObject.getStr("oriseq"),MapUtil.getStr(resultMap, "var_msg")));
//                throw new ServiceException(MapUtil.getStr(resultMap, "var_msg"));
            }
        }


        if (CollUtil.isNotEmpty(errorList)) {
            //将错误信息进行拼接，并插入换行符
            String errorMsg = CollUtil.join(errorList, "\n");
            throw new ServiceException("以下对账单生成失败：\n" + errorMsg);
        }


    }

}
