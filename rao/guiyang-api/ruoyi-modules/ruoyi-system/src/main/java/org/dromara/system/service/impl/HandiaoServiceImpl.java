package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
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
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.IeLcdoc;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.mapper.IeJiesuanSMapper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HandiaoBo;
import org.dromara.system.domain.vo.HandiaoVo;
import org.dromara.system.domain.Handiao;
import org.dromara.system.mapper.HandiaoMapper;
import org.dromara.system.service.IHandiaoService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 函调及代理证管理Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-08
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HandiaoServiceImpl extends ServiceImpl<HandiaoMapper, Handiao> implements IHandiaoService {

    private final HandiaoMapper baseMapper;

    /**
     * 查询函调及代理证管理
     *
     * @param hdid 主键
     * @return 函调及代理证管理
     */
    @Override
    public HandiaoVo queryById(Long hdid){
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);
        LambdaQueryWrapper<Handiao> lqw = Wrappers.lambdaQuery();
        lqw.eq(Handiao::getHdid, hdid);
        Page<HandiaoVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        return result.getRecords().get(0);
//        return baseMapper.selectVoById(hdid);
    }

    /**
     * 分页查询函调及代理证管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 函调及代理证管理分页列表
     */
    @Override
    public TableDataInfo<HandiaoVo> queryPageList(HandiaoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Handiao> lqw = buildQueryWrapper(bo);
        Page<HandiaoVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        List<HandiaoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的函调及代理证管理列表
     *
     * @param bo 查询条件
     * @return 函调及代理证管理列表
     */
    @Override
    public List<HandiaoVo> queryList(HandiaoBo bo) {
        LambdaQueryWrapper<Handiao> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Handiao> buildQueryWrapper(HandiaoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Handiao> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getInvoiceno()), Handiao::getInvoiceno, bo.getInvoiceno());
        lqw.eq(StringUtils.isNotBlank(bo.getBgdh()), Handiao::getBgdh, bo.getBgdh());
        lqw.between(params.get("beginExportDate") != null && params.get("endExportDate") != null,
            Handiao::getExportdate, params.get("beginExportDate"), StrUtil.format("{} 23:59:59",params.get("endExportDate")));
        lqw.eq(ObjectUtil.isNotEmpty(bo.getCurrencycode()), Handiao::getCurrencycode, bo.getCurrencycode());
        lqw.eq(bo.getExchrate()!=null, Handiao::getExchrate, bo.getExchrate());
        lqw.ge(ObjectUtil.isNotEmpty(params.get("beginTotalpricebg")) && Convert.toDouble(params.get("beginTotalpricebg")) > 0, Handiao::getTotalpricebg, Convert.toDouble(params.get("beginTotalpricebg")));
        lqw.le(ObjectUtil.isNotEmpty(params.get("endTotalpricebg")) && Convert.toDouble(params.get("endTotalpricebg")) > 0, Handiao::getTotalpricebg, Convert.toDouble(params.get("endTotalpricebg")));

        lqw.eq(ObjectUtil.isNotEmpty(bo.getHdgc()), Handiao::getHdgc, bo.getHdgc());

        Double beginTotalhdtsje = Convert.toDouble(params.get("beginTotalhdtsje"));
        Double endTotalhdtsje = Convert.toDouble(params.get("endTotalhdtsje"));
        if(ObjectUtil.isNotEmpty(beginTotalhdtsje) || ObjectUtil.isNotEmpty(endTotalhdtsje)){
            if(bo.getType() == null){
                throw new ServiceException("请选择类型");
            }

            if(ObjectUtil.equals(bo.getType(), '0')){
                //函调
                lqw.ge(ObjectUtil.isNotEmpty(beginTotalhdtsje) , Handiao::getHdtsje, beginTotalhdtsje);
                lqw.le(ObjectUtil.isNotEmpty(endTotalhdtsje), Handiao::getHdtsje, endTotalhdtsje);

            } else if (ObjectUtil.equals(bo.getType(), '1')) {
                //代理证
                lqw.ge(ObjectUtil.isNotEmpty(beginTotalhdtsje) , Handiao::getDlztsje, beginTotalhdtsje);
                lqw.le(ObjectUtil.isNotEmpty(endTotalhdtsje), Handiao::getDlztsje, endTotalhdtsje);
            }


        }
        lqw.eq(ObjectUtil.isNotEmpty(bo.getType()), Handiao::getType, bo.getType());
        lqw.between(params.get("begintsrksj") != null && params.get("endtsrksj") != null,
            Handiao::getTsrksj, params.get("begintsrksj"), StrUtil.format("{} 23:59:59",params.get("endtsrksj")));
        lqw.eq(ObjectUtil.isNotEmpty(bo.getEmpId()), Handiao::getEmpId, bo.getEmpId());
        lqw.between(params.get("beginInvoiceDate") != null && params.get("endInvoiceDate") != null,
            Handiao::getInputDate, params.get("beginInvoiceDate"), StrUtil.format("{} 23:59:59",params.get("endInvoiceDate")));
        return lqw;
    }

    /**
     * 新增函调及代理证管理
     *
     * @param bo 函调及代理证管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HandiaoBo bo) {
        Handiao add = MapstructUtils.convert(bo, Handiao.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setHdid(add.getHdid());
        }
        return flag;
    }

    /**
     * 修改函调及代理证管理
     *
     * @param bo 函调及代理证管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HandiaoBo bo) {
        Handiao update = MapstructUtils.convert(bo, Handiao.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Handiao entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除函调及代理证管理信息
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
     * @param HandiaoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HandiaoBo> HandiaoBos) {
        List<Handiao> Handiaos = BeanUtil.copyToList(HandiaoBos, Handiao.class);
        return baseMapper.saveBatchCom(Handiaos);
    }

    /**
     * 选择发票号
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<VIeInvoicesVo> getInvoList(IeInvoicesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvoices> lqw = Wrappers.lambdaQuery();
        lqw.eq(StrUtil.isNotBlank(bo.getInvoiceNo()), IeInvoices::getInvoiceNo, bo.getInvoiceNo());
        lqw.eq(StrUtil.isNotBlank(bo.getCoNameE()), IeInvoices::getCoNameE, bo.getCoNameE());
        lqw.ge(bo.getInvoiceDate() != null, IeInvoices::getInvoiceDate, bo.getInvoiceDate());
        lqw.eq(bo.getEmployeeId() != null, IeInvoices::getEmployeeId, bo.getEmployeeId());
        lqw.eq(bo.getAUDITSTATU() != null, IeInvoices::getAUDITSTATU, bo.getAUDITSTATU());
        lqw.eq(bo.getSTATUS() != null, IeInvoices::getSTATUS, bo.getSTATUS());


        Page<VIeInvoicesVo> invoList = baseMapper.getInvoList(lqw, pageQuery.build());
        CommTools.clearStrBlank(invoList.getRecords());
        return TableDataInfo.build(invoList);
    }
}
