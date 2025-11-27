package org.dromara.system.service.impl;


import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.DecMatchM;
import org.dromara.system.domain.IeInvoices;
import org.dromara.system.domain.bo.DecSaveMatchBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.DecHeadVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.mapper.DecMatchMMapper;
import org.dromara.system.mapper.IeInvoicesMapper;
import org.dromara.system.service.IDecMatchMService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 匹配分析商品表Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-22
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class DecMatchMServiceImpl extends ServiceImpl<DecMatchMMapper, DecMatchM> implements IDecMatchMService {

    private final DecMatchMMapper baseMapper;

    @Override
    public List<DecMatchM> listMatchm(String entryId) {
        return baseMapper.selectList(Wrappers.<DecMatchM>lambdaQuery().eq(DecMatchM::getEntryId, entryId).orderByAsc(DecMatchM::getGNo));
    }

    @Override
    public void saveProcess(DecSaveMatchBo bo) {
        List<DecSaveMatchBo.MatchM> matchM = bo.getMatchM();
        for (DecSaveMatchBo.MatchM match : matchM) {
            DecMatchM entity = baseMapper.selectById(match.getPkid());
            if (!Objects.equals(entity.getOriginSourceProcess(), match.getOriginSourceProcess())) {
                entity.setOriginSourceProcess(match.getOriginSourceProcess());
                String status = entity.getMatchstatus();
                String[] split = StrUtil.split(status, 1);
                if ("Y".equals(match.getOriginSourceProcess())) {
                    entity.setOriginSourceProcessdate(new Date());
                    if (split.length == 6) {
                        /*
                         * if matchstatus字段的值的1、2、5、6位的值= ‘1’
                         * 			matchflag = 1
                         * 		else
                         * 			matchflag = 2
                         */
                        if ("1".equals(split[0]) || "1".equals(split[1]) || "1".equals(split[4]) || "1".equals(split[5])) {
                            entity.setMatchflag(1L);
                        } else {
                            entity.setMatchflag(2L);
                        }
                    }
                } else {
                    entity.setOriginSourceProcessdate(null);
                    if (split.length == 6) {
                        /*
                         * if matchstatus字段的值的1、2、4、5、6位的值= ‘1’
                         * 			matchflag = 1
                         * 		else
                         * 			matchflag = 2
                         */
                        if ("1".equals(split[0]) || "1".equals(split[1]) || "1".equals(split[3]) || "1".equals(split[4]) || "1".equals(split[5])) {
                            entity.setMatchflag(1L);
                        } else {
                            entity.setMatchflag(2L);
                        }
                    }
                }
                baseMapper.update(Wrappers.<DecMatchM>lambdaUpdate()
                    .eq(DecMatchM::getPkid, match.getPkid())
                    .set(DecMatchM::getOriginSourceProcess, match.getOriginSourceProcess())
                    .set(DecMatchM::getOriginSourceProcessdate, entity.getOriginSourceProcessdate())
                    .set(DecMatchM::getMatchflag, entity.getMatchflag())
                );
                //baseMapper.updateById(entity);
            }
        }
    }

    @Override
    public TableDataInfo<VIeInvoicesVo> getInvoList(String invoiceNo, PageQuery pageQuery) {

        LambdaQueryWrapper<IeInvoices> lqw = Wrappers.lambdaQuery();
        lqw.eq(StrUtil.isNotBlank(invoiceNo), IeInvoices::getInvoiceNo, invoiceNo);
        lqw.apply("not exists(select 1 from ie_dechead b where invoiceno = b.invoiceno)");

        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        if (LoginHelper.isSuperAdmin() || userId == null) {
            userId = 1988L;
        }

        Page<VIeInvoicesVo> invoList = baseMapper.getInvoList(lqw, pageQuery.build(), userId);
        CommTools.clearStrBlank(invoList.getRecords());
        return TableDataInfo.build(invoList);
    }


}
