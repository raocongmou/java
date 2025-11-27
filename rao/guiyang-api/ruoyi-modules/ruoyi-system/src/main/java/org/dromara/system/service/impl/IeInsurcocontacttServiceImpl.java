package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeInsurcocontacttBo;
import org.dromara.system.domain.vo.IeInsurcocontacttVo;
import org.dromara.system.domain.IeInsurcocontactt;
import org.dromara.system.mapper.IeInsurcocontacttMapper;
import org.dromara.system.service.IIeInsurcocontacttService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 保险公司联系人Service业务层处理
 *
 * @author skype
 * @date 2025-03-11
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInsurcocontacttServiceImpl extends ServiceImpl<IeInsurcocontacttMapper, IeInsurcocontactt> implements IIeInsurcocontacttService {

    private final IeInsurcocontacttMapper baseMapper;

    /**
     * 查询保险公司联系人
     *
     * @param PreferOrder 主键
     * @return 保险公司联系人
     */
    @Override
    public IeInsurcocontacttVo queryById(Long PreferOrder) {
        return baseMapper.selectVoById(PreferOrder);
    }

    /**
     * 分页查询保险公司联系人列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 保险公司联系人分页列表
     */
    @Override
    public TableDataInfo<IeInsurcocontacttVo> queryPageList(IeInsurcocontacttBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInsurcocontactt> lqw = buildQueryWrapper(bo);
        Page<IeInsurcocontacttVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInsurcocontacttVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的保险公司联系人列表
     *
     * @param bo 查询条件
     * @return 保险公司联系人列表
     */
    @Override
    public List<IeInsurcocontacttVo> queryList(IeInsurcocontacttBo bo) {
        LambdaQueryWrapper<IeInsurcocontactt> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInsurcocontactt> buildQueryWrapper(IeInsurcocontacttBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInsurcocontactt> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPreferOrder() != null, IeInsurcocontactt::getPreferOrder, bo.getPreferOrder());
        lqw.eq(StringUtils.isNotBlank(bo.getInsurCoNo()), IeInsurcocontactt::getInsurCoNo, bo.getInsurCoNo());
        lqw.like(StringUtils.isNotBlank(bo.getName()), IeInsurcocontactt::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), IeInsurcocontactt::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), IeInsurcocontactt::getAddr, bo.getAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IeInsurcocontactt::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), IeInsurcocontactt::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), IeInsurcocontactt::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getMobilPhone()), IeInsurcocontactt::getMobilPhone, bo.getMobilPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getBP()), IeInsurcocontactt::getBP, bo.getBP());
        return lqw;
    }

    /**
     * 新增保险公司联系人
     *
     * @param bo 保险公司联系人
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInsurcocontacttBo bo) {
        IeInsurcocontactt add = MapstructUtils.convert(bo, IeInsurcocontactt.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPreferOrder(add.getPreferOrder());
        }
        return flag;
    }

    /**
     * 修改保险公司联系人
     *
     * @param bo 保险公司联系人
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInsurcocontacttBo bo) {
        IeInsurcocontactt update = MapstructUtils.convert(bo, IeInsurcocontactt.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInsurcocontactt entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除保险公司联系人信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IeInsurcocontacttBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IeInsurcocontacttBo> IeInsurcocontacttBos) {
        List<IeInsurcocontactt> IeInsurcocontactts = MapstructUtils.convert(IeInsurcocontacttBos, IeInsurcocontactt.class);
        return baseMapper.saveBatchCom(IeInsurcocontactts);
    }

    @Override
    public boolean updateBatch(List<IeInsurcocontacttBo> IeInsurcocontacttBos) {
        List<IeInsurcocontactt> IeInsurcocontactts = MapstructUtils.convert(IeInsurcocontacttBos, IeInsurcocontactt.class);
        return baseMapper.updateBatchById(IeInsurcocontactts);
    }
}
