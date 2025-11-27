package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.HhywImpcontactinfo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywEmpcontactinfoBo;
import org.dromara.system.domain.vo.HhywEmpcontactinfoVo;
import org.dromara.system.domain.HhywEmpcontactinfo;
import org.dromara.system.mapper.HhywEmpcontactinfoMapper;
import org.dromara.system.service.IHhywEmpcontactinfoService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 联系信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-11-11
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywEmpcontactinfoServiceImpl extends ServiceImpl<HhywEmpcontactinfoMapper, HhywEmpcontactinfo> implements IHhywEmpcontactinfoService {

    private final HhywEmpcontactinfoMapper baseMapper;

    /**
     * 查询联系信息
     *
     * @param pkId 主键
     * @return 联系信息
     */
    @Override
    public HhywEmpcontactinfoVo queryById(Long pkId){
        return baseMapper.selectVoById(pkId);
    }

    /**
     * 分页查询联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 联系信息分页列表
     */
    @Override
    public TableDataInfo<HhywEmpcontactinfoVo> queryPageList(HhywEmpcontactinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywEmpcontactinfo> lqw = buildQueryWrapper(bo);
        Page<HhywEmpcontactinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywEmpcontactinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的联系信息列表
     *
     * @param bo 查询条件
     * @return 联系信息列表
     */
    @Override
    public List<HhywEmpcontactinfoVo> queryList(HhywEmpcontactinfoBo bo) {
        LambdaQueryWrapper<HhywEmpcontactinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywEmpcontactinfo> buildQueryWrapper(HhywEmpcontactinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywEmpcontactinfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkId() != null, HhywEmpcontactinfo::getPkId, bo.getPkId());
        lqw.like(StringUtils.isNotBlank(bo.getCoName()), HhywEmpcontactinfo::getCoName, bo.getCoName());
        lqw.eq(StringUtils.isNotBlank(bo.getCoAddr()), HhywEmpcontactinfo::getCoAddr, bo.getCoAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getCountry()), HhywEmpcontactinfo::getCountry, bo.getCountry());
        lqw.eq(StringUtils.isNotBlank(bo.getState()), HhywEmpcontactinfo::getState, bo.getState());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), HhywEmpcontactinfo::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getContact()), HhywEmpcontactinfo::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), HhywEmpcontactinfo::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), HhywEmpcontactinfo::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getZipCode()), HhywEmpcontactinfo::getZipCode, bo.getZipCode());
        lqw.eq(bo.getEmpOrderSid() != null, HhywEmpcontactinfo::getEmpOrderSid, bo.getEmpOrderSid());
        lqw.eq(bo.getContinfoId() != null, HhywEmpcontactinfo::getContinfoId, bo.getContinfoId());
        lqw.eq(StringUtils.isNotBlank(bo.getControla()), HhywEmpcontactinfo::getControla, bo.getControla());
        return lqw;
    }

    /**
     * 新增联系信息
     *
     * @param bo 联系信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywEmpcontactinfoBo bo) {
        HhywEmpcontactinfo add = MapstructUtils.convert(bo, HhywEmpcontactinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkId(add.getPkId());
        }
        return flag;
    }

    /**
     * 修改联系信息
     *
     * @param bo 联系信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywEmpcontactinfoBo bo) {
        HhywEmpcontactinfo update = MapstructUtils.convert(bo, HhywEmpcontactinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywEmpcontactinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除联系信息信息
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
     * @param HhywEmpcontactinfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywEmpcontactinfoBo> HhywEmpcontactinfoBos) {
        List<HhywEmpcontactinfo> HhywEmpcontactinfos = BeanUtil.copyToList(HhywEmpcontactinfoBos, HhywEmpcontactinfo.class);
        return baseMapper.saveBatchCom(HhywEmpcontactinfos);
    }

    @Override
    public void updateList(ArrayList<HhywEmpcontactinfoBo> empcontactinfoBos) {
        List<HhywEmpcontactinfo> Empcontactinfos = BeanUtil.copyToList(empcontactinfoBos, HhywEmpcontactinfo.class);
        baseMapper.updateBatchById(Empcontactinfos);
    }

    @Override
    public void removeallByEmpordersids(Long[] empOrderSids) {
        QueryWrapper<HhywEmpcontactinfo> qw = new QueryWrapper<>();
        qw.in("empordersid", empOrderSids);
        baseMapper.delete(qw);
    }

    @Override
    public List<HhywEmpcontactinfoVo> getDetailByImpordersid(Long empordersid) {
        return baseMapper.getDetailByImpordersid(empordersid);
    }
}
