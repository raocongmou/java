package org.dromara.system.service.impl;


import cn.dev33.satoken.stp.StpUtil;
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
import org.dromara.system.domain.DecMatchS;
import org.dromara.system.domain.bo.DecMatchSBo;
import org.dromara.system.domain.bo.DecSaveMatchBo;
import org.dromara.system.domain.vo.DecMatchSVo;
import org.dromara.system.mapper.DecMatchSMapper;
import org.dromara.system.service.IDecMatchSService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 报关单匹配Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-14
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class DecMatchSServiceImpl extends ServiceImpl<DecMatchSMapper, DecMatchS> implements IDecMatchSService {

    private final DecMatchSMapper baseMapper;

    /**
     * 查询报关单匹配
     *
     * @param pkid 主键
     * @return 报关单匹配
     */
    @Override
    public DecMatchSVo queryById(Long pkid) {
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询报关单匹配列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报关单匹配分页列表
     */
    @Override
    public TableDataInfo<DecMatchSVo> queryPageList(DecMatchSBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecMatchS> lqw = buildQueryWrapper(bo);
        Page<DecMatchSVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<DecMatchSVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的报关单匹配列表
     *
     * @param bo 查询条件
     * @return 报关单匹配列表
     */
    @Override
    public List<DecMatchSVo> queryList(DecMatchSBo bo) {
        LambdaQueryWrapper<DecMatchS> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecMatchS> buildQueryWrapper(DecMatchSBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecMatchS> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, DecMatchS::getPkid, bo.getPkid());
        lqw.eq(bo.getFlag() != null, DecMatchS::getFlag, bo.getFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getSeqNo()), DecMatchS::getSeqNo, bo.getSeqNo());
        lqw.eq(StringUtils.isNotBlank(bo.getEntryId()), DecMatchS::getEntryId, bo.getEntryId());
        lqw.eq(StringUtils.isNotBlank(bo.getInvno()), DecMatchS::getInvno, bo.getInvno());
        lqw.eq(StringUtils.isNotBlank(bo.getItem()), DecMatchS::getItem, bo.getItem());
        lqw.like(StringUtils.isNotBlank(bo.getItemname()), DecMatchS::getItemname, bo.getItemname());
        lqw.eq(StringUtils.isNotBlank(bo.getItemtype()), DecMatchS::getItemtype, bo.getItemtype());
        lqw.eq(StringUtils.isNotBlank(bo.getItemobj()), DecMatchS::getItemobj, bo.getItemobj());
        lqw.eq(StringUtils.isNotBlank(bo.getItemvalue1()), DecMatchS::getItemvalue1, bo.getItemvalue1());
        lqw.eq(StringUtils.isNotBlank(bo.getItemvalue2()), DecMatchS::getItemvalue2, bo.getItemvalue2());
        lqw.eq(StringUtils.isNotBlank(bo.getItemvalue3()), DecMatchS::getItemvalue3, bo.getItemvalue3());
        lqw.eq(bo.getMatchflag() != null, DecMatchS::getMatchflag, bo.getMatchflag());
        lqw.eq(bo.getFlag1() != null, DecMatchS::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, DecMatchS::getFlag2, bo.getFlag2());
        lqw.eq(bo.getFlag3() != null, DecMatchS::getFlag3, bo.getFlag3());
        lqw.eq(bo.getSortorder() != null, DecMatchS::getSortorder, bo.getSortorder());
        lqw.eq(StringUtils.isNotBlank(bo.getProcess()), DecMatchS::getProcess, bo.getProcess());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessid()), DecMatchS::getProcessid, bo.getProcessid());
        lqw.eq(bo.getProcessdate() != null, DecMatchS::getProcessdate, bo.getProcessdate());
        return lqw;
    }

    /**
     * 新增报关单匹配
     *
     * @param bo 报关单匹配
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(DecMatchSBo bo) {
        DecMatchS add = MapstructUtils.convert(bo, DecMatchS.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改报关单匹配
     *
     * @param bo 报关单匹配
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(DecMatchSBo bo) {
        DecMatchS update = MapstructUtils.convert(bo, DecMatchS.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecMatchS entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除报关单匹配信息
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
     * @param DecMatchSBos
     * @return
     */
    @Override
    public boolean insertBatch(List<DecMatchSBo> DecMatchSBos) {
        List<DecMatchS> DecMatchSs = BeanUtil.copyToList(DecMatchSBos, DecMatchS.class);
        return baseMapper.saveBatchCom(DecMatchSs);
    }

    @Override
    public List<DecMatchS> listMatchs(String entryId) {
        return baseMapper.selectList(Wrappers.<DecMatchS>lambdaQuery().eq(DecMatchS::getEntryId, entryId).orderByAsc(DecMatchS::getSortorder));
    }

    @Override
    public void saveProcess(DecSaveMatchBo bo) {
        List<DecSaveMatchBo.MatchS> matchS = bo.getMatchS();
        for (DecSaveMatchBo.MatchS match : matchS) {
            DecMatchS entity = baseMapper.selectById(match.getPkid());
            if (!Objects.equals(entity.getProcess(), match.getProcess())) {
                entity.setProcess(match.getProcess());
                if ("ignore".equals(match.getProcess())) {
                    entity.setProcessdate(new Date());
                    entity.setProcessid(StpUtil.getLoginIdAsString().replace("sys_user:", ""));
                    baseMapper.update(Wrappers.<DecMatchS>lambdaUpdate()
                        .eq(DecMatchS::getPkid, match.getPkid())
                        .set(DecMatchS::getProcess, entity.getProcess())
                        .set(DecMatchS::getProcessdate, new Date())
                        .set(DecMatchS::getProcessid, StpUtil.getLoginIdAsString().replace("sys_user:", ""))
                    );
                } else {
                    baseMapper.update(Wrappers.<DecMatchS>lambdaUpdate()
                        .eq(DecMatchS::getPkid, match.getPkid())
                        .set(DecMatchS::getProcess, entity.getProcess())
                        .set(DecMatchS::getProcessdate, null)
                        .set(DecMatchS::getProcessid, null)
                    );
                }
            }
        }
    }
}
