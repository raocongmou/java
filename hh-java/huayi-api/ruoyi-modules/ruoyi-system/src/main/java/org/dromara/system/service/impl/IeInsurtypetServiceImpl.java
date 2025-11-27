package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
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
import org.dromara.system.domain.IeInsurtypet;
import org.dromara.system.domain.bo.IeInsurtypetBo;
import org.dromara.system.domain.vo.IeInsurtypetVo;
import org.dromara.system.mapper.IeInsurtypetMapper;
import org.dromara.system.service.IIeInsurtypetService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 保险险种管理Service业务层处理
 *
 * @author skype
 * @date 2025-03-11
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeInsurtypetServiceImpl extends ServiceImpl<IeInsurtypetMapper, IeInsurtypet> implements IIeInsurtypetService {

    private final IeInsurtypetMapper baseMapper;

    /**
     * 查询保险险种管理
     *
     * @param InsurType 主键
     * @return 保险险种管理
     */
    @Override
    public IeInsurtypetVo queryById(String InsurType){
        return baseMapper.selectVoById(InsurType);
    }

    /**
     * 分页查询保险险种管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险险种管理分页列表
     */
    @Override
    public TableDataInfo<IeInsurtypetVo> queryPageList(IeInsurtypetBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInsurtypet> lqw = buildQueryWrapper(bo);
        Page<IeInsurtypetVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInsurtypetVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的保险险种管理列表
     *
     * @param bo 查询条件
     * @return 保险险种管理列表
     */
    @Override
    public List<IeInsurtypetVo> queryList(IeInsurtypetBo bo) {
        LambdaQueryWrapper<IeInsurtypet> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInsurtypet> buildQueryWrapper(IeInsurtypetBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInsurtypet> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getInsurType()), IeInsurtypet::getInsurType, bo.getInsurType());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurTypNameC()), IeInsurtypet::getInsurTypNameC, bo.getInsurTypNameC());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurTypNameE()), IeInsurtypet::getInsurTypNameE, bo.getInsurTypNameE());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurTermC()), IeInsurtypet::getInsurTermC, bo.getInsurTermC());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurTermE()), IeInsurtypet::getInsurTermE, bo.getInsurTermE());
        return lqw;
    }

    /**
     * 新增保险险种管理
     *
     * @param bo 保险险种管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInsurtypetBo bo) {
        IeInsurtypet add = MapstructUtils.convert(bo, IeInsurtypet.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setInsurType(add.getInsurType());
        }
        return flag;
    }

    /**
     * 修改保险险种管理
     *
     * @param bo 保险险种管理
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInsurtypetBo bo) {
        IeInsurtypet update = MapstructUtils.convert(bo, IeInsurtypet.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInsurtypet entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除保险险种管理信息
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
     * @param IeInsurtypetBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeInsurtypetBo> IeInsurtypetBos) {
        List<IeInsurtypet> IeInsurtypets = BeanUtil.copyToList(IeInsurtypetBos, IeInsurtypet.class);
        return baseMapper.saveBatchCom(IeInsurtypets);
    }
}
