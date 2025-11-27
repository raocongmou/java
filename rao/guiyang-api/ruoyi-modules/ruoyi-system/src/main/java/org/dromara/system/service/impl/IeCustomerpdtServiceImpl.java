package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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
import org.dromara.system.domain.IeInvoicespending;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.dromara.system.domain.vo.IeInvoicespendingVo;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.IeCustomerpdtBo;
import org.dromara.system.domain.vo.IeCustomerpdtVo;
import org.dromara.system.domain.IeCustomerpdt;
import org.dromara.system.mapper.IeCustomerpdtMapper;
import org.dromara.system.service.IIeCustomerpdtService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品准入Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-15
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeCustomerpdtServiceImpl extends ServiceImpl<IeCustomerpdtMapper, IeCustomerpdt> implements IIeCustomerpdtService {

    private final IeCustomerpdtMapper baseMapper;

    /**
     * 查询商品准入
     *
     * @param pkid 主键
     * @return 商品准入
     */
    @Override
    public IeCustomerpdtVo queryById(Long pkid){
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);
        LambdaQueryWrapper<IeCustomerpdt> lqw = Wrappers.lambdaQuery(IeCustomerpdt.class);
        lqw.eq(IeCustomerpdt::getPkid, pkid);
        Page<IeCustomerpdtVo> ieCustomerpdtVoPage = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        return ieCustomerpdtVoPage.getRecords().get(0);
    }

    /**
     * 分页查询商品准入列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入分页列表
     */
    @Override
    public TableDataInfo<IeCustomerpdtVo> queryPageList(IeCustomerpdtBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        LambdaQueryWrapper<IeCustomerpdt> lqw = buildQueryWrapper(bo);
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

            lqw.eq(ObjectUtil.isEmpty(bo.getTijiaoStatus()),IeCustomerpdt::getTijiaoStatus, "Y");
        } else {
            lqw.eq(IeCustomerpdt::getCustid, loginUser.getEmployeeid());
        }



        Page<IeCustomerpdtVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        List<IeCustomerpdtVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品准入列表
     *
     * @param bo 查询条件
     * @return 商品准入列表
     */
    @Override
    public List<IeCustomerpdtVo> queryList(IeCustomerpdtBo bo) {
        LambdaQueryWrapper<IeCustomerpdt> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeCustomerpdt> buildQueryWrapper(IeCustomerpdtBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeCustomerpdt> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getCustid() != null, IeCustomerpdt::getCustid, bo.getCustid());
        lqw.eq(StringUtils.isNotBlank(bo.getHscode()), IeCustomerpdt::getHscode, bo.getHscode());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamec()), IeCustomerpdt::getPdtnamec, bo.getPdtnamec());
        lqw.eq(StringUtils.isNotBlank(bo.getPdtnamee()), IeCustomerpdt::getPdtnamee, bo.getPdtnamee());
        lqw.eq(StringUtils.isNotBlank(bo.getDistrict()), IeCustomerpdt::getDistrict, bo.getDistrict());
        lqw.eq(StringUtils.isNotBlank(bo.getShipmark()), IeCustomerpdt::getShipmark, bo.getShipmark());
        lqw.eq(StringUtils.isNotBlank(bo.getSbys()), IeCustomerpdt::getSbys, bo.getSbys());
        lqw.eq(StringUtils.isNotBlank(bo.getUnit1()), IeCustomerpdt::getUnit1, bo.getUnit1());
        lqw.eq(StringUtils.isNotBlank(bo.getUnit2()), IeCustomerpdt::getUnit2, bo.getUnit2());
        lqw.eq(bo.getAtr() != null, IeCustomerpdt::getAtr, bo.getAtr());
        lqw.eq(bo.getDtra() != null, IeCustomerpdt::getDtra, bo.getDtra());
        lqw.eq(bo.getPkid() != null, IeCustomerpdt::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getShouliStatus()), IeCustomerpdt::getShouliStatus, bo.getShouliStatus());
//        lqw.eq(bo.getShouliDate() != null, IeCustomerpdt::getShouliDate, bo.getShouliDate());

        lqw.between(params.get("beginshouliDate") != null && params.get("endshouliDate") != null,
            IeCustomerpdt::getShouliDate, params.get("beginshouliDate"), StrUtil.format("{} 23:59:59",params.get("endshouliDate")));

