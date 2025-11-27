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
import org.dromara.system.domain.IeBanks;
import org.dromara.system.domain.bo.IeBanksBo;
import org.dromara.system.domain.vo.IeBanksVo;
import org.dromara.system.mapper.IeBanksMapper;
import org.dromara.system.service.IIeBanksService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 多账户Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-28
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IeBanksServiceImpl extends ServiceImpl<IeBanksMapper, IeBanks> implements IIeBanksService {

    private final IeBanksMapper baseMapper;

    /**
     * 查询多账户
     *
     * @param BandNo 主键
     * @return 多账户
     */
    @Override
    public IeBanksVo queryById(Long BandNo){
        IeBanksVo ieBanksVo = baseMapper.selectVoById(BandNo);
        CommTools.clearStrBlankone(ieBanksVo);
        return ieBanksVo;
    }

    /**
     * 分页查询多账户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 多账户分页列表
     */
    @Override
    public TableDataInfo<IeBanksVo> queryPageList(IeBanksBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeBanks> lqw = buildQueryWrapper(bo);
        Page<IeBanksVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeBanksVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的多账户列表
     *
     * @param bo 查询条件
     * @return 多账户列表
     */
    @Override
    public List<IeBanksVo> queryList(IeBanksBo bo) {
        LambdaQueryWrapper<IeBanks> lqw = buildQueryWrapper(bo);
        List<IeBanksVo> ieBanksVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(ieBanksVos);
        return ieBanksVos;
    }

    private LambdaQueryWrapper<IeBanks> buildQueryWrapper(IeBanksBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeBanks> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getBandNo() != null, IeBanks::getBandNo, bo.getBandNo());
        lqw.like(StringUtils.isNotBlank(bo.getAccountNo()), IeBanks::getAccountNo, bo.getAccountNo());
        lqw.like(StringUtils.isNotBlank(bo.getBankName()), IeBanks::getBankName, bo.getBankName());
        lqw.eq(StringUtils.isNotBlank(bo.getBanknum()), IeBanks::getBanknum, bo.getBanknum());
        lqw.eq(StringUtils.isNotBlank(bo.getOwnbank()), IeBanks::getOwnbank, bo.getOwnbank());
        return lqw;
    }

    /**
     * 新增多账户
     *
     * @param bo 多账户
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeBanksBo bo) {
        IeBanks add = MapstructUtils.convert(bo, IeBanks.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setBandNo(add.getBandNo());
        }
        return flag;
    }

    /**
     * 修改多账户
     *
     * @param bo 多账户
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeBanksBo bo) {
        IeBanks update = MapstructUtils.convert(bo, IeBanks.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeBanks entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除多账户信息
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
     * @param IeBanksBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeBanksBo> IeBanksBos) {
        List<IeBanks> IeBankss = BeanUtil.copyToList(IeBanksBos, IeBanks.class);
        return baseMapper.saveBatchCom(IeBankss);
    }
}
