package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.TsJxhw;
import org.dromara.system.domain.bo.DeclarationMatchListBo;
import org.dromara.system.domain.bo.TsJxhwBo;
import org.dromara.system.domain.dto.QueryId;
import org.dromara.system.domain.vo.TsJxhwVo;
import org.dromara.system.mapper.TsJxhwMapper;
import org.dromara.system.service.ITsJxhwService;
import org.dromara.system.tools.CommTools;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ts_jxhwService业务层处理
 *
 * @author xy
 * @date 2025-05-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class TsJxhwServiceImpl extends ServiceImpl<TsJxhwMapper, TsJxhw> implements ITsJxhwService {

    private final TsJxhwMapper baseMapper;

    /**
     * 查询ts_jxhw
     *
     * @param pkid 主键
     * @return ts_jxhw
     */
    @Override
    public TsJxhwVo queryById(Long pkid) {
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询ts_jxhw列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return ts_jxhw分页列表
     */
    @Override
    public TableDataInfo<TsJxhwVo> queryPageList(TsJxhwBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TsJxhw> lqw = buildQueryWrapper(bo);
        Page<TsJxhwVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<TsJxhwVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的ts_jxhw列表
     *
     * @param bo 查询条件
     * @return ts_jxhw列表
     */
    @Override
    public List<TsJxhwVo> queryList(TsJxhwBo bo) {
        LambdaQueryWrapper<TsJxhw> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TsJxhw> buildQueryWrapper(TsJxhwBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TsJxhw> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, TsJxhw::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getCocode()), TsJxhw::getCocode, bo.getCocode());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), TsJxhw::getTaxno, bo.getTaxno());
        lqw.eq(StringUtils.isNotBlank(bo.getSbym()), TsJxhw::getSbym, bo.getSbym());
        lqw.eq(StringUtils.isNotBlank(bo.getSbpc()), TsJxhw::getSbpc, bo.getSbpc());
        lqw.eq(StringUtils.isNotBlank(bo.getRelno()), TsJxhw::getRelno, bo.getRelno());
        lqw.eq(StringUtils.isNotBlank(bo.getXh()), TsJxhw::getXh, bo.getXh());
        lqw.eq(StringUtils.isNotBlank(bo.getInvno()), TsJxhw::getInvno, bo.getInvno());
        lqw.eq(bo.getInvmid() != null, TsJxhw::getInvmid, bo.getInvmid());
        lqw.eq(StringUtils.isNotBlank(bo.getFpdm()), TsJxhw::getFpdm, bo.getFpdm());
        lqw.eq(StringUtils.isNotBlank(bo.getFpno()), TsJxhw::getFpno, bo.getFpno());
        lqw.eq(StringUtils.isNotBlank(bo.getPoinvno()), TsJxhw::getPoinvno, bo.getPoinvno());
        lqw.eq(StringUtils.isNotBlank(bo.getSz()), TsJxhw::getSz, bo.getSz());
        lqw.eq(StringUtils.isNotBlank(bo.getPingzfl()), TsJxhw::getPingzfl, bo.getPingzfl());
        lqw.eq(bo.getKpdate() != null, TsJxhw::getKpdate, bo.getKpdate());
        lqw.eq(StringUtils.isNotBlank(bo.getGftaxno()), TsJxhw::getGftaxno, bo.getGftaxno());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxcode()), TsJxhw::getTaxcode, bo.getTaxcode());
        lqw.like(StringUtils.isNotBlank(bo.getTaxname()), TsJxhw::getTaxname, bo.getTaxname());
        lqw.eq(StringUtils.isNotBlank(bo.getUnit()), TsJxhw::getUnit, bo.getUnit());
        lqw.eq(bo.getQty() != null, TsJxhw::getQty, bo.getQty());
        lqw.eq(bo.getAmt() != null, TsJxhw::getAmt, bo.getAmt());
        lqw.eq(bo.getSl() != null, TsJxhw::getSl, bo.getSl());
        lqw.eq(bo.getTsl() != null, TsJxhw::getTsl, bo.getTsl());
        lqw.eq(bo.getTsAmt() != null, TsJxhw::getTsAmt, bo.getTsAmt());
        lqw.eq(StringUtils.isNotBlank(bo.getNotes()), TsJxhw::getNotes, bo.getNotes());
        lqw.eq(StringUtils.isNotBlank(bo.getZyfp()), TsJxhw::getZyfp, bo.getZyfp());
        lqw.eq(bo.getHxAmt() != null, TsJxhw::getHxAmt, bo.getHxAmt());
        lqw.eq(bo.getGno() != null, TsJxhw::getGno, bo.getGno());
        lqw.eq(bo.getDetailno() != null, TsJxhw::getDetailno, bo.getDetailno());
        lqw.eq(StringUtils.isNotBlank(bo.getSbym1()), TsJxhw::getSbym1, bo.getSbym1());
        return lqw;
    }

    /**
     * 新增ts_jxhw
     *
     * @param bo ts_jxhw
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TsJxhwBo bo) {
        TsJxhw add = MapstructUtils.convert(bo, TsJxhw.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改ts_jxhw
     *
     * @param bo ts_jxhw
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TsJxhwBo bo) {
        TsJxhw update = MapstructUtils.convert(bo, TsJxhw.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TsJxhw entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除ts_jxhw信息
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
     * @param TsJxhwBos
     * @return
     */
    @Override
    public boolean insertBatch(List<TsJxhwBo> TsJxhwBos) {
        List<TsJxhw> TsJxhws = BeanUtil.copyToList(TsJxhwBos, TsJxhw.class);
        return baseMapper.saveBatchCom(TsJxhws);
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param tsJxhwVos
     * @return
     */
    @Override
    public List<TsJxhwVo> insertOrUpdateBatchVo(List<TsJxhwVo> tsJxhwVos) {
        List<TsJxhw> tsJxhws = BeanUtil.copyToList(tsJxhwVos, TsJxhw.class);
//      不使用批量操作,sqlserver批量插入无法返回主键
        tsJxhws.forEach(this.baseMapper::insertOrUpdate);
        return BeanUtil.copyToList(tsJxhws, TsJxhwVo.class);
    }

    @Override
    public TableDataInfo<TsJxhwVo> queryDeclarationMatchList(DeclarationMatchListBo bo) {
        Page<QueryId> page = new Page<>(bo.getPageNum(), bo.getPageSize());
        Page<QueryId> ids = this.baseMapper.queryDeclarationMatchList(page, bo);
        if (CollectionUtils.isEmpty(ids.getRecords())) {
            return null;
        }
        if (ids.getRecords().size() > 2000) {
            TableDataInfo<TsJxhwVo> result = TableDataInfo.build();
            result.setRows(new ArrayList<>());
            List<List<QueryId>> lists = splitList(ids.getRecords(), 1000);
            for (List<QueryId> list : lists) {
                TableDataInfo<TsJxhwVo> tmp = getTsJxhwVoTableDataInfo(list, ids.getTotal());
                result.getRows().addAll(tmp.getRows());
            }
            result.setTotal(ids.getTotal());
            return result;
        }


        return getTsJxhwVoTableDataInfo(ids.getRecords(), ids.getTotal());
    }

    @NotNull
    private TableDataInfo<TsJxhwVo> getTsJxhwVoTableDataInfo(List<QueryId> ids, long total) {
        List<TsJxhw> tsJxhws = this.baseMapper.selectBatchIds(ids.stream().map(QueryId::getPkid).collect(Collectors.toList()));
        List<TsJxhwVo> tsJxhwVos = BeanUtil.copyToList(tsJxhws, TsJxhwVo.class);
        TableDataInfo<TsJxhwVo> build = TableDataInfo.build();
        build.setTotal(total);
        build.setRows(tsJxhwVos);
        return build;
    }


    /**
     * 分割查询条件集合
     */
    private static List<List<QueryId>> splitList(List<QueryId> lists, int limit) {
        int size = lists.size();

        List<List<QueryId>> list = new ArrayList<>();
        if (limit > size) {
            list.add(lists);
            return list;
        }
        int result = 0;
        for (int i = 0; i < size; i = i + limit) {
            result = i + limit;
            if (result > size) {
                result = size;
            }
            list.add(lists.subList(i, result));
        }
        return list;
    }

    @Override
    public void deleteBatchByIds(List<Long> collect) {
        baseMapper.deleteByIds(collect);
    }
}
