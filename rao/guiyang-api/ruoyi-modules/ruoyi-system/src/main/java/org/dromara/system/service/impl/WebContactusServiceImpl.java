package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.ServletUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.WebContactusBo;
import org.dromara.system.domain.vo.WebContactusVo;
import org.dromara.system.domain.WebContactus;
import org.dromara.system.mapper.WebContactusMapper;
import org.dromara.system.service.IWebContactusService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 官网联系我们的提交单Service业务层处理
 *
 * @author Xsx
 * @date 2025-10-23
 */
@RequiredArgsConstructor
@Service
public class WebContactusServiceImpl extends ServiceImpl<WebContactusMapper, WebContactus> implements IWebContactusService {

    private final WebContactusMapper baseMapper;

    /**
     * 查询官网联系我们的提交单
     *
     * @param pkid 主键
     * @return 官网联系我们的提交单
     */
    @Override
    public WebContactusVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询官网联系我们的提交单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 官网联系我们的提交单分页列表
     */
    @Override
    public TableDataInfo<WebContactusVo> queryPageList(WebContactusBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WebContactus> lqw = buildQueryWrapper(bo);
        Page<WebContactusVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<WebContactusVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的官网联系我们的提交单列表
     *
     * @param bo 查询条件
     * @return 官网联系我们的提交单列表
     */
    @Override
    public List<WebContactusVo> queryList(WebContactusBo bo) {
        LambdaQueryWrapper<WebContactus> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<WebContactus> buildQueryWrapper(WebContactusBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WebContactus> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, WebContactus::getPkid, bo.getPkid());
        lqw.like(StringUtils.isNotBlank(bo.getName()), WebContactus::getName, bo.getName());
        lqw.like(StringUtils.isNotBlank(bo.getMailbox()), WebContactus::getMailbox, bo.getMailbox());
        lqw.like(StringUtils.isNotBlank(bo.getCompany()), WebContactus::getCompany, bo.getCompany());
        lqw.eq(StringUtils.isNotBlank(bo.getProject()), WebContactus::getProject, bo.getProject());
        lqw.like(StringUtils.isNotBlank(bo.getPhone()), WebContactus::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getConsultationContent()), WebContactus::getConsultationContent, bo.getConsultationContent());
        lqw.eq(StringUtils.isNotBlank(bo.getConIp()), WebContactus::getConIp, bo.getConIp());
        return lqw;
    }

    /**
     * 新增官网联系我们的提交单
     *
     * @param bo 官网联系我们的提交单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(WebContactusBo bo) {
        WebContactus add = MapstructUtils.convert(bo, WebContactus.class);
        validEntityBeforeSave(add);

        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改官网联系我们的提交单
     *
     * @param bo 官网联系我们的提交单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(WebContactusBo bo) {
        WebContactus update = MapstructUtils.convert(bo, WebContactus.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(WebContactus entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除官网联系我们的提交单信息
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
     * @param WebContactusBos
     * @return
    */
    @Override
    public boolean insertBatch(List<WebContactusBo> WebContactusBos) {
        List<WebContactus> WebContactuss = BeanUtil.copyToList(WebContactusBos, WebContactus.class);
        return baseMapper.saveBatchCom(WebContactuss);
    }
}
