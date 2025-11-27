package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.TsCkhw;
import org.dromara.system.domain.bo.DeclarationMatchListBo;
import org.dromara.system.domain.bo.TsCkhwBo;
import org.dromara.system.domain.dto.QueryId;
import org.dromara.system.domain.vo.TsCkhwVo;
import org.dromara.system.mapper.TsCkhwMapper;
import org.dromara.system.service.ITsCkhwService;
import org.dromara.system.tools.CommTools;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ckhwService业务层处理
 *
 * @author xy
 * @date 2025-05-12
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class TsCkhwServiceImpl extends ServiceImpl<TsCkhwMapper, TsCkhw> implements ITsCkhwService {

    private final TsCkhwMapper baseMapper;

    /**
     * 查询ckhw
     *
     * @param pkid 主键
     * @return ckhw
     */
    @Override
    public TsCkhwVo queryById(Long pkid) {
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询ckhw列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return ckhw分页列表
     */
    @Override
    public TableDataInfo<TsCkhwVo> queryPageList(TsCkhwBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TsCkhw> lqw = buildQueryWrapper(bo);
        Page<TsCkhwVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<TsCkhwVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的ckhw列表
     *
     * @param bo 查询条件
     * @return ckhw列表
     */
    @Override
    public List<TsCkhwVo> queryList(TsCkhwBo bo) {
        LambdaQueryWrapper<TsCkhw> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TsCkhw> buildQueryWrapper(TsCkhwBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TsCkhw> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, TsCkhw::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getCocode()), TsCkhw::getCocode, bo.getCocode());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), TsCkhw::getTaxno, bo.getTaxno());
        lqw.eq(bo.getSbFlag() != null, TsCkhw::getSbFlag, bo.getSbFlag());
        lqw.eq(bo.getImpFlag() != null, TsCkhw::getImpFlag, bo.getImpFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getSbym()), TsCkhw::getSbym, bo.getSbym());
        lqw.eq(StringUtils.isNotBlank(bo.getSbpc()), TsCkhw::getSbpc, bo.getSbpc());
        lqw.eq(StringUtils.isNotBlank(bo.getXh()), TsCkhw::getXh, bo.getXh());
        lqw.eq(StringUtils.isNotBlank(bo.getRelno()), TsCkhw::getRelno, bo.getRelno());
        lqw.eq(StringUtils.isNotBlank(bo.getBgd()), TsCkhw::getBgd, bo.getBgd());
        lqw.eq(StringUtils.isNotBlank(bo.getDlzm()), TsCkhw::getDlzm, bo.getDlzm());
        lqw.eq(StringUtils.isNotBlank(bo.getInvno()), TsCkhw::getInvno, bo.getInvno());
        lqw.eq(bo.getInvmid() != null, TsCkhw::getInvmid, bo.getInvmid());
        lqw.eq(StringUtils.isNotBlank(bo.getGno()), TsCkhw::getGno, bo.getGno());
        lqw.eq(bo.getExpdate() != null, TsCkhw::getExpdate, bo.getExpdate());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxcode()), TsCkhw::getTaxcode, bo.getTaxcode());
        lqw.like(StringUtils.isNotBlank(bo.getTaxname()), TsCkhw::getTaxname, bo.getTaxname());
        lqw.eq(StringUtils.isNotBlank(bo.getUnit()), TsCkhw::getUnit, bo.getUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getSbcode()), TsCkhw::getSbcode, bo.getSbcode());
        lqw.like(StringUtils.isNotBlank(bo.getSbname()), TsCkhw::getSbname, bo.getSbname());
        lqw.eq(bo.getQty() != null, TsCkhw::getQty, bo.getQty());
        lqw.eq(bo.getAmt() != null, TsCkhw::getAmt, bo.getAmt());
        lqw.eq(StringUtils.isNotBlank(bo.getYwlxcode()), TsCkhw::getYwlxcode, bo.getYwlxcode());
        lqw.eq(StringUtils.isNotBlank(bo.getYwlx()), TsCkhw::getYwlx, bo.getYwlx());
        lqw.eq(StringUtils.isNotBlank(bo.getNotes()), TsCkhw::getNotes, bo.getNotes());
        lqw.eq(bo.getTkFlag() != null, TsCkhw::getTkFlag, bo.getTkFlag());
        lqw.eq(bo.getTkDate() != null, TsCkhw::getTkDate, bo.getTkDate());
        lqw.eq(bo.getSbDate() != null, TsCkhw::getSbDate, bo.getSbDate());
        lqw.eq(StringUtils.isNotBlank(bo.getSbym1()), TsCkhw::getSbym1, bo.getSbym1());
        lqw.eq(bo.getSbFlag1() != null, TsCkhw::getSbFlag1, bo.getSbFlag1());
        lqw.eq(bo.getSbDate1() != null, TsCkhw::getSbDate1, bo.getSbDate1());
        lqw.eq(bo.getEmpid() != null, TsCkhw::getEmpid, bo.getEmpid());
        lqw.eq(StringUtils.isNotBlank(bo.getQyfs()), TsCkhw::getQyfs, bo.getQyfs());
        lqw.eq(StringUtils.isNotBlank(bo.getQylx()), TsCkhw::getQylx, bo.getQylx());
        return lqw;
    }

    /**
     * 新增ckhw
     *
     * @param bo ckhw
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TsCkhwBo bo) {
        TsCkhw add = MapstructUtils.convert(bo, TsCkhw.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改ckhw
     *
     * @param bo ckhw
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TsCkhwBo bo) {
        TsCkhw update = MapstructUtils.convert(bo, TsCkhw.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TsCkhw entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除ckhw信息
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
     * @param tsCkhwBos
     * @return
     */
    public boolean insertBatch(List<TsCkhwBo> tsCkhwBos) {
        List<TsCkhw> TsCkhws = BeanUtil.copyToList(tsCkhwBos, TsCkhw.class);
        return baseMapper.saveBatchCom(TsCkhws);
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param tsCkhwVos
     * @return
     */
    @Override
    public List<TsCkhwVo> insertOrUpdateBatchVo(List<TsCkhwVo> tsCkhwVos) {
        List<TsCkhw> tsCkhws = BeanUtil.copyToList(tsCkhwVos, TsCkhw.class);
        //  不使用批量操作,sqlserver批量插入无法返回主键
        tsCkhws.forEach(obj -> {
                this.baseMapper.insertOrUpdate(obj);
            }
        );
        return BeanUtil.copyToList(tsCkhws, TsCkhwVo.class);
    }

    @Override
    public void officialDeclarationBatch(List<Integer> ids) {
        UpdateWrapper<TsCkhw> updateWrapper = new UpdateWrapper<>();
        // 申报是1  撤销是0
        updateWrapper.set("sb_flag", 1);
        updateWrapper.set("sb_date", LocalDateTime.now());
        updateWrapper.set("empid", LoginHelper.getUserId());
        updateWrapper.in("pkid", ids);

        if (this.baseMapper.update(updateWrapper) < 1) {
            throw new ServiceException("正式申报失败,查询不到当前申报的数据");
        }
    }

    @Override
    public void revocationDeclarationBatch(List<Integer> ids) {
        UpdateWrapper<TsCkhw> updateWrapper = new UpdateWrapper<>();
        updateWrapper.in("pkid", ids);

        updateWrapper.set("empid", "");
        // 申报是1  撤销是0
        updateWrapper.set("sb_flag", 0);
        updateWrapper.set("sb_date", null);

        if (this.baseMapper.update(updateWrapper) < 1) {
            throw new ServiceException("撤销申报失败,查询不到当前申报的数据");
        }
    }

    @Override
    public TableDataInfo<TsCkhwVo> queryDeclarationMatchList(DeclarationMatchListBo bo) {
        Page<QueryId> page = new Page<>(bo.getPageNum(), bo.getPageSize());
        Page<QueryId> ids = this.baseMapper.queryDeclarationMatchList(page, bo);
        if (CollectionUtils.isEmpty(ids.getRecords())) {
            return null;
        }
        // 超过2000条记录,采用分片读取的方式
        if(ids.getRecords().size()>2000){
            TableDataInfo<TsCkhwVo> result = TableDataInfo.build();
            result.setRows(new ArrayList<>());
                List<List<QueryId>> lists = splitList(ids.getRecords(), 1000);
            for (List<QueryId> list : lists) {
                TableDataInfo<TsCkhwVo>  tmp  = getTsCkhwVoTableDataInfo(list, ids.getTotal());
                result.getRows().addAll(tmp.getRows());
            }
            result.setTotal(ids.getTotal());
            return result;
        }
        return getTsCkhwVoTableDataInfo(ids.getRecords(), ids.getTotal());
    }

    @NotNull
    private TableDataInfo<TsCkhwVo> getTsCkhwVoTableDataInfo(List<QueryId> ids,long total) {
        List<TsCkhw> tsCkhws = this.baseMapper.selectBatchByIds(ids.stream().map(QueryId::getPkid).collect(Collectors.toList()));
        List<TsCkhwVo> tsCkhwVos = BeanUtil.copyToList(tsCkhws, TsCkhwVo.class);
        TableDataInfo<TsCkhwVo> build = TableDataInfo.build();
        build.setTotal(total);
        build.setRows(tsCkhwVos);

        return build;
    }


    /**
     *分割查询条件集合
     */
    private static List<List<QueryId>> splitList(List<QueryId> lists,int limit){
        int size=lists.size();

        List<List<QueryId>> list= new ArrayList<>();
        if(limit>size){
            list.add(lists);
            return list;
        }
        int result=0;
        for(int i=0;i<size;i=i+limit){
            result=i+limit;
            if(result>size){
                result=size;
            }
            list.add(lists.subList(i, result));
        }
        return list;
    }

    @Override
    public Long queryCount(TsCkhwBo bo) {
        LambdaQueryWrapper<TsCkhw> lqw = buildQueryWrapper(bo);
        return baseMapper.selectCount(lqw);
    }

    @Override
    public void deleteBatchByIds(List<Long> collect) {
        baseMapper.deleteByIds(collect);
    }


}
