package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.PubDatashares;
import org.dromara.system.domain.bo.PubDatasharesBo;
import org.dromara.system.domain.vo.PubDatasharesVo;
import org.dromara.system.mapper.PubDatasharesMapper;
import org.dromara.system.service.IPubDatasharesService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 数据共享Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-03
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubDatasharesServiceImpl extends ServiceImpl<PubDatasharesMapper, PubDatashares> implements IPubDatasharesService {

    private final PubDatasharesMapper baseMapper;
    private final CommFuncServiceImpl commFuncService;

    /**
     * 查询数据共享
     *
     * @param datashareid 主键
     * @return 数据共享
     */
    @Override
    public PubDatasharesVo queryById(Long datashareid){
        return baseMapper.selectVoById(datashareid);
    }

    /**
     * 分页查询数据共享列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据共享分页列表
     */
    @Override
    public TableDataInfo<PubDatasharesVo> queryPageList(PubDatasharesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubDatashares> lqw = buildQueryWrapper(bo);
        Page<PubDatasharesVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        List<PubDatasharesVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的数据共享列表
     *
     * @param bo 查询条件
     * @return 数据共享列表
     */
    @Override
    public List<PubDatasharesVo> queryList(PubDatasharesBo bo) {
        LambdaQueryWrapper<PubDatashares> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubDatashares> buildQueryWrapper(PubDatasharesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubDatashares> lqw = Wrappers.lambdaQuery();
        lqw.eq(ObjectUtil.isNotEmpty(bo.getObjectno()),PubDatashares::getObjectno, bo.getObjectno());
//        lqw.eq(ObjectUtil.isNotEmpty(bo.getSharegrpid()),PubDatashares::getSharegrpid, bo.getSharegrpid());
        lqw.apply(ObjectUtil.isNotEmpty(bo.getSharegrpid()),"p.sharegrpid = {0}",bo.getSharegrpid());
        lqw.eq(ObjectUtil.isNotEmpty(bo.getSharingmanid()),PubDatashares::getSharingmanid, bo.getSharingmanid());
        return lqw;
    }

    /**
     * 新增数据共享
     *
     * @param bo 数据共享
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubDatasharesBo bo) {
        PubDatashares add = MapstructUtils.convert(bo, PubDatashares.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if ( ObjectUtil.isNotEmpty(add.getDatashareid())) {
            bo.setDatashareid(add.getDatashareid());
        }
        commFuncService.refreshDataShare(Convert.toInt(add.getDatashareid()));
        return flag;
    }

    /**
     * 修改数据共享
     *
     * @param bo 数据共享
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubDatasharesBo bo) {
        PubDatashares update = MapstructUtils.convert(bo, PubDatashares.class);
        validEntityBeforeSave(update);
        boolean b = baseMapper.updateById(update) > 0;
        commFuncService.refreshDataShare(Convert.toInt(bo.getDatashareid()));
        return b;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubDatashares entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除数据共享信息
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
        boolean b = baseMapper.deleteByIds(ids) > 0;
        //循环执行
        for (Long id : ids) {
            commFuncService.refreshDataShare(Convert.toInt(id));
        }
        return b;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param PubDatasharesBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubDatasharesBo> PubDatasharesBos) {
        List<PubDatashares> PubDatasharess = BeanUtil.copyToList(PubDatasharesBos, PubDatashares.class);
        return baseMapper.saveBatchCom(PubDatasharess);
    }




}
