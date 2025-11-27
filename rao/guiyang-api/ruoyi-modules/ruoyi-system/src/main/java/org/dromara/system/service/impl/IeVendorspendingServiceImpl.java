package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.alibaba.nacos.shaded.com.google.common.base.Preconditions;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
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
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.*;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.IeTransportcotItemEnum;
import org.dromara.system.mapper.*;
import org.dromara.system.service.IIeVendcontpersonpendingService;
import org.dromara.system.service.IIeVendemployeependingService;
import org.dromara.system.service.IIeVendorsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.dromara.system.service.IIeVendorspendingService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 商品准入主表Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-18
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeVendorspendingServiceImpl extends ServiceImpl<IeVendorspendingMapper, IeVendorspending> implements IIeVendorspendingService {

    private final IeVendorspendingMapper baseMapper;
    private final CommFuncServiceImpl commFuncService;
    private final IeVendorsMapper ieVendorsMapper;
    private final IeContactBlacklistMapper ieContactBlacklistMapper;

    private final IeBankspendingMapper ieBankspendingMapper;

    private final IIeVendemployeependingService iIeVendemployeependingService;

    private final IIeVendorsService ieVendorsService;


    @Autowired
    private VEmpMapper vempmapper;

    private final IIeVendcontpersonpendingService iIeVendcontpersonpendingService;

    /**
     * 查询商品准入主表
     *
     * @param vendorno 主键
     * @return 商品准入主表
     */
    @Override
    public IeVendorspendingVo queryById(String vendorno){

        IeVendorspendingBo bo = new IeVendorspendingBo() ;
        bo.setVendorno(vendorno);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);
        TableDataInfo<IeVendorspendingVo> res = this.queryPageListV(bo, pageQuery);
        IeVendorspendingVo ieVendorspendingVo = res.getRows().get(0);

        //获取子表信息
        IeVendcontpersonpendingBo ieVendcontpersonpendingBo = new IeVendcontpersonpendingBo();
        ieVendcontpersonpendingBo.setVendorNo(ieVendorspendingVo.getVendorno());
        List<IeVendcontpersonpendingVo> personVos = iIeVendcontpersonpendingService.queryList(ieVendcontpersonpendingBo);
        ieVendorspendingVo.setIeVendcontpersonVos(personVos);

        IeVendemployeependingBo ieVendemployeependingBo = new IeVendemployeependingBo();
        ieVendemployeependingBo.setVendorno(ieVendorspendingVo.getVendorno());
        List<IeVendemployeependingVo> employeeVos = iIeVendemployeependingService.queryListEx(ieVendemployeependingBo);
        ieVendorspendingVo.setIeVendemployeeVos(employeeVos);


        LambdaQueryWrapper<IeBankspending> banklqw = Wrappers.lambdaQuery(IeBankspending.class);
        banklqw.eq(IeBankspending::getCustNo, ieVendorspendingVo.getVendorno());
        List<IeBankspendingVo> bankVos = ieBankspendingMapper.selectVoList(banklqw);

        ieVendorspendingVo.setAccountNoList(bankVos);



        return ieVendorspendingVo;
    }

    /**
     * 分页查询商品准入主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入主表分页列表
     */
    @Override
    public TableDataInfo<IeVendorspendingVo> queryPageList(IeVendorspendingBo bo, PageQuery pageQuery) {
        return this.queryPageListV(bo, pageQuery);
    }

    /**
     * 查询符合条件的商品准入主表列表
     *
     * @param bo 查询条件
     * @return 商品准入主表列表
     */
    @Override
    public List<IeVendorspendingVo> queryList(IeVendorspendingBo bo) {
        LambdaQueryWrapper<IeVendorspending> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IeVendorspending> buildQueryWrapper(IeVendorspendingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeVendorspending> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getConamec()), IeVendorspending::getConamec, bo.getConamec());
        lqw.eq(StringUtils.isNotBlank(bo.getVendorno()), IeVendorspending::getVendorno, bo.getVendorno());
        lqw.eq(bo.getQsrzz() != null, IeVendorspending::getQsrzz, bo.getQsrzz());
        lqw.eq(bo.getAdminId() != null, IeVendorspending::getAdminId, bo.getAdminId());
        lqw.like(StringUtils.isNotBlank(bo.getAdminName()), IeVendorspending::getAdminName, bo.getAdminName());
        lqw.like(StringUtils.isNotBlank(bo.getAdminNickname()), IeVendorspending::getAdminNickname, bo.getAdminNickname());
        lqw.eq(StringUtils.isNotBlank(bo.getLiushuihao()), IeVendorspending::getLiushuihao, bo.getLiushuihao());
        lqw.eq(StringUtils.isNotBlank(bo.getShouliStatus()), IeVendorspending::getShouliStatus, bo.getShouliStatus());
        lqw.eq(bo.getShouliDate() != null, IeVendorspending::getShouliDate, bo.getShouliDate());
        if(StringUtils.isNotBlank(bo.getTijiaoStatus())){
            if (bo.getTijiaoStatus().equals("A")){

            }else if (bo.getTijiaoStatus().equals("N") || bo.getTijiaoStatus().equals("Y")){
                lqw.eq(StringUtils.isNotBlank(bo.getTijiaoStatus()), IeVendorspending::getTijiaoStatus, bo.getTijiaoStatus());
             }

        }

        lqw.eq(bo.getTijiaoDate() != null, IeVendorspending::getTijiaoDate, bo.getTijiaoDate());
        lqw.eq(StringUtils.isNotBlank(bo.getDenymsg1()), IeVendorspending::getDenymsg1, bo.getDenymsg1());
        lqw.like(StringUtils.isNotBlank(bo.getAbbreviation()), IeVendorspending::getAbbreviation, bo.getAbbreviation());
        lqw.apply(params.get("beginShouliDate") != null && params.get("endShouliDate") != null,
            "ie_vendorspending.shouliDate BETWEEN {0} AND {1}", params.get("beginShouliDate"), params.get("endShouliDate"));
        lqw.apply(params.get("beginContactDate") != null && params.get("endContactDate") != null,
            "ie_vendorspending.ContactDate BETWEEN {0} AND {1}", params.get("beginContactDate"), params.get("endContactDate"));
        return lqw;
    }

    /**
     * 新增商品准入主表
     *
     * @param bo 商品准入主表
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IeVendorspendingBo bo) {
        IeVendorspending add = MapstructUtils.convert(bo, IeVendorspending.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setVendorno(add.getVendorno());
        }
        return flag;
    }

    /**
     * 修改商品准入主表
     *
     * @param bo 商品准入主表
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IeVendorspendingBo bo) {
        IeVendorspending update = MapstructUtils.convert(bo, IeVendorspending.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IeVendorspending entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品准入主表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        ieBankspendingMapper.delete(new LambdaQueryWrapper<IeBankspending>().in(IeBankspending::getCustNo,ids));

        iIeVendemployeependingService.deleteByVendornoList(ids);
        iIeVendcontpersonpendingService.deleteByVendornoList(ids);

        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param IeVendorspendingBos
     * @return
    */
    @Override
    public boolean insertBatch(List<IeVendorspendingBo> IeVendorspendingBos) {
        List<IeVendorspending> IeVendorspendings = BeanUtil.copyToList(IeVendorspendingBos, IeVendorspending.class);
        return baseMapper.saveBatchCom(IeVendorspendings);
    }



    /**
     * 新增
     *
     * @param bo
     * @return
     */
    @Override
    public String add(IeVendorspendingBo bo) {

        String cst04 = Convert.toStr(commFuncService.getNextObjno("CST04", ""));
        IeVendorspending ieVendorspending = MapstructUtils.convert(bo, IeVendorspending.class);

        ieVendorspending.setVendorno(cst04);
        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, userId);
        VEmp vemp = vempmapper.selectOne(vEmpLambdaQueryWrapper);

        //生成流水号
        String  lishuihao = LoginHelper.getLoginUser().getUsername()+ DateUtil.format(DateUtil.date(), "yyyyMMddHHmmss") + RandomUtil.randomInt(10000, 99999);
        ieVendorspending.setLiushuihao(lishuihao);
        ieVendorspending.setAdminId(userId);
        ieVendorspending.setAdminName(vemp.getEmployeeno());
        ieVendorspending.setAdminNickname(vemp.getEmployeename());

        LambdaQueryWrapper<IeVendors> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeVendors::getConamec, ieVendorspending.getConamec());
        Long nameCount = ieVendorsMapper.selectCount(lqw);
        if (nameCount > 0 ) {
            throw new ServiceException("公司名称已存在，不能添加");
        }



        int i = ieVendorsMapper.selectCountByRiskBasedata(ieVendorspending.getConamee());

        Preconditions.checkArgument(i == 0, "该公司已被制裁，不能添加");
        lqw.clear();
        lqw.eq(IeVendors::getTaxno, ieVendorspending.getTaxno());
        Long taxnaoCount = ieVendorsMapper.selectCount(lqw);
        Preconditions.checkArgument(taxnaoCount == 0, "该税号已存在，不能添加");

        checkbfsave(ieVendorspending);


        Object nextObjno = commFuncService.getNextObjno("VD05", "");

        ieVendorspending.setVendorno(nextObjno.toString());
        ieVendorspending.setContactDate(new Date());


        Long deptId = Long.valueOf(vemp.getDeptid());
        ieVendorspending.setEmpid(userId);
        ieVendorspending.setDeptId(deptId);
        ieVendorspending.setEmployeeId(userId);


        if (CollectionUtils.isNotEmpty(bo.getInsertContpersonList())) {
            bo.getInsertContpersonList().forEach(item -> {
                item.setVendorNo(ieVendorspending.getVendorno());
            });
            iIeVendcontpersonpendingService.insertBatch(bo.getInsertContpersonList());
        }

        List<IeBankspendingBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBankspending> convert = MapstructUtils.convert(accountNoList, IeBankspending.class);
            convert.forEach(item -> {
                item.setCustNo(ieVendorspending.getVendorno());
                item.setItem1(IeTransportcotItemEnum.TRANSPORTCOT_ITEM.getCode());
            });
            ieVendorspending.setAccountno(convert.get(0).getAccountNo());
            ieBankspendingMapper.insertBatch(convert);
        }


        if(CollectionUtils.isNotEmpty(bo.getInsertEmployeeList())){
            List<IeVendemployeependingBo> insertEmployeeList = bo.getInsertEmployeeList();
            insertEmployeeList.forEach(item -> {
                item.setVendorno(ieVendorspending.getVendorno());
            });
            iIeVendemployeependingService.insertBatch(insertEmployeeList);
        }
        boolean flag = baseMapper.insert(ieVendorspending) > 0;
        if (flag) {
            bo.setVendorno(ieVendorspending.getVendorno());
        }
        return ieVendorspending.getVendorno();




    }

    /**
     * 编辑
     *
     * @param bo
     * @return
     */
    @Override
    public String edit(IeVendorspendingBo bo) {
        IeVendorspending update = MapstructUtils.convert(bo, IeVendorspending.class);
        checkbfsave(update);
        LoginUser loginUser = LoginHelper.getLoginUser();
        String sqlserverusertype = loginUser.getSqlserverusertype();

        IeVendorspendingVo oldieVendorspendingVo = this.queryById(bo.getVendorno());

        if(ObjectUtil.equals("outer", sqlserverusertype)){
            //验证oldieInvoices.getShouliStatus()是否 匹配 "Y", "E" ，用数组匹配
            String[] shouliStatus = {"D", "E"};
            String[] shouliStatus2 = {"B"};
            if (ArrayUtil.contains(shouliStatus, oldieVendorspendingVo.getShouliStatus())) {
                throw new ServiceException("单据状态锁定中");
            } else if (ArrayUtil.contains(shouliStatus2, oldieVendorspendingVo.getShouliStatus())) {
                update.setShouliStatus("N");
                update.setTijiaoStatus("N");
            }

        }


        if (CollectionUtils.isNotEmpty(bo.getInsertContpersonList())) {
            bo.getInsertContpersonList().forEach(item -> {
                item.setVendorNo(update.getVendorno());
            });
            iIeVendcontpersonpendingService.insertBatch(bo.getInsertContpersonList());

        }
        if (CollectionUtils.isNotEmpty(bo.getUpdateContpersonList())) {
            iIeVendcontpersonpendingService.updateBatch(bo.getUpdateContpersonList());
        }
        if (CollectionUtils.isNotEmpty(bo.getDeleteContpersonList())) {
            iIeVendcontpersonpendingService.deleteWithValidByIds(bo.getDeleteContpersonList(), false);
        }

        List<IeBankspendingBo> accountNoList = bo.getInsertAccountNoList();
        if (CollectionUtils.isNotEmpty(accountNoList)) {
            List<IeBankspending> convert = MapstructUtils.convert(accountNoList, IeBankspending.class);
            convert.forEach(item -> {
                item.setCustNo(update.getVendorno());
                item.setItem1(IeTransportcotItemEnum.TRANSPORTCOT_ITEM.getCode());
            });
            update.setAccountno(convert.get(0).getAccountNo());
            ieBankspendingMapper.saveBatchCom(convert);
        }
        List<IeBankspendingBo> updateAccountNoList = bo.getUpdateAccountNoList();
        if (CollectionUtils.isNotEmpty(updateAccountNoList)) {
            List<IeBankspending> convert = MapstructUtils.convert(updateAccountNoList, IeBankspending.class);
            ieBankspendingMapper.updateBatchById(convert);
            update.setAccountno(convert.get(0).getAccountNo());
        }
        List<String> deleteAccountNoList = bo.getDeleteAccountNoList();
        if (CollectionUtils.isNotEmpty(deleteAccountNoList)) {
            ieBankspendingMapper.deleteBatchIds(deleteAccountNoList);
        }
        if(CollectionUtils.isNotEmpty(bo.getInsertEmployeeList())){
            iIeVendemployeependingService.deleteByVendorno(update.getVendorno());
            List<IeVendemployeependingBo> insertEmployeeList = bo.getInsertEmployeeList();
            insertEmployeeList.forEach(item -> {
                item.setVendorno(update.getVendorno());
            });
            iIeVendemployeependingService.insertBatch(insertEmployeeList);
        }





        baseMapper.updateById(update);
        return  update.getVendorno();
    }
    private final IeTable3xMapper ieTable3xMapper;

    @Override
    public TableDataInfo<IeVendorspendingVo> queryPageListV(IeVendorspendingBo bo, PageQuery pageQuery) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        LambdaQueryWrapper<IeVendorspending> lqw = buildQueryWrapper(bo);
        if (StrUtil.equals("inner", loginUser.getSqlserverusertype())) {

            lqw.eq(ObjectUtil.isEmpty(bo.getTijiaoStatus()),IeVendorspending::getTijiaoStatus, "Y");
        } else {

            lqw.eq(IeVendorspending::getEmployeeId, loginUser.getEmployeeid());

        }
        Page<IeVendorspendingVo> result = baseMapper.queryPageListV(pageQuery.build(), lqw);
        List<IeVendorspendingVo> listre = result.getRecords();
        LambdaQueryWrapper<IeTable3x> table3xLqw = Wrappers.lambdaQuery();
        table3xLqw.in(IeTable3x::getRefObj, "VendorGrade", "VendorStatus", "CmpSt", "CoType");
        List<IeTable3x> table3xList = ieTable3xMapper.selectList(table3xLqw);
        CommTools.clearStrBlank(table3xList);
        Map<String, List<IeTable3x>> tableMap = table3xList.stream().collect(Collectors.groupingBy(IeTable3x::getRefObj, Collectors.toList()));
        CommTools.clearStrBlank(listre);
        listre.forEach(ieVendorsVo -> {
            ieVendorsVo.setGradeName(getRefValue(tableMap, "VendorGrade", ieVendorsVo.getGrade()));
            ieVendorsVo.setStatusName(getRefValue(tableMap, "VendorStatus", ieVendorsVo.getStatus()));
            ieVendorsVo.setCompetionsituationName(getRefValue(tableMap, "CmpSt", ieVendorsVo.getCompetionsituation()));
            ieVendorsVo.setCotypeName(getRefValue(tableMap, "CoType", ieVendorsVo.getCotype()));
        });
        //去除字符串属性的前后空格
        return TableDataInfo.build(result);
    }




    private Boolean checkbfsave(IeVendorspending ieVendorspending) {
        LambdaQueryWrapper<IeContactBlacklist> lqw = Wrappers.lambdaQuery();
        lqw.eq(IeContactBlacklist::getDoctype, "GCHMD");
        lqw.eq(IeContactBlacklist::getFlag1, 1);
        lqw.in(IeContactBlacklist::getAuditstatus, "Y1,Y2,Y");
        lqw.eq(IeContactBlacklist::getConame, ieVendorspending.getConamee());
        Long l = ieContactBlacklistMapper.selectCount(lqw);
        Preconditions.checkArgument(l == 0, "该公司存在黑名单中，不能修改或录入");

        return true;
    }

    public String getRefValue(Map<String, List<IeTable3x>> tableMap, String refObj, String refvalueE){
        List<IeTable3x> ieTable3xes = tableMap.get(refObj);
        if(CollectionUtils.isNotEmpty(ieTable3xes)){
            Map<String, String> collect = ieTable3xes.stream().collect(Collectors.toMap(IeTable3x::getRefvalueE, IeTable3x::getRefValue));
            return collect.get(refvalueE);
        }
        return "";
    }

    /**
     * 提交审核
     * @param param
     */

    @Override
    public void tijiaoshenhe(JSONObject param) {
        String vendorno = param.getStr("vendorno");
        if(ObjectUtil.isEmpty(vendorno)){
            throw new ServiceException("无效编号");
        }

        IeVendorspendingVo ieVendorspendingVo = this.queryById(vendorno);

        if(ObjectUtil.isEmpty(ieVendorspendingVo)){
            throw new ServiceException("查询不到对应单据");
        }
        String[] tijiaoStatus = {"Y"};
        if (ArrayUtil.contains(tijiaoStatus, ieVendorspendingVo.getTijiaoStatus())) {
            throw new ServiceException("单据状态锁定中,不能提交审批");
        }

        LambdaUpdateWrapper<IeVendorspending> luw = Wrappers.lambdaUpdate(IeVendorspending.class);
        luw.eq(IeVendorspending::getVendorno, vendorno);
        luw.set(IeVendorspending::getTijiaoStatus, "Y");
        luw.set(IeVendorspending::getTijiaoDate, DateUtil.now());

        baseMapper.update(luw);
    }

    /**
     * 通过审批
     * @param ieVendorspendingbo
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void passshenpi(IeVendorspendingBo ieVendorspendingbo) {
        LoginUser loginUser = LoginHelper.getLoginUser();

        if(ObjectUtil.isEmpty(ieVendorspendingbo.getVendorno())){
            throw new ServiceException("无效编号");
        }

        IeVendorspendingVo ieVendorspendingVo = this.queryById(ieVendorspendingbo.getVendorno());

        if (ObjectUtil.equals("E", ieVendorspendingVo.getShouliStatus())){
            throw new ServiceException("已受理完成");
        }


        String[] shouliStatus = {"B","D"};
        if (ArrayUtil.contains(shouliStatus, ieVendorspendingVo.getShouliStatus())) {
            throw new ServiceException("当前状态不能审核");
        }


        String sqlserverusertype = loginUser.getSqlserverusertype();
        if(ObjectUtil.equals("outer", sqlserverusertype) && !ObjectUtil.equals(ieVendorspendingVo.getEmployeeId(), loginUser.getEmployeeid()) ){
            throw new ServiceException("无法查阅该信息");
        }


        IeVendorsBo insertIeVendorsBo = BeanUtil.toBean(ieVendorspendingVo, IeVendorsBo.class);

        //获取联系信息
//        iIeVendcontpersonpendingService.queryList()
        List<IeVendcontpersonpendingVo> ieVendcontpersonVos = ieVendorspendingVo.getIeVendcontpersonVos();
        List<IeVendcontpersonBo> ieVendcontpersonBos = BeanUtil.copyToList(ieVendcontpersonVos, IeVendcontpersonBo.class);

        insertIeVendorsBo.setInsertContpersonList(ieVendcontpersonBos);

        List<IeVendemployeependingVo> ieVendemployeeVos = ieVendorspendingVo.getIeVendemployeeVos();
        List<IeVendemployeeBo> ieVendemployeeBos = BeanUtil.copyToList(ieVendemployeeVos, IeVendemployeeBo.class);

        insertIeVendorsBo.setInsertEmployeeList(ieVendemployeeBos);

        List<IeBankspendingVo> accountNoList = ieVendorspendingVo.getAccountNoList();
        List<IeBanksBo> ieBanksBos = BeanUtil.copyToList(accountNoList, IeBanksBo.class);

        insertIeVendorsBo.setInsertAccountNoList(ieBanksBos);

        ieVendorsService.insertByBo(insertIeVendorsBo);

        //修改受理表信息
        IeVendorspendingBo tempinvoicesdata = new IeVendorspendingBo();
        tempinvoicesdata.setShouliStatus("E");
        tempinvoicesdata.setVendorno(ieVendorspendingVo.getVendorno());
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
        String vendorno = param.getStr("vendorno");

        if(ObjectUtil.isEmpty(vendorno)){
            throw new ServiceException("无效编号");
        }

        String type = param.getStr("type");
        String denymsg1 = param.getStr("denymsg1");
        String[] denyType = {"B","D"};
        if (!ArrayUtil.contains(denyType, type)) {
            throw new ServiceException("错误申请类型");
        }


        LambdaUpdateWrapper<IeVendorspending> luw = Wrappers.lambdaUpdate(IeVendorspending.class);
        luw.eq(IeVendorspending::getVendorno, vendorno);
        luw.set(IeVendorspending::getShouliStatus, type);
        luw.set(IeVendorspending::getDenymsg1, denymsg1);
//        luw.set(IeVendorspending::getTijiaoStatus, "N");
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
