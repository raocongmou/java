package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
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
import org.dromara.system.domain.IeInvcontactinfo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywImpcontactinfoBo;
import org.dromara.system.domain.vo.HhywImpcontactinfoVo;
import org.dromara.system.domain.HhywImpcontactinfo;
import org.dromara.system.mapper.HhywImpcontactinfoMapper;
import org.dromara.system.service.IHhywImpcontactinfoService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 联系信息明细Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-22
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywImpcontactinfoServiceImpl extends ServiceImpl<HhywImpcontactinfoMapper, HhywImpcontactinfo> implements IHhywImpcontactinfoService {

    private final HhywImpcontactinfoMapper baseMapper;

    /**
     * 查询联系信息明细
     *
     * @param pkid 主键
     * @return 联系信息明细
     */
    @Override
    public HhywImpcontactinfoVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询联系信息明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 联系信息明细分页列表
     */
    @Override
    public TableDataInfo<HhywImpcontactinfoVo> queryPageList(HhywImpcontactinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywImpcontactinfo> lqw = buildQueryWrapper(bo);
        Page<HhywImpcontactinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywImpcontactinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的联系信息明细列表
     *
     * @param bo 查询条件
     * @return 联系信息明细列表
     */
    @Override
    public List<HhywImpcontactinfoVo> queryList(HhywImpcontactinfoBo bo) {
        LambdaQueryWrapper<HhywImpcontactinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywImpcontactinfo> buildQueryWrapper(HhywImpcontactinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywImpcontactinfo> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getConame()), HhywImpcontactinfo::getConame, bo.getConame());
        lqw.eq(StringUtils.isNotBlank(bo.getCoaddr()), HhywImpcontactinfo::getCoaddr, bo.getCoaddr());
        lqw.eq(StringUtils.isNotBlank(bo.getCountry()), HhywImpcontactinfo::getCountry, bo.getCountry());
        lqw.eq(StringUtils.isNotBlank(bo.getState()), HhywImpcontactinfo::getState, bo.getState());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), HhywImpcontactinfo::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getContact()), HhywImpcontactinfo::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), HhywImpcontactinfo::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), HhywImpcontactinfo::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getZipcode()), HhywImpcontactinfo::getZipcode, bo.getZipcode());
        lqw.eq(bo.getPkid() != null, HhywImpcontactinfo::getPkid, bo.getPkid());
        lqw.eq(bo.getImpordersid() != null, HhywImpcontactinfo::getImpordersid, bo.getImpordersid());
        lqw.eq(bo.getContinfoid() != null, HhywImpcontactinfo::getContinfoid, bo.getContinfoid());
        lqw.eq(StringUtils.isNotBlank(bo.getControla()), HhywImpcontactinfo::getControla, bo.getControla());
        return lqw;
    }

    /**
     * 新增联系信息明细
     *
     * @param bo 联系信息明细
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywImpcontactinfoBo bo) {
        HhywImpcontactinfo add = MapstructUtils.convert(bo, HhywImpcontactinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改联系信息明细
     *
     * @param bo 联系信息明细
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywImpcontactinfoBo bo) {
        HhywImpcontactinfo update = MapstructUtils.convert(bo, HhywImpcontactinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywImpcontactinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除联系信息明细信息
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
     * @param HhywImpcontactinfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywImpcontactinfoBo> HhywImpcontactinfoBos) {
//        List<HhywImpcontactinfo> HhywImpcontactinfos = BeanUtil.copyToList(HhywImpcontactinfoBos, HhywImpcontactinfo.class);
//        return baseMapper.saveBatchCom(HhywImpcontactinfos);
        if (CollUtil.isEmpty(HhywImpcontactinfoBos)) {
            return true; // 空列表直接返回 true，避免异常
        }
        // Bo -> Entity 映射
        List<HhywImpcontactinfo> entities = BeanUtil.copyToList(HhywImpcontactinfoBos, HhywImpcontactinfo.class);

        // 使用 ServiceImpl 提供的标准批量保存方法
        return this.saveBatch(entities);
    }

    @Override
    public HhywImpcontactinfoVo selectDetail(Long pkid) {
        return baseMapper.selectDetail(pkid);
    }

    @Override
    public List<HhywImpcontactinfoVo> getDetailByImpordersid(Long impordersid) {
        return baseMapper.getDetailByImpordersid(impordersid);
    }

    @Override
    public void updateList(ArrayList<HhywImpcontactinfoBo> impcontactinfoBos) {
        List<HhywImpcontactinfo> impcontactinfos = BeanUtil.copyToList(impcontactinfoBos, HhywImpcontactinfo.class);
        baseMapper.updateBatchById(impcontactinfos);
    }

    @Override
    public void removeallByImpordersids(String[] impordersids) {
        QueryWrapper<HhywImpcontactinfo> qw = new QueryWrapper<>();
        qw.in("impordersid", impordersids);
        baseMapper.delete(qw);
    }
}
