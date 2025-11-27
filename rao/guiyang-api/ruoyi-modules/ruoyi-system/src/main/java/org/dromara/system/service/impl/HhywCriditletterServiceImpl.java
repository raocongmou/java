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
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywCriditletterBo;
import org.dromara.system.domain.vo.HhywCriditletterVo;
import org.dromara.system.domain.HhywCriditletter;
import org.dromara.system.mapper.HhywCriditletterMapper;
import org.dromara.system.service.IHhywCriditletterService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 信用证资料Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-26
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywCriditletterServiceImpl extends ServiceImpl<HhywCriditletterMapper, HhywCriditletter> implements IHhywCriditletterService {

    private final HhywCriditletterMapper baseMapper;

    /**
     * 查询信用证资料
     *
     * @param impnoticsid 主键
     * @return 信用证资料
     */
    @Override
    public HhywCriditletterVo queryById(Long impnoticsid){
        return baseMapper.selectVoById(impnoticsid);
    }

    /**
     * 分页查询信用证资料列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 信用证资料分页列表
     */
    @Override
    public TableDataInfo<HhywCriditletterVo> queryPageList(HhywCriditletterBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywCriditletter> lqw = buildQueryWrapper(bo);
        Page<HhywCriditletterVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywCriditletterVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的信用证资料列表
     *
     * @param bo 查询条件
     * @return 信用证资料列表
     */
    @Override
    public List<HhywCriditletterVo> queryList(HhywCriditletterBo bo) {
        LambdaQueryWrapper<HhywCriditletter> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywCriditletter> buildQueryWrapper(HhywCriditletterBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywCriditletter> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank((CharSequence) bo.getAmount()), HhywCriditletter::getAmount, bo.getAmount());
        lqw.eq(bo.getIssuedate() != null, HhywCriditletter::getIssuedate, bo.getIssuedate());
        lqw.eq(bo.getExpireddate() != null, HhywCriditletter::getExpireddate, bo.getExpireddate());
        lqw.eq(StringUtils.isNotBlank(bo.getPaydaysdesc()), HhywCriditletter::getPaydaysdesc, bo.getPaydaysdesc());
        lqw.eq(StringUtils.isNotBlank(bo.getAppbank()), HhywCriditletter::getAppbank, bo.getAppbank());
        lqw.eq(StringUtils.isNotBlank(bo.getAmountno()), HhywCriditletter::getAmountno, bo.getAmountno());
        lqw.eq(StringUtils.isNotBlank(bo.getAdvisingbank()), HhywCriditletter::getAdvisingbank, bo.getAdvisingbank());
        lqw.eq(StringUtils.isNotBlank(bo.getNegobank()), HhywCriditletter::getNegobank, bo.getNegobank());
        lqw.eq(bo.getCreditno() != null, HhywCriditletter::getCreditno, bo.getCreditno());
        lqw.eq(bo.getCriditdate() != null, HhywCriditletter::getCriditdate, bo.getCriditdate());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), HhywCriditletter::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getApptext()), HhywCriditletter::getApptext, bo.getApptext());
        lqw.eq(StringUtils.isNotBlank(bo.getApptext1()), HhywCriditletter::getApptext1, bo.getApptext1());
        lqw.eq(StringUtils.isNotBlank(bo.getCriditdesc()), HhywCriditletter::getCriditdesc, bo.getCriditdesc());
        lqw.eq(bo.getImpnoticsid() != null, HhywCriditletter::getImpnoticsid, bo.getImpnoticsid());
        lqw.eq(StringUtils.isNotBlank(bo.getBankcode()), HhywCriditletter::getBankcode, bo.getBankcode());
        return lqw;
    }

    /**
     * 新增信用证资料
     *
     * @param bo 信用证资料
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywCriditletterBo bo) {
        HhywCriditletter add = MapstructUtils.convert(bo, HhywCriditletter.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setImpnoticsid(add.getImpnoticsid());
        }
        return flag;
    }

    /**
     * 修改信用证资料
     *
     * @param bo 信用证资料
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywCriditletterBo bo) {
        HhywCriditletter update = MapstructUtils.convert(bo, HhywCriditletter.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywCriditletter entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除信用证资料信息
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
     * @param HhywCriditletterBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywCriditletterBo> HhywCriditletterBos) {
        List<HhywCriditletter> HhywCriditletters = BeanUtil.copyToList(HhywCriditletterBos, HhywCriditletter.class);
        return baseMapper.saveBatchCom(HhywCriditletters);
    }
}
