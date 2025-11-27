package org.dromara.system.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.PubOperatorx;
import org.dromara.system.domain.VAdmin;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.PubOperatorxBo;
import org.dromara.system.domain.bo.SysUserBo;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.mapper.VEmpMapper;
import org.dromara.system.service.VAdminService;
import org.dromara.system.mapper.VAdminMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author XSX
* @description 针对表【v_admin】的数据库操作Service实现
* @createDate 2024-12-31 14:50:11
*/
@DS("kingbase")
@Service
public class VAdminServiceImpl extends ServiceImpl<VAdminMapper, VAdmin>
    implements VAdminService{

    @Autowired
    SysUserServiceImpl sysUserService;

    /**
     * 同步sqlserver用户信息
     * @param postData
     */
    @Override
    public void getAdmin(JSONObject postData) {
        //去mysql数据库查询是否存在客户
        SysUserVo mysqluser = sysUserService.selectUserByUserName(postData.getStr("username"));
        //去sqlserver服务器v_admin获取数据
        VAdmin vAdmin = this.getOne(new LambdaQueryWrapper<VAdmin>().eq(VAdmin::getUsername, postData.getStr("username")));
        if(!LoginHelper.isSuperAdmin()){
            if (ObjectUtil.isNull(mysqluser) && ObjectUtil.isNotNull(vAdmin) ) {
                //如果mysql服务器查询结果不存在那就新增

                SysUserBo sysUserBo = new SysUserBo();
                sysUserBo.setUserName(vAdmin.getUsername());
                sysUserBo.setNickName(vAdmin.getNickname());
                sysUserBo.setPassword(BCrypt.hashpw(vAdmin.getPassword()));
                sysUserBo.setStatus("1");
                sysUserBo.setUserType("sys_user");
                sysUserBo.setHealthid(vAdmin.getHealthid());
                Long deptid = vAdmin.getDeptid() != 0 ? vAdmin.getDeptid().longValue():0L;
                sysUserBo.setDeptId(deptid);
                sysUserBo.setSqlserverusertype(vAdmin.getUsertype());
                sysUserBo.setRemark("系统自动生成");
                sysUserBo.setCreateBy(1L);
                sysUserBo.setUserId(Long.valueOf(vAdmin.getUserid()));
                sysUserBo.setEmployeeid(Long.valueOf(vAdmin.getUserid()));
                sysUserBo.setDeptId(Long.valueOf(vAdmin.getDeptid()));
                sysUserService.insertUser(sysUserBo);
            } else if (ObjectUtil.isNotNull(mysqluser) && ObjectUtil.isNotNull(vAdmin)) {
                //sqlserver服务器有用户资料，就更新

                SysUserBo sysUserBo = new SysUserBo();
                sysUserBo.setUserId(mysqluser.getUserId());
                sysUserBo.setNickName(vAdmin.getNickname());
                if (vAdmin.getUsertype().equals("inner")){
                    sysUserBo.setPassword(BCrypt.hashpw(vAdmin.getPassword()));
                }
                sysUserBo.setHealthid(vAdmin.getHealthid());
                Long deptid = vAdmin.getDeptid() != 0 ? vAdmin.getDeptid().longValue():0L;
                sysUserBo.setDeptId(deptid);
                sysUserService.updateUserBySqlserver(sysUserBo);
            }
        }


    }

    @Autowired
    private VEmpMapper vempmapper;
    @Autowired
    private PubOperatorxServiceImpl pubOperatorxService;

    /**
     * 设置登录信息
     * @param user
     */
    @Override
    public void insertPubOperatorX(SysUserBo user) {

        Long employeeid = user.getEmployeeid();
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, employeeid);
        VEmp vemp = vempmapper.selectOne(vEmpLambdaQueryWrapper);

        PubOperatorxBo pubOperatorxBo = new PubOperatorxBo();
        pubOperatorxBo.setLogName(vemp.getEmployeeno());
        pubOperatorxBo.setOperatorNo(vemp.getEmployeeno());
        pubOperatorxBo.setEmployeeID(Long.valueOf(vemp.getEmployeeid()));
        pubOperatorxBo.setDescription(user.getRemark());
        pubOperatorxBo.setPassWord(getUserpass(user.getPassword()));
        pubOperatorxBo.setUserName(vemp.getEmployeename());

        pubOperatorxService.insertByBo(pubOperatorxBo);

    }

    /**
     * 更新密码
     * @param user
     */
    @Override
    public void updatePwd(SysUserBo user) {

        Long employeeid = user.getEmployeeid();
        LambdaQueryWrapper<VEmp> vEmpLambdaQueryWrapper = Wrappers.lambdaQuery(VEmp.class);
        vEmpLambdaQueryWrapper.eq(VEmp::getEmployeeid, employeeid);
        VEmp vemp = vempmapper.selectOne(vEmpLambdaQueryWrapper);
        if(vemp == null){
            return;
        }
        LambdaUpdateWrapper<PubOperatorx> law = Wrappers.lambdaUpdate(PubOperatorx.class);
        law.eq(PubOperatorx::getLogName, vemp.getEmployeeno());
        law.set(PubOperatorx::getPassWord, getUserpass(user.getPassword()));
        Db.update(law);

    }

    /**
     * 获取加密后的密码
     * @param opass
     * @return
     */
    public String getUserpass(String opass){
        StringBuilder tt = new StringBuilder();
        opass = opass.trim();

        for (int i = 0; i < opass.length(); i++) {
            char ch = opass.charAt(i);
            // 计算加密后的字符：'z' + ' ' - ch
            char encryptedChar = (char) ('z' + ' ' - ch);
            tt.append(encryptedChar);
        }

        return tt.toString();
    }

    /**
     * 判断登录信息是否已经存在
     * @param userName
     * @return
     */
    @Override
    public boolean checkPubOperatorX(String userName) {
        LambdaQueryWrapper<PubOperatorx> law = Wrappers.lambdaQuery(PubOperatorx.class);
        law.eq(PubOperatorx::getLogName, userName);
        long count = pubOperatorxService.count(law);

        return count > 0;
    }






}




