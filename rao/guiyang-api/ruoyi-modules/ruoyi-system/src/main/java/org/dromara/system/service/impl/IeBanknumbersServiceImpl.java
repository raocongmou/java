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
import org.dromara.common.tenant.helper.TenantHelper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeBanknumbersBo;
import org.dromara.system.domain.vo.IeBanknumbersVo;
import org.dromara.system.domain.IeBanknumbers;
import org.dromara.system.mapper.IeBanknumbersMapper;
import org.dromara.system.service.IIeBanknumbersService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 开户行Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-28
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeBanknumbersServiceImpl extends ServiceImpl<IeBanknumbersMapper, IeBanknumbers> implements IIeBanknumbersService {

    private final IeBanknumbersMapper baseMapper;

    /**
     * 查询开户行
     *
     * @param pkid 主键
     * @return 开户行
     */
    @Override
    public IeBanknumbersVo queryById(Long pkid){
        IeBanknumbersVo ieBanknumbersVo = baseMapper.selectVoById(pkid);
        CommTools.clearStrBlankone(ieBanknumbersVo);
        return ieBanknumbersVo;
    }

    /**
     * 分页查询开户行列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 开户行分页列表
     */
    @Override
    public TableDataInfo<IeBanknumbersVo> queryPageList(IeBanknumbersBo bo, PageQuery pageQuery) {
        Page<IeBanknumbersVo> res = TenantHelper.ignore(() -> {
            LambdaQueryWrapper<IeBanknumbers> lqw = buildQueryWrapper(bo);
            Page<IeBanknumbersVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
            List<IeBanknumbersVo> listre = result.getRecords();
            //去除字符串属性的前后空格
            CommTools.clearStrBlank(listre);
            return result;
        });

        return TableDataInfo.build(res);
    }

    /**
     * 查询符合条件的开户行列表
     *
     * @param bo 查询条件
     * @return 开户行列表
     */
    @Override
    public List<IeBanknumbersVo> queryList(IeBanknumbersBo bo) {
        LambdaQueryWrapper<IeBanknumbers> lqw = buildQueryWrapper(bo);
        List<IeBanknumbersVo> ieBanknumbersVos = baseMapper.selectVoList(lqw);
        CommTools.clearStrBlank(ieBanknumbersVos);
        return ieBanknumbersVos;
    }

    private LambdaQueryWrapper<IeBanknumbers> buildQueryWrapper(IeBanknumbersBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeBanknumbers> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeBanknumbers::getPkid, bo.getPkid());
        lqw.like(StringUtils.isNotBlank(bo.getBankname()), IeBanknumbers::getBankname, bo.getBankname());
        lqw.eq(StringUtils.isNotBlank(bo.getBanknum()), IeBanknumbers::getBanknum, bo.getBanknum());
        lqw.eq(bo.getInputdate() != null, IeBanknumbers::getInputdate, bo.getInputdate());
        lqw.eq(bo.getEmpid() != null, IeBanknumbers::getEmpid, bo.getEmpid());
        lqw.eq(bo.getUseflag() != null, IeBanknumbers::getUseflag, bo.getUseflag());
        return lqw;
    }

    /**
     * 新增开户行
     *
     * @param bo 开户行
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeBanknumbersBo bo) {
        IeBanknumbers add = MapstructUtils.convert(bo, IeBanknumbers.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改开户行
     *
     * @param bo 开户行
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeBanknumbersBo bo) {
        IeBanknumbers update = MapstructUtils.convert(bo, IeBanknumbers.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeBanknumbers entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除开户行信息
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
     * @param IeBanknumbersBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeBanknumbersBo> IeBanknumbersBos) {
        List<IeBanknumbers> IeBanknumberss = BeanUtil.copyToList(IeBanknumbersBos, IeBanknumbers.class);
        return baseMapper.saveBatchCom(IeBanknumberss);
    }
}
