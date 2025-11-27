package org.dromara.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeCmpytinfot;
import org.dromara.system.domain.IeInvcontactinfo;
import org.dromara.system.domain.bo.IeInvcontactinfoBo;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
import org.dromara.system.mapper.IeCmpytinfotMapper;
import org.dromara.system.mapper.IeInvcontactinfoMapper;
import org.dromara.system.service.IIeInvcontactinfoService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 单证联系信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-07
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeInvcontactinfoServiceImpl extends ServiceImpl<IeInvcontactinfoMapper,IeInvcontactinfo> implements IIeInvcontactinfoService {

    private final IeInvcontactinfoMapper baseMapper;

    /**
     * 查询单证联系信息
     *
     * @param ContactInfoID 主键
     * @return 单证联系信息
     */
    @Override
    public IeInvcontactinfoVo queryById(Long ContactInfoID){
        return baseMapper.selectVoById(ContactInfoID);
    }

    /**
     * 分页查询单证联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证联系信息分页列表
     */
    @Override
    public TableDataInfo<IeInvcontactinfoVo> queryPageList(IeInvcontactinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IeInvcontactinfo> lqw = buildQueryWrapper(bo);
        Page<IeInvcontactinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<IeInvcontactinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的单证联系信息列表
     *
     * @param bo 查询条件
     * @return 单证联系信息列表
     */
    @Override
    public List<IeInvcontactinfoVo> queryList(IeInvcontactinfoBo bo) {
        LambdaQueryWrapper<IeInvcontactinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeInvcontactinfo> buildQueryWrapper(IeInvcontactinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeInvcontactinfo> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增单证联系信息
     *
     * @param bo 单证联系信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeInvcontactinfoBo bo) {
        IeInvcontactinfo add = MapstructUtils.convert(bo, IeInvcontactinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setContactInfoID(add.getContactInfoID());
        }
        return flag;
    }

    /**
     * 修改单证联系信息
     *
     * @param bo 单证联系信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeInvcontactinfoBo bo) {
        IeInvcontactinfo update = MapstructUtils.convert(bo, IeInvcontactinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeInvcontactinfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除单证联系信息信息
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
     * 获取联系人信息
     *
     * @param InvoiceNo
     * @return
     */
    @Override
    public HashMap<String, Object> getInvContactInfoByInvoiceNo(String InvoiceNo) {


        LambdaQueryWrapper<IeInvcontactinfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeInvcontactinfo::getInvoiceNo, InvoiceNo);
        List<IeInvcontactinfo> ieInvcontactinfos = baseMapper.selectList(lqw);
        CommTools.clearStrBlank(ieInvcontactinfos);
        List<IeInvcontactinfoVo> ieInvcontactinfoVos = BeanUtil.copyToList(ieInvcontactinfos, IeInvcontactinfoVo.class);

        HashMap<String, Object> objectObjectHashMap = MapUtil.newHashMap();
        CollUtil.map(ieInvcontactinfoVos, obj->{
            if (obj.getControla().equals("B")){
                objectObjectHashMap.put("B",obj);
            }else if (obj.getControla().equals("C")){
                objectObjectHashMap.put("C",obj);
            }
            return obj;
        },false);
//        IeInvcontactinfoVo oneByField = CollUtil.findOneByField(ieInvcontactinfoVos, "Controla", "B");
        return objectObjectHashMap;
    }

    @Override
    public boolean insertBatch(List<IeInvcontactinfoBo> ieInvcontactinfoBos) {
        List<IeInvcontactinfo> ieInvcontactinfos = BeanUtil.copyToList(ieInvcontactinfoBos, IeInvcontactinfo.class);
        return baseMapper.saveBatchCom(ieInvcontactinfos);
    }

    @Override
    public void updateList(ArrayList<IeInvcontactinfo> ieInvcontactinfos) {
        List<IeInvcontactinfo> ieInvcontactinfosclone = BeanUtil.copyToList(ieInvcontactinfos, IeInvcontactinfo.class);
        CollUtil.map(ieInvcontactinfosclone, obj->{
            obj.setUniqueid(null);
            return obj;
        },false);
        baseMapper.updateBatchById(ieInvcontactinfosclone);
    }

    @Override
    public boolean removeallByinvoiceNos(String[] invoiceNos) {
        QueryWrapper<IeInvcontactinfo> qw = new QueryWrapper<>();
        qw.in("InvoiceNo", invoiceNos);
        int delete = baseMapper.delete(qw);
        return delete > 0;
    }
    @Autowired
    private IeCmpytinfotMapper ieCmpytinfotMapper;
    @Override
    public IeCmpytinfotVo getDefContactInfo() {
//        LoginUser loginUser = LoginHelper.getLoginUser();
        QueryWrapper<IeCmpytinfot> qw = new QueryWrapper<>();
        qw.in("control", "Y");
        IeCmpytinfotVo ieCmpytinfotVo = ieCmpytinfotMapper.selectVoOne(qw);

        return ieCmpytinfotVo;
    }
}
