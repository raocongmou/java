package org.dromara.system.service.impl;


import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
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
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.bo.SysUserBo;
import org.dromara.system.service.IIaEmployeexService;
import org.dromara.system.service.ISysRoleService;
import org.dromara.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.ReviewedUserinfoBo;
import org.dromara.system.domain.vo.ReviewedUserinfoVo;
import org.dromara.system.domain.ReviewedUserinfo;
import org.dromara.system.mapper.ReviewedUserinfoMapper;
import org.dromara.system.service.IReviewedUserinfoService;
import org.dromara.system.tools.CommTools;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 首页注册的待审核用户信息Service业务层处理
 *
 * @author Xsx
 * @date 2025-07-14
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class ReviewedUserinfoServiceImpl extends ServiceImpl<ReviewedUserinfoMapper, ReviewedUserinfo> implements IReviewedUserinfoService {

    private final ReviewedUserinfoMapper baseMapper;

    /**
     * 查询首页注册的待审核用户信息
     *
     * @param pkid 主键
     * @return 首页注册的待审核用户信息
     */
    @Override
    public ReviewedUserinfoVo queryById(Long pkid) {
        return baseMapper.selectVoById(pkid);
    }

    /**
     * 分页查询首页注册的待审核用户信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 首页注册的待审核用户信息分页列表
     */
    @Override
    public TableDataInfo<ReviewedUserinfoVo> queryPageList(ReviewedUserinfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ReviewedUserinfo> lqw = buildQueryWrapper(bo);
        Page<ReviewedUserinfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        List<ReviewedUserinfoVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的首页注册的待审核用户信息列表
     *
     * @param bo 查询条件
     * @return 首页注册的待审核用户信息列表
     */
    @Override
    public List<ReviewedUserinfoVo> queryList(ReviewedUserinfoBo bo) {
        LambdaQueryWrapper<ReviewedUserinfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ReviewedUserinfo> buildQueryWrapper(ReviewedUserinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ReviewedUserinfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getPkid() != null, ReviewedUserinfo::getPkid, bo.getPkid());
        lqw.eq(StringUtils.isNotBlank(bo.getFormtype()), ReviewedUserinfo::getFormtype, bo.getFormtype());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), ReviewedUserinfo::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getAddr()), ReviewedUserinfo::getAddr, bo.getAddr());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), ReviewedUserinfo::getType, bo.getType());
        lqw.like(StringUtils.isNotBlank(bo.getUsername()), ReviewedUserinfo::getUsername, bo.getUsername());
        lqw.eq(StringUtils.isNotBlank(bo.getPassword()), ReviewedUserinfo::getPassword, bo.getPassword());
        lqw.eq(StringUtils.isNotBlank(bo.getMobile()), ReviewedUserinfo::getMobile, bo.getMobile());
        lqw.eq(bo.getCreatetime() != null, ReviewedUserinfo::getCreatetime, bo.getCreatetime());
        lqw.eq(bo.getTenantId() != null, ReviewedUserinfo::getTenantId, bo.getTenantId());
        lqw.eq(bo.getStatus() != null, ReviewedUserinfo::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增首页注册的待审核用户信息
     *
     * @param bo 首页注册的待审核用户信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(ReviewedUserinfoBo bo) {
        ReviewedUserinfo add = MapstructUtils.convert(bo, ReviewedUserinfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPkid(add.getPkid());
        }
        return flag;
    }

    /**
     * 修改首页注册的待审核用户信息
     *
     * @param bo 首页注册的待审核用户信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(ReviewedUserinfoBo bo) {
        ReviewedUserinfo update = MapstructUtils.convert(bo, ReviewedUserinfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ReviewedUserinfo entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除首页注册的待审核用户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }

    /**
     * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     *
     * @param ReviewedUserinfoBos
     * @return
     */
    @Override
    public boolean insertBatch(List<ReviewedUserinfoBo> ReviewedUserinfoBos) {
        List<ReviewedUserinfo> ReviewedUserinfos = BeanUtil.copyToList(ReviewedUserinfoBos, ReviewedUserinfo.class);
        return baseMapper.saveBatchCom(ReviewedUserinfos);
    }

    private final IIaEmployeexService iaEmployeexService;
    private final VAdminServiceImpl vAdminService;


    private final ISysUserService sysUserService;

    private final ISysRoleService sysRoleService;

    /**
     * 创建用户信息
     *
     * @param params
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void createuser(JSONObject params) {


        //创建合作方信息
        JSONObject hzf = params.getJSONObject("hzf");
        JSONObject employeex = hzf.getJSONObject("employeex");
        if (ObjectUtil.isEmpty(employeex.getStr("tenantId"))) {
            throw new ServiceException("服务商信息不能为空");
        }

        JSONObject user = params.getJSONObject("user");

        SysUserBo sysUserBo = new SysUserBo();
        sysUserBo.setUserName(user.getStr("username"));
        if (!sysUserService.checkUserNameUnique(sysUserBo)) {
            throw new ServiceException("登录用户名已存在");
        }

        Long empid = TenantHelper.ignore(() -> {
            return iaEmployeexService.addHzf(hzf);

        });


        LoginUser loginUser = LoginHelper.getLoginUser();

        sysUserBo.setNickName(hzf.getStr("EmployeeName"));
        sysUserBo.setPassword(BCrypt.hashpw(user.getStr("password")));
        sysUserBo.setStatus("1");
        sysUserBo.setUserType("sys_user");
        Long deptid = 0L;
        sysUserBo.setDeptId(deptid);
        sysUserBo.setSqlserverusertype("outer");
        sysUserBo.setRemark("系统自动生成");
        sysUserBo.setCreateBy(loginUser.getUserId());
//        sysUserBo.setUserId(empid);
        sysUserBo.setEmployeeid(empid);
        sysUserService.registerUser(sysUserBo, TenantHelper.getTenantId());


        //修改注册用户信息的为已创建
        Long pkid = params.getLong("pkid");


        this.updateCreateStatus(pkid);

    }


    @Override
    public void updateCreateStatus(Long pkid) {
        ReviewedUserinfoBo reviewedUserinfoBo = new ReviewedUserinfoBo();
        reviewedUserinfoBo.setPkid(pkid);
        reviewedUserinfoBo.setIsCreate(1);
        this.updateByBo(reviewedUserinfoBo);
    }
}
