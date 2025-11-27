package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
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
import org.dromara.system.domain.IeNegotbank;
import org.dromara.system.domain.IeTable3x;
import org.dromara.system.domain.bo.IeNegotbankBo;
import org.dromara.system.domain.vo.IeNegotbankVo;
import org.dromara.system.mapper.IeNegotbankMapper;
import org.dromara.system.service.IIeNegotbankService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-27
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeNegotbankServiceImpl extends ServiceImpl<IeNegotbankMapper, IeNegotbank> implements IIeNegotbankService {

    private final IeNegotbankMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param NegoBankAbb 主键
     * @return 【请填写功能名称】
     */
    @Override
    public IeNegotbankVo queryById(String NegoBankAbb){
        return baseMapper.selectVoById(NegoBankAbb);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<IeNegotbankVo> queryPageList(IeNegotbankBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeNegotbank> lqw = buildQueryWrapper(bo);
        Page<IeNegotbankVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeNegotbankVo> listre = result.getRecords();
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
    public List<IeNegotbankVo> queryList(IeNegotbankBo bo) {
        LambdaQueryWrapper<IeNegotbank> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeNegotbank> buildQueryWrapper(IeNegotbankBo bo) {
        Map<String, Object> params = bo.getParams();
        String keywords = bo.getKeywords();
        LambdaQueryWrapper<IeNegotbank> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getNegoBankAbb()), IeNegotbank::getNegoBankAbb, bo.getNegoBankAbb());
        lqw.eq(StringUtils.isNotBlank(bo.getKembm()), IeNegotbank::getKembm, bo.getKembm());
        lqw.eq(StringUtils.isNotBlank(bo.getNegoBankNameC()), IeNegotbank::getNegoBankNameC, bo.getNegoBankNameC());
        lqw.eq(StringUtils.isNotBlank(bo.getNegoBankNameE()), IeNegotbank::getNegoBankNameE, bo.getNegoBankNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getUsageFlag()), IeNegotbank::getUsageFlag, bo.getUsageFlag());
        lqw.eq(bo.getCriditSum() != null, IeNegotbank::getCriditSum, bo.getCriditSum());
        lqw.eq(StringUtils.isNotBlank(bo.getCSflag()), IeNegotbank::getCSflag, bo.getCSflag());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnbank()), IeNegotbank::getOwnbank, bo.getOwnbank());
        lqw.and(StringUtils.isNotBlank(keywords), wrapper -> {
            wrapper.like(IeNegotbank::getNegoBankNameC, keywords)
                .or()
                .like(IeNegotbank::getAccountNo, keywords);
        });
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeNegotbankBo bo) {
        IeNegotbank add = MapstructUtils.convert(bo, IeNegotbank.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setNegoBankAbb(add.getNegoBankAbb());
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
    public Boolean updateByBo(IeNegotbankBo bo) {
        IeNegotbank update = MapstructUtils.convert(bo, IeNegotbank.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeNegotbank entity){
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

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeNegotbankBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeNegotbankBo> IeNegotbankBos) {
        List<IeNegotbank> IeNegotbanks = BeanUtil.copyToList(IeNegotbankBos, IeNegotbank.class);
        return baseMapper.saveBatchCom(IeNegotbanks);
    }
}
