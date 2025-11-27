package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.*;
import org.dromara.system.domain.bo.HrEntrustinfoBo;
import org.dromara.system.domain.bo.HrWorkexperienceBo;
import org.dromara.system.domain.bo.IaEmployeexBo;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.condition.BaseValueCondition;
import org.dromara.system.domain.excelvo.IaEmployeexExcelVo;
import org.dromara.system.domain.excelvo.WeiTuoFangExcelVo;
import org.dromara.system.domain.vo.HrWorkexperienceVo;
import org.dromara.system.domain.vo.IaEmployeexVo;
import org.dromara.system.domain.vo.SysDictDataVo;
import org.dromara.system.mapper.HrJobpostxMapper;
import org.dromara.system.mapper.IaEmployeexMapper;
import org.dromara.system.mapper.IeJiesuanSMapper;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-25
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IaEmployeexServiceImpl extends ServiceImpl<IaEmployeexMapper, IaEmployeex> implements IIaEmployeexService {

    private final IaEmployeexMapper baseMapper;
    private final IHrEntrustinfoService hrEntrustinfoService;
    @Autowired
    private HrWorkexperienceServiceImpl hrWorkexperienceService;
    private final IeFilesuploadServiceImpl ieFilesuploadService;

    /**
     * 查询用户信息
     *
     * @param EmployeeID 主键
     * @return 用户信息
     */
    @Override
    public IaEmployeexVo queryById(Long EmployeeID) {
        return baseMapper.selectVoById(EmployeeID);
    }

    /**
     * 分页查询员工信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户信息分页列表
     */
    @Override
    public TableDataInfo<IaEmployeexVo> queryPageList(IaEmployeexBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IaEmployeex> lqw = buildQueryWrapper(bo);

        Map<String, Object> params = bo.getParams();
        if (ObjectUtil.isNotEmpty(bo.getEmployeeTypeID())) {
            lqw.eq(IaEmployeex::getEmployeeTypeID, bo.getEmployeeTypeID());
        } else {
            lqw.ne(IaEmployeex::getEmployeeTypeID, 20);
        }

        Page<IaEmployeexVo> result = baseMapper.selectVoPageParse(pageQuery.build(), lqw);
        List<IaEmployeexVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询合作方信息列表
      * @param bo
     * @param pageQuery
     * @return
     */

    @Override
    public TableDataInfo<IaEmployeexVo> queryPageListHzf(IaEmployeexBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IaEmployeex> lqw = buildQueryWrapper(bo);


        Map<String, Object> params = bo.getParams();
        lqw.eq(IaEmployeex::getEmployeeTypeID, 20);

        Page<IaEmployeexVo> result = baseMapper.selectVoPageParse(pageQuery.build(), lqw);
        List<IaEmployeexVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }


    /**
     * 查询合作方信息列表
     * @param bo
     * @param pageQuery
     * @return
     */

    @Override
    public TableDataInfo<IaEmployeexVo> queryPageListHzfWithWork(IaEmployeexBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<IaEmployeex> lqw = buildQueryWrapper(bo);

        if (ObjectUtil.isEmpty(lqw.getSqlSegment())){
            throw new ServiceException("请选择查询条件");
        }

        Map<String, Object> params = bo.getParams();
        lqw.eq(IaEmployeex::getEmployeeTypeID, 20);

        Page<IaEmployeexVo> result = baseMapper.selectVoPageParse(pageQuery.build(), lqw);
        List<IaEmployeexVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户信息列表
     *
     * @param bo 查询条件
     * @return 用户信息列表
     */
    @Override
    public List<IaEmployeexVo> queryList(IaEmployeexBo bo) {
        LambdaQueryWrapper<IaEmployeex> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<IaEmployeex> buildQueryWrapper(IaEmployeexBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IaEmployeex> lqw = Wrappers.lambdaQuery();


        lqw.eq(bo.getSexID() != null, IaEmployeex::getSexID, bo.getSexID());
        lqw.like(bo.getClassification() != null, IaEmployeex::getClassification, bo.getClassification());
        lqw.apply(bo.getDeptname()!=null,"deptname like {0}","%"+bo.getDeptname()+"%");
        lqw.eq(bo.getHomeAddrID() != null, IaEmployeex::getHomeAddrID, bo.getHomeAddrID());
        lqw.eq(bo.getEmployeeID() != null, IaEmployeex::getEmployeeID, bo.getEmployeeID());
        lqw.eq(StringUtils.isNotBlank(bo.getEmployeeNo()), IaEmployeex::getEmployeeNo, bo.getEmployeeNo());
        lqw.like(StringUtils.isNotBlank(bo.getEmployeeName()), IaEmployeex::getEmployeeName, bo.getEmployeeName());
        lqw.like(StringUtils.isNotBlank(bo.getJGDistrict()), IaEmployeex::getJGDistrict, bo.getJGDistrict());
        lqw.like(StringUtils.isNotBlank(bo.getJGPlace()), IaEmployeex::getJGPlace, bo.getJGPlace());
        lqw.eq(bo.getShift() != null, IaEmployeex::getShift, bo.getShift());
        lqw.eq(bo.getJobDutyID() != null, IaEmployeex::getJobDutyID, bo.getJobDutyID());
        lqw.eq(bo.getStrength() != null, IaEmployeex::getStrength, bo.getStrength());
        lqw.like(StringUtils.isNotBlank(bo.getHobby()), IaEmployeex::getHobby, bo.getHobby());
        lqw.like(StringUtils.isNotBlank(bo.getWeakness()), IaEmployeex::getWeakness, bo.getWeakness());
        lqw.eq(bo.getDeptid() != null, IaEmployeex::getDeptid, bo.getDeptid());
//        lqw.eq(bo.getPersonID() != null, IaEmployeex::getPersonID, bo.getPersonID());
//        lqw.eq(bo.getEmployeeTypeID() != null, IaEmployeex::getEmployeeTypeID, bo.getEmployeeTypeID());
        lqw.eq(bo.getEmployeeStatusID() != null, IaEmployeex::getEmployeeStatusID, bo.getEmployeeStatusID());
        /**
         * 合作方成立时间
         */

        lqw.exists(params.get("beginStartdate") != null && params.get("endStartdate") != null,
            StrUtil.format("SELECT 1 FROM hr_entrustinfo WHERE hr_entrustinfo.employeeid=v_ia_employee.EmployeeID AND hr_entrustinfo.startdate BETWEEN N'{}' AND N'{}'",
                params.get("beginStartdate"), params.get("endStartdate")));
        /**
         * 登记时间
         */
        lqw.between(params.get("beginStartingDate") != null && params.get("endStartingDate") != null,
            IaEmployeex::getStartingDate, params.get("beginStartingDate"), params.get("endStartingDate"));
        /**
         * 生日
         */
        lqw.between(params.get("beginBirthDay") != null && params.get("endBirthDay") != null,
            IaEmployeex::getBirthDay, params.get("beginBirthDay"), params.get("endBirthDay"));

        lqw.orderByAsc(IaEmployeex::getEmployeeNo);
        return lqw;
    }

    /**
     * 新增用户信息
     *
     * @param bo 用户信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(IaEmployeexBo bo) {
        IaEmployeex add = MapstructUtils.convert(bo, IaEmployeex.class);
        //判断用户编号是否有重复
        LambdaQueryWrapper<IaEmployeex> lqw = Wrappers.lambdaQuery(IaEmployeex.class);
        lqw.eq(IaEmployeex::getEmployeeNo, bo.getEmployeeNo());
        if (Db.count(lqw) > 0) {
            throw new ServiceException("用户编号重复");
        }
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setEmployeeID(add.getEmployeeID());
        }
        return flag;
    }

    /**
     * 修改用户信息
     *
     * @param bo 用户信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(IaEmployeexBo bo) {
        IaEmployeex update = MapstructUtils.convert(bo, IaEmployeex.class);
        LambdaQueryWrapper<IaEmployeex> checkWrapper = Wrappers.lambdaQuery();
        checkWrapper.eq(IaEmployeex::getEmployeeNo, update.getEmployeeNo())
            .ne(IaEmployeex::getEmployeeID, update.getEmployeeID());
        if (baseMapper.selectCount(checkWrapper) > 0) {
            throw new ServiceException("用户编号已存在");
        }

        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(IaEmployeex entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //做一些业务上的校验,判断是否需要校验
            //检查用户类型是否是20
            LambdaQueryWrapper<IaEmployeex> law = Wrappers.lambdaQuery(IaEmployeex.class);
            law.ne(IaEmployeex::getEmployeeTypeID, 20);
            law.in(IaEmployeex::getEmployeeID, ids);
            long count = Db.count(law);
            if (count > 0 && count != ids.size()) {
                throw new ServiceException("无法删除合作方用户");
            }

        }
        baseMapper.deleteByIds(ids);
        return true;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param IaEmployeexBos
     * @return
     */
    @Override
    public boolean insertBatch(List<IaEmployeexBo> IaEmployeexBos) {
        List<IaEmployeex> IaEmployeexs = BeanUtil.copyToList(IaEmployeexBos, IaEmployeex.class);
        return baseMapper.saveBatchCom(IaEmployeexs);
    }


    public Integer selectDecInvCheckRight(Long userId) {
        QueryWrapper<IaEmployeex> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("employeeid", userId);
        IaEmployeex one = getOne(queryWrapper);
        if (Objects.isNull(one)) {
            return -1;
        }
        Long jgStateID = one.getJGStateID();
        if (Objects.isNull(jgStateID)) {
            return -1;
        }
        return jgStateID.intValue();
    }

    public Page<IaEmployeex> selectListForInvClaim(BaseValueCondition baseValueCondition) {
        QueryWrapper<IaEmployeex> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("EmployeeID", "EmployeeName", "deptid", "employeeno", "firstname");
        queryWrapper.eq("jgcityid", 0);
        String value = baseValueCondition.getValue();
        if (!StringUtils.isEmpty(value)) {
            queryWrapper.like("EmployeeName", value).or().like("employeeno", value);
        }
        Long userId = baseValueCondition.getUserId();
        if (Objects.isNull(userId)) {
            queryWrapper.eq("employeetypeid", 20);
        } else {
            queryWrapper.eq("jobdutyid", userId);  //.or().eq("EmployeeID", userId);
        }
        Page<IaEmployeex> page = new Page<>(baseValueCondition.getPageNum(), baseValueCondition.getPageSize());
        return page(page, queryWrapper);

    }

    public Page<IaEmployeex> selectListForPay(BaseValueCondition baseValueCondition) {
        Page<IaEmployeex> page = new Page<>(baseValueCondition.getPageNum(), baseValueCondition.getPageSize());
        List<IaEmployeex> iaEmployeexes = getBaseMapper().selectListForPay(page, baseValueCondition);
        page.setRecords(iaEmployeexes);
        return page;
    }

    private final IIeJiesuanSService ieJiesuanSService;
    private final IeJiesuanSMapper ieJiesuanSMapper;
    private final IIeTable3xService ieTable3xService;


    /**
     * 导出委托方列表
     */
    @Override
    public List<WeiTuoFangExcelVo> exportWeiTuoFangList(VEmp bo, Integer issearch) {
        //获取委托方列表
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
//            bo.setEmployeeid(1989);
            loginUser.setUserId(1988L);
        }


        QueryWrapper<VEmp> law = buildQueryWrapperForKehu(bo);
        if (StrUtil.isBlank(law.getSqlSegment())) {
            law.eq("v_emp.emp_flag", 0);
        }

        Page<Dict> data = null;

        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);

        if (issearch != null && issearch == 1) {
//            data = ieTable3xService.getkehuForAll(bo, pageQuery);
//            data = baseMapper.exportkehu(law,pageQuery.build());
        } else {
            law.eq("HR_EmployeeX.JobDutyID", loginUser.getEmployeeid());
        }
        data = baseMapper.exportkehu(law, pageQuery.build());
        CommTools.clearStrBlank(data.getRecords());
        QueryWrapper<HrTable3x> query = Wrappers.query(HrTable3x.class);
        query.eq("RefObj", "health");
        List<HrTable3x> list = Db.list(query);
        CommTools.clearStrBlank(list);

        //遍历data，从list中找到对应的值，并赋给data的hezuotype字段
        Map<String, String> refValueMap = CollStreamUtil.toMap(
            list,
            HrTable3x::getRefValueCode,
            HrTable3x::getRefValue
        );

        // 遍历 data，替换 hezuotype
        for (Dict item : data.getRecords()) {
            String currentType = item.getStr("hezuotype");
            String newValue = refValueMap.get(currentType);
            if (newValue != null) {
                item.put("hezuotype", newValue);
            }
        }


        List<WeiTuoFangExcelVo> voList = data.getRecords().stream()
            .map(dict -> {
                WeiTuoFangExcelVo vo = new WeiTuoFangExcelVo();
                BeanUtil.copyProperties(dict, vo);
                return vo;
            }).collect(Collectors.toList());


        return voList;
    }


    /**
     * 获取委托方结转
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public Page<IeConsignJzdetail> getJiezhuan(VEmp bo, PageQuery pageQuery) {

        LambdaQueryWrapper<VEmp> lqw = Wrappers.lambdaQuery(VEmp.class);
        lqw.eq(ObjectUtil.isNotEmpty(bo.getEmployeeid()), VEmp::getEmployeeid, bo.getEmployeeid());
        lqw.eq(StrUtil.isNotBlank(bo.getEmployeeno()), VEmp::getEmployeeno, bo.getEmployeeno());


        Page<IeConsignJzdetail> jiezhuanList = ieJiesuanSMapper.getJiezhuan(lqw, pageQuery.build());

        return jiezhuanList;
    }


    /**
     * 获取委托方列表
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<Dict> getWeiTuoFangList(VEmp bo, PageQuery pageQuery, Integer issearch) {
        //获取委托方列表
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (LoginHelper.isSuperAdmin()) {
            bo.setEmployeeid(1989);
//            loginUser.setUserId(1988L);
        }

        //控制外部用户访问数据内容
        if (!StrUtil.equals("inner", loginUser.getSqlserverusertype())) {
            bo.setEmployeeid(loginUser.getEmployeeid().intValue());
        }

        QueryWrapper<VEmp> law = buildQueryWrapperForKehu(bo);
        Map<String, Object> params = bo.getParams();
        if (StrUtil.isBlank(law.getSqlSegment()) && !StrUtil.equals((String) params.get("all"), "1")) {
            law.eq("emp.emp_flag", 0);
        }

        Page<Dict> data = null;
        if (issearch != null && issearch == 1) {
            //获取全部的
        } else {
            //获取当前登录用户的
            law.eq("empx.JobDutyID", loginUser.getEmployeeid());
        }
        //单独加上租户
        String tenantId = TenantHelper.getTenantId();
        if (StrUtil.isNotBlank(tenantId)){
            law.apply("empx.tenant_id = {0}", tenantId);
        }else{
            throw new ServiceException("无法获取租户信息");
        }

        data = baseMapper.exportkehu(law, pageQuery.build());
        CommTools.clearStrBlank(data.getRecords());

        return TableDataInfo.build(data);
    }

    /**
     * 使用Wrappers查询
     *
     * @param law
     * @return
     */
    @Override
    public IaEmployeexVo queryByWrappers(LambdaQueryWrapper<IaEmployeex> law) {
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageSize(1);
        pageQuery.setPageNum(-1);
        Page<IaEmployeexVo> iaEmployeexVoPage = baseMapper.selectVoPageParse(pageQuery.build(), law);
        if (iaEmployeexVoPage.getTotal() > 0) {
            CommTools.clearStrBlankone(iaEmployeexVoPage.getRecords().get(0));
        }
        return iaEmployeexVoPage.getRecords().get(0);
    }

    /**
     * 添加合作方信息
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public Long addHzf(JSONObject param) {
        //添加主信息
        IaEmployeexBo employeexbo = param.getJSONObject("employeex").toBean(IaEmployeexBo.class);
        employeexbo.setEmployeeTypeID(20L);
        employeexbo.setEmployeeStatusID(1L);
        employeexbo.setHomeAddrID(1L);
        employeexbo.setBirthInFamilyID(1L);
        //EmployeeName只取前10个字符
        employeexbo.setEmployeeName(StrUtil.sub(employeexbo.getEmployeeName(), 0, 10));
        employeexbo.setFlag(0L);
        employeexbo.setGROUPID(0L);

        this.insertByBo(employeexbo);
        //添加基本信息
        HrEntrustinfoBo entrustinfo = param.getJSONObject("entrustinfo").toBean(HrEntrustinfoBo.class);
        entrustinfo.setEmployeeid(employeexbo.getEmployeeID());
        entrustinfo.setTenantId(employeexbo.getTenantId());
        hrEntrustinfoService.insertByBo(entrustinfo);

        //生成合作方资料
        // 定义常量数组
        String[] workUnitNames = {
            "合同（协议）书","产品代合同","企业营业执照","税务登记证","组织机构代码证","企业法人、个人业务员身份证复印件",
            "委托书", "承诺书","劳动合同","协议书","其他"
        };


        List<HrWorkexperienceBo> wtfzl = new ArrayList<>();

        Long userId = LoginHelper.getLoginUser().getEmployeeid();
        if (LoginHelper.isSuperAdmin()) {
            userId = 1988L;
        }

        for (int i = 0; i < 9; i++) {
            HrWorkexperienceBo item = new HrWorkexperienceBo();
            item.setEmployeeID(employeexbo.getEmployeeID());
            item.setWorkUnitName(workUnitNames[i]);
            item.setJobTitleID("N");
            item.setJobDutyID(Convert.toStr(userId));
            item.setSuperior("否");
            if (ObjectUtil.isNotEmpty(employeexbo.getTenantId())){
                item.setTenantId(employeexbo.getTenantId());
            }
            wtfzl.add(item);
        }

        hrWorkexperienceService.insertBatch(wtfzl);

        return employeexbo.getEmployeeID();
    }

    /**
     * 更新合作方信息
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int editHzf(JSONObject param) {
        // 1. 获取参数对象
        IaEmployeexBo employeexBo = BeanUtil.toBean(param.get("employeex"), IaEmployeexBo.class);
        if (employeexBo == null || employeexBo.getEmployeeID() == null) {
            throw new ServiceException("合作方信息为空，请检查输入");
        }
        employeexBo.setEmployeeTypeID(20L);

        // 2. 校验是否可以编辑
        IaEmployeex oldEmployeex = baseMapper.selectById(employeexBo.getEmployeeID());
        if (oldEmployeex == null) {
            throw new ServiceException("合作方信息不存在，请确认ID");
        }

        // 3. 校验唯一性约束（用户编号）
        LambdaQueryWrapper<IaEmployeex> checkWrapper = Wrappers.lambdaQuery(IaEmployeex.class);
        checkWrapper.eq(IaEmployeex::getEmployeeNo, employeexBo.getEmployeeNo())
            .ne(IaEmployeex::getEmployeeID, employeexBo.getEmployeeID());
        if (baseMapper.selectCount(checkWrapper) > 0) {
            throw new ServiceException("用户编号已存在，请修改后再提交");
        }


        // 4. 更新主表信息
        this.updateByBo(employeexBo);

        // 5. 更新基础信息
        HrEntrustinfoBo entrustinfo = param.getJSONObject("entrustinfo").toBean(HrEntrustinfoBo.class);
        if (entrustinfo.getSid() != null) {
            entrustinfo.setEmployeeid(employeexBo.getEmployeeID());
            TenantHelper.ignore(()->{
                hrEntrustinfoService.updateByBo(entrustinfo);
            });

        }

        // 6. 更新合作方资料
        TenantHelper.ignore(()->{
            hrWorkexperienceService.edit(param);
        });


        // 7. 更新附件
        List<IeFilesuploadBo> ieFilesuploads = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("insertRecords"), IeFilesuploadBo.class);

        if (CollUtil.isNotEmpty(ieFilesuploads)) {
            CollUtil.map(ieFilesuploads, obj -> {
                obj.setDocentry(employeexBo.getEmployeeID());
                obj.setObjectno("HR01");
                return obj;
            }, false);

            ieFilesuploadService.addall(ieFilesuploads);
        }

        List<IeFilesuploadBo> ieFilesuploads_del = BeanUtil.copyToList(param.getJSONObject("IeFilesupload").getJSONArray("removeRecords"), IeFilesuploadBo.class);
        if (CollUtil.isNotEmpty(ieFilesuploads_del)) {
            ieFilesuploadService.delall(ieFilesuploads_del);
        }

        return 1;
    }

    /**
     * 获取合作方资料列表
     *
     * @param bo
     * @return
     */
    @Override
    public List<HrWorkexperienceVo> listForHrWork(HrWorkexperienceBo bo) {
        List<HrWorkexperienceVo> hrWorkexperienceVos = hrWorkexperienceService.queryList(bo);
        CommTools.clearStrBlank(hrWorkexperienceVos);
        return hrWorkexperienceVos;
    }

    /**
     * 合作方删除
     *
     * @param employeeIDs
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public int delHZF(List<Long> employeeIDs) {

        //检查用户类型是否是20
        LambdaQueryWrapper<IaEmployeex> law = Wrappers.lambdaQuery(IaEmployeex.class);
        law.eq(IaEmployeex::getEmployeeTypeID, 20);
        law.in(IaEmployeex::getEmployeeID, employeeIDs);
        long count = Db.count(law);
        if (count > 0 && count != employeeIDs.size()) {
            throw new ServiceException("无法删除非合作方用户");
        }


        this.deleteWithValidByIds(employeeIDs, true);
        //删除基础信息
        LambdaUpdateWrapper<HrEntrustinfo> hrEntrustinfoLambdaUpdateWrapper = Wrappers.lambdaUpdate(HrEntrustinfo.class);
        hrEntrustinfoLambdaUpdateWrapper.in(HrEntrustinfo::getEmployeeid, employeeIDs);
        Db.remove(hrEntrustinfoLambdaUpdateWrapper);

        //删除合作方资料

        return 1;
    }

    private final IHrTable3xService hrTable3xService;
    private final HrJobpostxMapper hrJobpostxMapper;

    /**
     * 循环赋值，导出excel用
     *
     * @param iaEmployeexVos
     * @return
     */
    @Override
    public List<IaEmployeexExcelVo> parseEmployeeX(List<IaEmployeexVo> iaEmployeexVos) {
        List<IaEmployeexExcelVo> iaEmployeexExcelVos = new ArrayList<>();
//        List<SysDictDataVo> employeetype = hrTable3xService.queryPageListByType("employeetype");
//        CommTools.clearStrBlank(employeetype);
        List<SysDictDataVo> edudegree = hrTable3xService.queryPageListByType("edudegree");
        CommTools.clearStrBlank(edudegree);
        List<SysDictDataVo> empstatus = hrTable3xService.queryPageListByType("empstatus");
        CommTools.clearStrBlank(empstatus);
        List<HrJobpostx> hrJobpostxs = hrJobpostxMapper.selectList();
        CommTools.clearStrBlank(hrJobpostxs);


        // 使用 Hutool 简化字典映射构建
//        Map<String, String> employeeTypeMap = CollStreamUtil.toMap(employeetype, SysDictDataVo::getDictValue, SysDictDataVo::getDictLabel);
        Map<String, String> eduDegreeMap = CollStreamUtil.toMap(edudegree, SysDictDataVo::getDictValue, SysDictDataVo::getDictLabel);
        Map<String, String> empStatusMap = CollStreamUtil.toMap(empstatus, SysDictDataVo::getDictValue, SysDictDataVo::getDictLabel);
        Map<String, String> jobPostMap = CollStreamUtil.toMap(hrJobpostxs, HrJobpostx::getJobPostID, HrJobpostx::getJobPostName);

        //循环iaEmployeexExcelVos，用EmployeeTypeID字段去employeetype中搜索dictValue，如果找到了，将dictLabel赋值给EmployeeTypeIDText
        for (IaEmployeexVo vo : iaEmployeexVos) {
//            vo.setEmployeeTypeIDText(employeeTypeMap.get(vo.getEmployeeTypeID()));
            IaEmployeexExcelVo temp = new IaEmployeexExcelVo();
            BeanUtil.copyProperties(vo, temp, true);
            //map的键名是String，所以这里要转义一下
            temp.setJobpostidtext(eduDegreeMap.get(Convert.toStr(vo.getJobPostID())));
            temp.setEmployeestatusidtext(empStatusMap.get(Convert.toStr(vo.getEmployeeStatusID())));
            temp.setHomeaddridtext(jobPostMap.get(Convert.toStr(vo.getHomeAddrID())));
            iaEmployeexExcelVos.add(temp);
        }
        return iaEmployeexExcelVos;
    }

    /**
     * 合作方信息赋值
     *
     * @param iaEmployeexVos
     * @return
     */
    @Override
    public List<IaEmployeexExcelVo> parseEmployeeXHZF(List<IaEmployeexVo> iaEmployeexVos) {
        List<IaEmployeexExcelVo> iaEmployeexExcelVos = new ArrayList<>();
        List<SysDictDataVo> health = hrTable3xService.queryPageListByType("health");
        CommTools.clearStrBlank(health);


        // 使用 Hutool 简化字典映射构建
        Map<String, String> healthMap = CollStreamUtil.toMap(health, SysDictDataVo::getDictValue, SysDictDataVo::getDictLabel);

        //循环iaEmployeexExcelVos，用EmployeeTypeID字段去employeetype中搜索dictValue，如果找到了，将dictLabel赋值给EmployeeTypeIDText
        for (IaEmployeexVo vo : iaEmployeexVos) {
//            vo.setEmployeeTypeIDText(employeeTypeMap.get(vo.getEmployeeTypeID()));
            IaEmployeexExcelVo temp = new IaEmployeexExcelVo();
            BeanUtil.copyProperties(vo, temp, true);
            temp.setHealthidtext(healthMap.get(Convert.toStr(vo.getHealthID())));

            iaEmployeexExcelVos.add(temp);
        }


        return iaEmployeexExcelVos;
    }


    /**
     * 合作方资料赋值
     * @param iaEmployeexVos
     * @return
     */
    @Override
    public Map<String, Object> parseEmployeeXHZFForWork(List<IaEmployeexVo> iaEmployeexVos) {
        List<IaEmployeexExcelVo> iaEmployeexExcelVos = new ArrayList<>();
        List<SysDictDataVo> health = hrTable3xService.queryPageListByType("health");
        CommTools.clearStrBlank(health);


        // 使用 Hutool 简化字典映射构建
        Map<String, String> healthMap = CollStreamUtil.toMap(health, SysDictDataVo::getDictValue, SysDictDataVo::getDictLabel);
        //获取所有的id
        List<Long> employeeIDs = CollUtil.getFieldValues(iaEmployeexVos, "EmployeeID", Long.class);
        List<HrWorkexperience> worklist = new ArrayList<>();
        int batchSize = 1000;
        for (int i = 0; i < employeeIDs.size(); i += batchSize) {
            List<Long> batchIds = employeeIDs.subList(i, Math.min(i + batchSize, employeeIDs.size()));
            LambdaQueryWrapper<HrWorkexperience> lqw = Wrappers.lambdaQuery(HrWorkexperience.class);
            lqw.in(HrWorkexperience::getEmployeeID, batchIds);
            lqw.isNotNull(HrWorkexperience::getWorkUnitName);
            List<HrWorkexperience> worklisttemp = hrWorkexperienceService.list(lqw);
            CommTools.clearStrBlank(worklisttemp);
            worklist.addAll(worklisttemp);
        }


        Map<Long, List<HrWorkexperience>> groupbyEmployeeID = CollStreamUtil.groupByKey(worklist, HrWorkexperience::getEmployeeID);
        // 2. 收集动态列名
        LinkedHashSet<String> workUnitNames = new LinkedHashSet<>();
        //循环iaEmployeexExcelVos，用EmployeeTypeID字段去employeetype中搜索dictValue，如果找到了，将dictLabel赋值给EmployeeTypeIDText
        for (IaEmployeexVo vo : iaEmployeexVos) {
//            vo.setEmployeeTypeIDText(employeeTypeMap.get(vo.getEmployeeTypeID()));
            IaEmployeexExcelVo temp = new IaEmployeexExcelVo();
            BeanUtil.copyProperties(vo, temp, true);
            //map的键名是String，所以这里要转义一下
            temp.setHealthidtext(healthMap.get(Convert.toStr(vo.getHealthID())));
            //用EmployeeID在groupbyEmployeeID中查找对应的值
            List<HrWorkexperience> hrWorkexperiences = groupbyEmployeeID.get(vo.getEmployeeID());
            if (ObjectUtil.isNotEmpty(hrWorkexperiences)) {
                hrWorkexperiences.forEach(e -> workUnitNames.add(e.getWorkUnitName()));
            }

//
            iaEmployeexExcelVos.add(temp);
        }

        List<String> sortedNames = new ArrayList<>(workUnitNames);


        List<IaEmployeexExcelVo> jsonObjects = this.parseWorkExperience(iaEmployeexExcelVos, groupbyEmployeeID, sortedNames);
        //jsonObjects和sortedNames 组成一个map两个字段
        Map<String, Object> resMap = new HashMap<>();
        resMap.put("iaEmployeexVos",jsonObjects);
        resMap.put("sortedNames",sortedNames);

        return resMap;
    }

    private List<IaEmployeexExcelVo> parseWorkExperience(List<IaEmployeexExcelVo> iaEmployeexExcelVos, Map<Long, List<HrWorkexperience>> groupbyEmployeeID, List<String> sortedNames) {
        List<IaEmployeexExcelVo> result = new ArrayList<>();

        for (IaEmployeexExcelVo vo : iaEmployeexExcelVos) {
//            Dict dynamicVo = BeanUtil.toBean(vo, Dict.class);
            Dict dynamicVo = new Dict();

            // 填充动态字段
            List<HrWorkexperience> experiences = groupbyEmployeeID.get(vo.getEmployeeid());
            if (ObjectUtil.isNotEmpty(experiences)){
                Map<String, String> fieldMap = experiences.stream()
                    .collect(Collectors.toMap(
                        HrWorkexperience::getWorkUnitName,
                        e -> Convert.toStr(e.getBusinessTypeID(), ""),
                        (existing, replacement) -> existing != null && !existing.isEmpty() ? existing : replacement
                    ));

                for (int i = 0; i < sortedNames.size(); i++) {
                    dynamicVo.set("work"+i, fieldMap.getOrDefault(sortedNames.get(i), ""));
                }

//                sortedNames.forEach(name ->
//                    dynamicVo.set(name, fieldMap.getOrDefault(name, "")));
            }else{
                for (int i = 0; i < sortedNames.size(); i++) {
                    dynamicVo.set("work"+i, "");
                }
            }

            LinkedHashMap<String,Object> tempmap =(LinkedHashMap<String,Object>) dynamicVo.toBean(LinkedHashMap.class);
            vo.setDynamicData(tempmap);


            result.add(vo);
        }
        return result;
    }


    /**
     * 构建查询语句 获取委托方列表
     *
     * @param bo
     * @return
     */
    private QueryWrapper<VEmp> buildQueryWrapperForKehu(VEmp bo) {

        QueryWrapper<VEmp> law = new QueryWrapper<>();

        law.eq(bo.getEmployeeid() != null, "empx.EmployeeID", bo.getEmployeeid());
        law.eq(bo.getEmpFlag() != null, "emp.emp_flag", bo.getEmpFlag());
        return law;
    }


}
