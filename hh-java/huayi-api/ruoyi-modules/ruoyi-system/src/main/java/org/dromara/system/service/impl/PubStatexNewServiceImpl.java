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
import org.dromara.system.domain.PubStatexNew;
import org.dromara.system.domain.bo.PubStatexNewBo;
import org.dromara.system.domain.vo.PubStatexNewVo;
import org.dromara.system.mapper.PubStatexNewMapper;
import org.dromara.system.service.IPubStatexNewService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内省信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-06-26
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubStatexNewServiceImpl extends ServiceImpl<PubStatexNewMapper, PubStatexNew> implements IPubStatexNewService {

    private final PubStatexNewMapper baseMapper;

    /**
     * 查询国内省信息
     *
     * @param StateID 主键
     * @return 国内省信息
     */
    @Override
    public PubStatexNewVo queryById(Long StateID){
        return baseMapper.selectVoById(StateID);
    }

    /**
     * 分页查询国内省信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内省信息分页列表
     */
    @Override
    public TableDataInfo<PubStatexNewVo> queryPageList(PubStatexNewBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubStatexNew> lqw = buildQueryWrapper(bo);
        Page<PubStatexNewVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<PubStatexNewVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内省信息列表
     *
     * @param bo 查询条件
     * @return 国内省信息列表
     */
    @Override
    public List<PubStatexNewVo> queryList(PubStatexNewBo bo) {
        LambdaQueryWrapper<PubStatexNew> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubStatexNew> buildQueryWrapper(PubStatexNewBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubStatexNew> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getStateID() != null, PubStatexNew::getStateID, bo.getStateID());
        lqw.like(StringUtils.isNotBlank(bo.getStateName()), PubStatexNew::getStateName, bo.getStateName());
        return lqw;
    }

    /**
     * 新增国内省信息
     *
     * @param bo 国内省信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubStatexNewBo bo) {
        PubStatexNew add = MapstructUtils.convert(bo, PubStatexNew.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setStateID(add.getStateID());
        }
        return flag;
    }

    /**
     * 修改国内省信息
     *
     * @param bo 国内省信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubStatexNewBo bo) {
        PubStatexNew update = MapstructUtils.convert(bo, PubStatexNew.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubStatexNew entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内省信息信息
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
     * @param PubStatexNewBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubStatexNewBo> PubStatexNewBos) {
        List<PubStatexNew> PubStatexNews = BeanUtil.copyToList(PubStatexNewBos, PubStatexNew.class);
        return baseMapper.saveBatchCom(PubStatexNews);
    }
}
