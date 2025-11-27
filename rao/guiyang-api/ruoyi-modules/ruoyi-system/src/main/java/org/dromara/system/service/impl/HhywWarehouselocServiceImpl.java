package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.HhywWarehouseloc;
import org.dromara.system.domain.bo.HhywWarehouselocBo;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.HhywWarehouselocVo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.HhywWarehouselocBo;
import org.dromara.system.domain.vo.HhywWarehouselocVo;
import org.dromara.system.domain.HhywWarehouseloc;
import org.dromara.system.mapper.HhywWarehouselocMapper;
import org.dromara.system.service.IHhywWarehouselocService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 仓库主Service业务层处理
 *
 * @author Xsx
 * @date 2025-09-02
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class HhywWarehouselocServiceImpl extends ServiceImpl<HhywWarehouselocMapper, HhywWarehouseloc> implements IHhywWarehouselocService {

    private final HhywWarehouselocMapper baseMapper;

    /**
     * 查询仓库主
     *
     * @param pkid 主键
     * @return 仓库主
     */
    @Override
    public HhywWarehouselocVo queryById(Long pkid){
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询仓库主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 仓库主分页列表
     */
    @Override
    public TableDataInfo<HhywWarehouselocVo> queryPageList(HhywWarehouselocBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<HhywWarehouseloc> lqw = buildQueryWrapper(bo);
        Page<HhywWarehouselocVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<HhywWarehouselocVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        TableDataInfo<HhywWarehouselocVo> hhywWarehouselocVoTableDataInfo = TableDataInfo.build(listre);
        hhywWarehouselocVoTableDataInfo.setTotal(result.getTotal());
        return hhywWarehouselocVoTableDataInfo;
    }

    /**
     * 查询符合条件的仓库主列表
     *
     * @param bo 查询条件
     * @return 仓库主列表
     */
    @Override
    public List<HhywWarehouselocVo> queryList(HhywWarehouselocBo bo) {
        LambdaQueryWrapper<HhywWarehouseloc> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<HhywWarehouseloc> buildQueryWrapper(HhywWarehouselocBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<HhywWarehouseloc> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, HhywWarehouseloc::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getWarelocno()), HhywWarehouseloc::getWarelocno, bo.getWarelocno());
        lqw.eq(StringUtils.isNotBlank(bo.getWareloc()), HhywWarehouseloc::getWareloc, bo.getWareloc());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), HhywWarehouseloc::getType, bo.getType());
        lqw.like(StringUtils.isNotBlank(bo.getWarename()), HhywWarehouseloc::getWarename, bo.getWarename());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), HhywWarehouseloc::getAddr, bo.getAddr());
        lqw.eq(bo.getRegcapital() != null, HhywWarehouseloc::getRegcapital, bo.getRegcapital());
        lqw.eq(StringUtils.isNotBlank(bo.getState()), HhywWarehouseloc::getState, bo.getState());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), HhywWarehouseloc::getRemark, bo.getRemark());
        lqw.eq(bo.getTotalvalue() != null, HhywWarehouseloc::getTotalvalue, bo.getTotalvalue());
        lqw.like(StringUtils.isNotBlank(bo.getPrintname()), HhywWarehouseloc::getPrintname, bo.getPrintname());
        lqw.eq(StringUtils.isNotBlank(bo.getCustno()), HhywWarehouseloc::getCustno, bo.getCustno());
        lqw.like(StringUtils.isNotBlank(bo.getCustname()), HhywWarehouseloc::getCustname, bo.getCustname());
        lqw.eq(StringUtils.isNotBlank(bo.getWarelocgroup()), HhywWarehouseloc::getWarelocgroup, bo.getWarelocgroup());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), HhywWarehouseloc::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), HhywWarehouseloc::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getContact()), HhywWarehouseloc::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getWaretype()), HhywWarehouseloc::getWaretype, bo.getWaretype());
        lqw.eq(StringUtils.isNotBlank(bo.getArea()), HhywWarehouseloc::getArea, bo.getArea());
        lqw.eq(bo.getFlag1() != null, HhywWarehouseloc::getFlag1, bo.getFlag1());
        lqw.eq(bo.getFlag2() != null, HhywWarehouseloc::getFlag2, bo.getFlag2());
        lqw.eq(bo.getSysdate() != null, HhywWarehouseloc::getSysdate, bo.getSysdate());
        return lqw;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public HhywWarehouselocBo add(JSONObject param, boolean b) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        if (LoginHelper.isSuperAdmin()) {
            loginUser.setEmployeeid(1989L);
        }
        HhywWarehouselocBo HhywWarehouselocBo = BeanUtil.toBean(param.getJSONObject("HhywWarehouseloc"), HhywWarehouselocBo.class);
        //判断协议号protocolno是否重复
        LambdaQueryWrapper<HhywWarehouseloc> lqwcheckprotocolno = Wrappers.lambdaQuery(HhywWarehouseloc.class);
        lqwcheckprotocolno.eq(HhywWarehouseloc::getWarelocno, HhywWarehouselocBo.getWarelocno());
        long count = Db.count(lqwcheckprotocolno);
        if (count >= 1) {
            throw new ServiceException("数据库存在重复仓库编码");
        }

        //添加主表数据
        Boolean add = this.insertByBo(HhywWarehouselocBo);

        return  HhywWarehouselocBo;

    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int edit(JSONObject param) {
        HhywWarehouselocBo HhywWarehouselocBo = BeanUtil.toBean(param.getJSONObject("HhywWarehouseloc"), HhywWarehouselocBo.class);
        //修改主表数据
        this.updateByBo(HhywWarehouselocBo);
        return 1;
    }

    /**
     * 审批通过后执行
     * @param spf
     */
    @Override
    public void AuditPassHandle(spFileaudit spf) {

    }

    /**
     * 新增仓库主
     *
     * @param bo 仓库主
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(HhywWarehouselocBo bo) {
        HhywWarehouseloc add = MapstructUtils.convert(bo, HhywWarehouseloc.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改仓库主
     *
     * @param bo 仓库主
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(HhywWarehouselocBo bo) {
        HhywWarehouseloc update = MapstructUtils.convert(bo, HhywWarehouseloc.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(HhywWarehouseloc entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除仓库主信息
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
     * @param HhywWarehouselocBos
     * @return
    */
    @Override
    public boolean insertBatch(List<HhywWarehouselocBo> HhywWarehouselocBos) {
        List<HhywWarehouseloc> HhywWarehouselocs = BeanUtil.copyToList(HhywWarehouselocBos, HhywWarehouseloc.class);
        return baseMapper.saveBatchCom(HhywWarehouselocs);
    }

    @Override
    public HhywWarehouselocVo selectDetail(Long pkid) {
        return baseMapper.selectDetail(pkid);
    }
}
