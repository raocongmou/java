package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.PubDatasharegrpm;
import org.dromara.system.domain.bo.PubDatasharegrpBo;
import org.dromara.system.domain.bo.PubDatasharegrpmBo;
import org.dromara.system.domain.vo.PubDatasharegrpmVo;
import org.dromara.system.mapper.PubDatasharegrpmMapper;
import org.dromara.system.service.IPubDatasharegrpmService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 共享组明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-26
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubDatasharegrpmServiceImpl extends ServiceImpl<PubDatasharegrpmMapper, PubDatasharegrpm> implements IPubDatasharegrpmService {

    private final PubDatasharegrpmMapper baseMapper;

    /**
     * 查询共享组明细
     *
     * @param sharegrpid 主键
     * @return 共享组明细
     */
    @Override
    public PubDatasharegrpmVo queryById(Long sharegrpid){
        return baseMapper.selectVoById(sharegrpid);
    }

    /**
     * 分页查询共享组明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 共享组明细分页列表
     */
    @Override
    public TableDataInfo<PubDatasharegrpmVo> queryPageList(PubDatasharegrpmBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubDatasharegrpm> lqw = buildQueryWrapper(bo);
        Page<PubDatasharegrpmVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        List<PubDatasharegrpmVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的共享组明细列表
     *
     * @param bo 查询条件
     * @return 共享组明细列表
     */
    @Override
    public List<PubDatasharegrpmVo> queryList(PubDatasharegrpmBo bo) {
        LambdaQueryWrapper<PubDatasharegrpm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubDatasharegrpm> buildQueryWrapper(PubDatasharegrpmBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubDatasharegrpm> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getSharegrpid() != null, PubDatasharegrpm::getSharegrpid, bo.getSharegrpid());
        lqw.eq(bo.getSharedmanid() != null, PubDatasharegrpm::getSharedmanid, bo.getSharedmanid());
        lqw.eq(StringUtils.isNotBlank(bo.getControl()), PubDatasharegrpm::getControl, bo.getControl());
        return lqw;
    }

    /**
     * 新增共享组明细
     *
     * @param bo 共享组明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubDatasharegrpmBo bo) {
        PubDatasharegrpm add = MapstructUtils.convert(bo, PubDatasharegrpm.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setSharegrpid(add.getSharegrpid());
        }
        return flag;
    }

    /**
     * 修改共享组明细
     *
     * @param bo 共享组明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubDatasharegrpmBo bo) {
        PubDatasharegrpm update = MapstructUtils.convert(bo, PubDatasharegrpm.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubDatasharegrpm entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除共享组明细信息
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
        LambdaUpdateWrapper<PubDatasharegrpm> luw = Wrappers.lambdaUpdate(PubDatasharegrpm.class);
        luw.in(PubDatasharegrpm::getSharegrpid, ids);
        baseMapper.delete(luw);
        return true;
//        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入
     * @param PubDatasharegrpmBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubDatasharegrpmBo> PubDatasharegrpmBos) {
        List<PubDatasharegrpm> PubDatasharegrpms = BeanUtil.copyToList(PubDatasharegrpmBos, PubDatasharegrpm.class);
        return baseMapper.insertBatch(PubDatasharegrpms);
//        return baseMapper.saveBatchCom(PubDatasharegrpms);
    }

    /**
     * 根据共享组 获取成员信息列表
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<PubDatasharegrpmVo> emplistForgxzu(PubDatasharegrpBo bo, PageQuery pageQuery) {
        PubDatasharegrpmBo mbo = new PubDatasharegrpmBo();
        mbo.setSharegrpid(bo.getSharegrpid());
        TableDataInfo<PubDatasharegrpmVo> pubDatasharegrpmVoTableDataInfo = this.queryPageList(mbo, pageQuery);
        return pubDatasharegrpmVoTableDataInfo;
    }

    /**
     * 编辑
     * @param params
     * @param pubDatasharegrpBo
     */
    @Override
    public void edit(JSONObject params, PubDatasharegrpBo pubDatasharegrpBo) {
        this.addBatch(params, pubDatasharegrpBo);
        this.removeBatch(params);

    }

    @Override
    public void removeBatch(JSONObject params) {
        List<PubDatasharegrpmBo> pubDatasharegrpmBosRemove = BeanUtil.copyToList(params.getJSONObject("pubDatasharegrpm").getJSONArray("removeRecords"), PubDatasharegrpmBo.class);
        if (CollUtil.isNotEmpty(pubDatasharegrpmBosRemove)){
            //循环删除
            CollUtil.map(pubDatasharegrpmBosRemove, obj -> {
                LambdaUpdateWrapper<PubDatasharegrpm> luw = Wrappers.lambdaUpdate(PubDatasharegrpm.class);
                luw.eq(PubDatasharegrpm::getSharegrpid, obj.getSharegrpid());
                luw.eq(PubDatasharegrpm::getSharedmanid, obj.getSharedmanid());
                baseMapper.delete(luw);
                return obj;
            },true);
        }
    }

    /**
     * 添加
     * @param params
     * @param pubDatasharegrpBo
     */
    @Override
    public void addBatch(JSONObject params, PubDatasharegrpBo pubDatasharegrpBo) {
        List<PubDatasharegrpmBo> pubDatasharegrpmBosInsert = BeanUtil.copyToList(params.getJSONObject("pubDatasharegrpm").getJSONArray("insertRecords"), PubDatasharegrpmBo.class);


        if (CollUtil.isNotEmpty(pubDatasharegrpmBosInsert)){
            CollUtil.map(pubDatasharegrpmBosInsert, obj -> {
                obj.setSharegrpid(pubDatasharegrpBo.getSharegrpid());
                return obj;
            }, false);

            this.insertBatch(pubDatasharegrpmBosInsert);
        }
    }




}
