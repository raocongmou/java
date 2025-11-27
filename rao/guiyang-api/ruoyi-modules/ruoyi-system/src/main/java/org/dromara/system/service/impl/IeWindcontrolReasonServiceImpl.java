package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.bo.IeWindcontrolReasonDetailBo;
import org.dromara.system.domain.vo.IeWindcontrolReasonDetailVo;
import org.dromara.system.service.IIeWindcontrolReasonDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeWindcontrolReasonBo;
import org.dromara.system.domain.vo.IeWindcontrolReasonVo;
import org.dromara.system.domain.IeWindcontrolReason;
import org.dromara.system.mapper.IeWindcontrolReasonMapper;
import org.dromara.system.service.IIeWindcontrolReasonService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 风控事由Service业务层处理
 *
 * @author Xsx
 * @date 2025-03-12
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeWindcontrolReasonServiceImpl extends ServiceImpl<IeWindcontrolReasonMapper, IeWindcontrolReason> implements IIeWindcontrolReasonService {

    private final IeWindcontrolReasonMapper baseMapper;

    @Autowired
    private final CommFuncServiceImpl commFuncService;


    @Autowired
    private final IIeWindcontrolReasonDetailService iIeWindcontrolReasonDetailService;


    /**
     * 查询风控事由
     *
     * @param pkid 主键
     * @return 风控事由
     */
    @Override
    public IeWindcontrolReasonVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询风控事由列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风控事由分页列表
     */
    @Override
    public TableDataInfo<IeWindcontrolReasonVo> queryPageList(IeWindcontrolReasonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeWindcontrolReason> lqw = buildQueryWrapper(bo);
        Page<IeWindcontrolReasonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeWindcontrolReasonVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的风控事由列表
     *
     * @param bo 查询条件
     * @return 风控事由列表
     */
    @Override
    public List<IeWindcontrolReasonVo> queryList(IeWindcontrolReasonBo bo) {
        LambdaQueryWrapper<IeWindcontrolReason> lqw = buildQueryWrapper(bo);
        List<IeWindcontrolReasonVo> ieWindcontrolReasonVos = baseMapper.selectVoList(lqw);
        ieWindcontrolReasonVos.forEach(item -> {
            IeWindcontrolReasonDetailBo itemDetailBo = new IeWindcontrolReasonDetailBo();
            itemDetailBo.setFpkid(item.getPkid());
            List<IeWindcontrolReasonDetailVo> ieWindcontrolReasonDetails = iIeWindcontrolReasonDetailService.queryList(itemDetailBo);
            item.setIeWindcontrolReasonDetails(ieWindcontrolReasonDetails);
        });
        return ieWindcontrolReasonVos;
    }

    private LambdaQueryWrapper<IeWindcontrolReason> buildQueryWrapper(IeWindcontrolReasonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeWindcontrolReason> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, IeWindcontrolReason::getPkid, bo.getPkid());
        lqw.eq(bo.getFpkid() != null, IeWindcontrolReason::getFpkid, bo.getFpkid());
        lqw.eq(StringUtils.isNotBlank(bo.getWindcode()), IeWindcontrolReason::getWindcode, bo.getWindcode());
        lqw.eq(StringUtils.isNotBlank(bo.getWindreason()), IeWindcontrolReason::getWindreason, bo.getWindreason());
        lqw.eq(bo.getSysdate() != null, IeWindcontrolReason::getSysdate, bo.getSysdate());
        return lqw;
    }

    /**
     * 新增风控事由
     *
     * @param bo 风控事由
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeWindcontrolReasonBo bo) {
        IeWindcontrolReason add = MapstructUtils.convert(bo, IeWindcontrolReason.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改风控事由
     *
     * @param bo 风控事由
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeWindcontrolReasonBo bo) {
        IeWindcontrolReason update = MapstructUtils.convert(bo, IeWindcontrolReason.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeWindcontrolReason entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除风控事由信息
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
        iIeWindcontrolReasonDetailService.deleteByFpkid(ids);
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeWindcontrolReasonBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeWindcontrolReasonBo> IeWindcontrolReasonBos) {
        IeWindcontrolReasonBos.forEach(item -> {
            if (CollectionUtil.isNotEmpty(item.getIeWindcontrolReasonDetails())) {
                iIeWindcontrolReasonDetailService.insertBatch(item.getIeWindcontrolReasonDetails());
            }
        });
        List<IeWindcontrolReason> IeWindcontrolReasons = BeanUtil.copyToList(IeWindcontrolReasonBos, IeWindcontrolReason.class);
        return baseMapper.saveBatchCom(IeWindcontrolReasons);
    }

    @Override
    public void updateBatch(List<IeWindcontrolReasonBo> updateIeWindcontrolReasons) {
        updateIeWindcontrolReasons.forEach(item -> {

            if(CollectionUtil.isNotEmpty(item.getIeWindcontrolReasonDetails())){
                iIeWindcontrolReasonDetailService.updateBatch(item.getIeWindcontrolReasonDetails());
            }

        });
    }
}
