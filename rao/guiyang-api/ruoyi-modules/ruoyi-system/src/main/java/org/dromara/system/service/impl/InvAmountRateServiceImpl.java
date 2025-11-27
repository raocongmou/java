package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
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
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.InvAmountRateBo;
import org.dromara.system.domain.vo.InvAmountRateVo;
import org.dromara.system.domain.InvAmountRate;
import org.dromara.system.mapper.invAmountRateMapper;
import org.dromara.system.service.IInvAmountRateService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 货物资金比Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-28
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class InvAmountRateServiceImpl extends ServiceImpl<invAmountRateMapper, InvAmountRate> implements IInvAmountRateService {

    private final invAmountRateMapper baseMapper;

    /**
     * 查询货物资金比
     *
     * @param id 主键
     * @return 货物资金比
     */
    @Override
    public InvAmountRateVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询货物资金比列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 货物资金比分页列表
     */
    @Override
    public TableDataInfo<InvAmountRateVo> queryPageList(InvAmountRateBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<InvAmountRate> lqw = buildQueryWrapper(bo);
        Page<InvAmountRateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<InvAmountRateVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的货物资金比列表
     *
     * @param bo 查询条件
     * @return 货物资金比列表
     */
    @Override
    public List<InvAmountRateVo> queryList(InvAmountRateBo bo) {
        LambdaQueryWrapper<InvAmountRate> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<InvAmountRate> buildQueryWrapper(InvAmountRateBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<InvAmountRate> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, InvAmountRate::getId, bo.getId());
        lqw.eq(StringUtils.isNotBlank(bo.getClientId()), InvAmountRate::getClientId, bo.getClientId());
        lqw.eq(StringUtils.isNotBlank(bo.getClientKey()), InvAmountRate::getClientKey, bo.getClientKey());
        lqw.eq(StringUtils.isNotBlank(bo.getClientSecret()), InvAmountRate::getClientSecret, bo.getClientSecret());
        lqw.eq(StringUtils.isNotBlank(bo.getGrantType()), InvAmountRate::getGrantType, bo.getGrantType());
        lqw.eq(StringUtils.isNotBlank(bo.getDeviceType()), InvAmountRate::getDeviceType, bo.getDeviceType());
        lqw.eq(bo.getActiveTimeout() != null, InvAmountRate::getActiveTimeout, bo.getActiveTimeout());
        lqw.eq(bo.getTimeout() != null, InvAmountRate::getTimeout, bo.getTimeout());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), InvAmountRate::getStatus, bo.getStatus());

        return lqw;
    }

    /**
     * 新增货物资金比
     *
     * @param bo 货物资金比
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(InvAmountRateBo bo) {
        InvAmountRate add = MapstructUtils.convert(bo, InvAmountRate.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改货物资金比
     *
     * @param bo 货物资金比
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(InvAmountRateBo bo) {
        InvAmountRate update = MapstructUtils.convert(bo, InvAmountRate.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(InvAmountRate entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除货物资金比信息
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
     * @param InvAmountRateBos
     * @return
    */
    @Override
    public boolean insertBatch(List<InvAmountRateBo> InvAmountRateBos) {
        List<InvAmountRate> InvAmountRates = BeanUtil.copyToList(InvAmountRateBos, InvAmountRate.class);
        return baseMapper.saveBatchCom(InvAmountRates);
    }

    /**
     * 查询货物资金比列表 - 业务部tab
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<JSONObject> queryYewu(JSONObject bo, PageQuery pageQuery) {
        String startdate = bo.getStr("startdate");
        if (StrUtil.isBlank(startdate)){
            //等于当月
            startdate = "202001";
        }
        String enddate = bo.getStr("enddate");
        if (StrUtil.isBlank(enddate)){
            //等于当月
            enddate = DateUtil.format(new Date(), "yyyyMM");

        }
        Long deptid = bo.getLong("deptid");
        Long employeeid = LoginHelper.getLoginUser().getEmployeeid();
        Page<JSONObject> res = baseMapper.queryYewu(startdate, enddate, deptid, employeeid, pageQuery.build());
        return TableDataInfo.build(res);
    }

    /**
     * 查询货物资金比列表 - 客户tab
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<JSONObject> queryKehu(JSONObject bo, PageQuery pageQuery) {
        String startdate = bo.getStr("startdate");
        if (StrUtil.isBlank(startdate)){
            startdate = "202001";
        }
        String enddate = bo.getStr("enddate");
        if (StrUtil.isBlank(enddate)){
            //等于当月
            enddate = DateUtil.format(new Date(), "yyyyMM");

        }
        Long employeeid = bo.getLong("employeeid");
        Long empid = LoginHelper.getLoginUser().getEmployeeid();
        Page<JSONObject> res = baseMapper.queryKehu(startdate, enddate, employeeid, empid, pageQuery.build());
        return TableDataInfo.build(res);
    }
}
