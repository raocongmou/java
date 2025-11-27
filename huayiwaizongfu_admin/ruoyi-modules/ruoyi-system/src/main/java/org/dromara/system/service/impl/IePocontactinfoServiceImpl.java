package org.dromara.system.service.impl;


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
import org.dromara.system.domain.IePocontactinfo;
import org.dromara.system.domain.bo.IePocontactinfoBo;
import org.dromara.system.domain.vo.IePocontactinfoVo;
import org.dromara.system.mapper.IePocontactinfoMapper;
import org.dromara.system.service.IIePocontactinfoService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 国内采购合同-联系信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-17
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IePocontactinfoServiceImpl extends ServiceImpl<IePocontactinfoMapper, IePocontactinfo> implements IIePocontactinfoService {

    private final IePocontactinfoMapper baseMapper;

    /**
     * 查询国内采购合同-联系信息
     *
     * @param POContactInfoID 主键
     * @return 国内采购合同-联系信息
     */
    @Override
    public IePocontactinfoVo queryById(Long POContactInfoID){
        return baseMapper.selectVoById(POContactInfoID);
    }

    /**
     * 分页查询国内采购合同-联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内采购合同-联系信息分页列表
     */
    @Override
    public TableDataInfo<IePocontactinfoVo> queryPageList(IePocontactinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IePocontactinfo> lqw = buildQueryWrapper(bo);
        Page<IePocontactinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IePocontactinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的国内采购合同-联系信息列表
     *
     * @param bo 查询条件
     * @return 国内采购合同-联系信息列表
     */
    @Override
    public List<IePocontactinfoVo> queryList(IePocontactinfoBo bo) {
        LambdaQueryWrapper<IePocontactinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IePocontactinfo> buildQueryWrapper(IePocontactinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IePocontactinfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPONO()), IePocontactinfo::getPONO, bo.getPONO());
        lqw.like(StringUtils.isNotBlank(bo.getCoName()), IePocontactinfo::getCoName, bo.getCoName());
        lqw.eq(StringUtils.isNotBlank(bo.getState()), IePocontactinfo::getState, bo.getState());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), IePocontactinfo::getCity, bo.getCity());
        lqw.like(StringUtils.isNotBlank(bo.getDeptName()), IePocontactinfo::getDeptName, bo.getDeptName());
        lqw.eq(StringUtils.isNotBlank(bo.getContact()), IePocontactinfo::getContact, bo.getContact());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), IePocontactinfo::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getZipCode()), IePocontactinfo::getZipCode, bo.getZipCode());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), IePocontactinfo::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getFax()), IePocontactinfo::getFax, bo.getFax());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), IePocontactinfo::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), IePocontactinfo::getAddr, bo.getAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getControla()), IePocontactinfo::getControla, bo.getControla());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxcode()), IePocontactinfo::getTaxcode, bo.getTaxcode());
        lqw.like(StringUtils.isNotBlank(bo.getBankname()), IePocontactinfo::getBankname, bo.getBankname());
        lqw.eq(StringUtils.isNotBlank(bo.getTaxno()), IePocontactinfo::getTaxno, bo.getTaxno());
        lqw.eq(StringUtils.isNotBlank(bo.getCocode()), IePocontactinfo::getCocode, bo.getCocode());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), IePocontactinfo::getRemark, bo.getRemark());
        return lqw;
    }

    /**
     * 新增国内采购合同-联系信息
     *
     * @param bo 国内采购合同-联系信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IePocontactinfoBo bo) {
        IePocontactinfo add = MapstructUtils.convert(bo, IePocontactinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPOContactInfoID(add.getPOContactInfoID());
        }
        return flag;
    }

    /**
     * 修改国内采购合同-联系信息
     *
     * @param bo 国内采购合同-联系信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IePocontactinfoBo bo) {
        IePocontactinfo update = MapstructUtils.convert(bo, IePocontactinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IePocontactinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除国内采购合同-联系信息信息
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
     * @param IePocontactinfoBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IePocontactinfoBo> IePocontactinfoBos) {
        List<IePocontactinfo> IePocontactinfos = BeanUtil.copyToList(IePocontactinfoBos, IePocontactinfo.class);
        return baseMapper.saveBatchCom(IePocontactinfos);
    }
}