//        lqw.eq(StringUtils.isNotBlank(bo.getTijiaoStatus()), IeCustomerpdt::getTijiaoStatus, bo.getTijiaoStatus());

        if(StringUtils.isNotBlank(bo.getTijiaoStatus())){
            if (bo.getTijiaoStatus().equals("A")){

            }else if (bo.getTijiaoStatus().equals("N") || bo.getTijiaoStatus().equals("Y")){
                lqw.eq(StringUtils.isNotBlank(bo.getTijiaoStatus()), IeCustomerpdt::getTijiaoStatus, bo.getTijiaoStatus());
            }

        }

        lqw.eq(bo.getTijiaoDate() != null, IeCustomerpdt::getTijiaoDate, bo.getTijiaoDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDenymsg1()), IeCustomerpdt::getDenymsg1, bo.getDenymsg1());
        lqw.eq(StringUtils.isNotBlank(bo.getDistrictcode()), IeCustomerpdt::getDistrictcode, bo.getDistrictcode());
        return lqw;
    }

    /**
     * 新增商品准入
     *
     * @param bo 商品准入
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeCustomerpdtBo bo) {
        IeCustomerpdt add = MapstructUtils.convert(bo, IeCustomerpdt.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改商品准入
     *
     * @param bo 商品准入
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeCustomerpdtBo bo) {
        IeCustomerpdt update = MapstructUtils.convert(bo, IeCustomerpdt.class);
        validEntityBeforeSave(update);
        LoginUser loginUser = LoginHelper.getLoginUser();
        String sqlserverusertype = loginUser.getSqlserverusertype();

        IeCustomerpdtVo oldieCustomerpdtVo = this.queryById(bo.getPkid());

        if(ObjectUtil.equals("outer", sqlserverusertype)){
            //验证oldieInvoices.getShouliStatus()是否 匹配 "Y", "E" ，用数组匹配
            String[] shouliStatus = {"D", "E"};
            String[] shouliStatus2 = {"B"};
            if (ArrayUtil.contains(shouliStatus, oldieCustomerpdtVo.getShouliStatus())) {
                throw new ServiceException("单据状态锁定中");
            } else if (ArrayUtil.contains(shouliStatus2, oldieCustomerpdtVo.getShouliStatus())) {
                update.setShouliStatus("N");
                update.setTijiaoStatus("N");
            }

        }
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeCustomerpdt entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品准入信息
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
     * @param IeCustomerpdtBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeCustomerpdtBo> IeCustomerpdtBos) {
        List<IeCustomerpdt> IeCustomerpdts = BeanUtil.copyToList(IeCustomerpdtBos, IeCustomerpdt.class);
        return baseMapper.saveBatchCom(IeCustomerpdts);
    }

    /**
     * 提交审核
     * @param param
     */
    @Override
    public void tijiaoshenhe(JSONObject param) {
        Integer pkid = param.getInt("pkid");
        if(ObjectUtil.isEmpty(pkid)){
            throw new ServiceException("无效编号");
        }
        LambdaQueryWrapper<IeCustomerpdt> lqw = Wrappers.lambdaQuery(IeCustomerpdt.class);
        lqw.eq(IeCustomerpdt::getPkid, pkid);
        IeCustomerpdtVo ieCustomerpdtVo = baseMapper.selectVoOne(lqw, false);

        if(ObjectUtil.isEmpty(ieCustomerpdtVo)){
            throw new ServiceException("查询不到对应单据");
        }
        String[] tijiaoStatus = {"Y"};
        if (ArrayUtil.contains(tijiaoStatus, ieCustomerpdtVo.getTijiaoStatus())) {
            throw new ServiceException("单据状态锁定中,不能提交审批");
        }

        LambdaUpdateWrapper<IeCustomerpdt> luw = Wrappers.lambdaUpdate(IeCustomerpdt.class);
        luw.eq(IeCustomerpdt::getPkid, pkid);
        luw.set(IeCustomerpdt::getTijiaoStatus, "Y");
        luw.set(IeCustomerpdt::getTijiaoDate, DateUtil.now());

        baseMapper.update(luw);
    }

    /**
     * 通过审核
     * @param param
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void passshenpi(JSONObject param) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        Long pkid = param.getLong("pkid");
        IeCustomerpdtBo ieCustomerpdtBo = new IeCustomerpdtBo();
        ieCustomerpdtBo.setPkid(pkid);

        if(ObjectUtil.isEmpty(ieCustomerpdtBo.getPkid())){
            throw new ServiceException("无效编号");
        }
        LambdaQueryWrapper<IeCustomerpdt> lqw = Wrappers.lambdaQuery(IeCustomerpdt.class);
        lqw.eq(IeCustomerpdt::getPkid, ieCustomerpdtBo.getPkid());
        IeCustomerpdtVo ieCustomerpdtVo = baseMapper.selectVoOne(lqw, false);

        if (ObjectUtil.equals("E", ieCustomerpdtVo.getShouliStatus())){
            throw new ServiceException("已受理完成");
        }


        String[] shouliStatus = {"B","D"};
        if (ArrayUtil.contains(shouliStatus, ieCustomerpdtVo.getShouliStatus())) {
            throw new ServiceException("当前状态不能审批");
        }


        String sqlserverusertype = loginUser.getSqlserverusertype();
        if(ObjectUtil.equals("outer", sqlserverusertype) && !ObjectUtil.equals(ieCustomerpdtVo.getCustid(), loginUser.getEmployeeid()) ){
            throw new ServiceException("无法查阅该信息");
        }


        //修改受理表信息
        IeCustomerpdtBo tempinvoicesdata = new IeCustomerpdtBo();
        tempinvoicesdata.setShouliStatus("E");
        tempinvoicesdata.setPkid(ieCustomerpdtBo.getPkid());
        tempinvoicesdata.setShouliDate(DateUtil.date());
        this.updateByBo(tempinvoicesdata);


    }

    /**
     * 退回和不予受理按钮
     * @param param
     * @return
     */
    @Override
    public String denyinvo(JSONObject param) {
        Integer pkid = param.getInt("pkid");

        if(ObjectUtil.isEmpty(pkid)){
            throw new ServiceException("无效编号");
        }

        String type = param.getStr("type");
        String denymsg1 = param.getStr("denymsg1");
        String[] denyType = {"B","D"};
        if (!ArrayUtil.contains(denyType, type)) {
            throw new ServiceException("错误申请类型");
        }


        LambdaUpdateWrapper<IeCustomerpdt> luw = Wrappers.lambdaUpdate(IeCustomerpdt.class);
        luw.eq(IeCustomerpdt::getPkid, pkid);
        luw.set(IeCustomerpdt::getShouliStatus, type);
        luw.set(IeCustomerpdt::getDenymsg1, denymsg1);
//        luw.set(IeCustomerpdt::getTijiaoStatus, "N");
        baseMapper.update(luw);

        String remsg = "";
        if(ObjectUtil.equals("B", type)){
            remsg = "退回完成";
        } else if (ObjectUtil.equals("D", type)) {
            remsg = "不予受理完成";
        }


        return remsg;
    }
}
