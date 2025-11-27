package org.dromara.system.controller;

import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IaEmployeex;
import org.dromara.system.domain.VAdmin;
import org.dromara.system.domain.bo.SysUserBo;
import org.dromara.system.domain.vo.IaEmployeexVo;
import org.dromara.system.domain.vo.SysUserVo;
import org.dromara.system.service.IIaEmployeexService;
import org.dromara.system.service.ISysUserService;
import org.dromara.system.service.VAdminService;
import org.dromara.system.service.impl.SysUserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@ResponseBody
@RequestMapping("/test")
public class testController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/tttt")
    public R<Void> tttt(HttpServletRequest request){
        LoginHelper.getLoginUser();

//        httpHeaders.set
//        restTemplate
        return R.ok();
    }
    @Autowired
    private SysUserServiceImpl sysUserService;
    @GetMapping("/getUserinfo")
    public R<JSONObject> getUserinfo(HttpServletRequest request){
        LoginUser loginUser = LoginHelper.getLoginUser();
        SysUserVo sysUserVo = sysUserService.selectUserById(loginUser.getUserId());
        JSONObject company = new JSONObject();
        company.put("No","VD001");
        company.put("companyName","测试企业");

        JSONObject res = new JSONObject();
        res.put("user", sysUserVo);
        res.put("company", company);

        return R.ok(res);
    }

    /**
     * 同步正式服用户
     * @param request
     * @return
     */

    @GetMapping("/getUserinfo2")
    public R<JSONObject> getUserinfo2(HttpServletRequest request){
        //获取所有的正式库的用户信息
        VAdminService vAdminService = SpringUtils.getBean(VAdminService.class);
        List<VAdmin> list = vAdminService.list();
        //循环list
        for (VAdmin vAdmin : list) {
            if (vAdmin.getUsername().equals("HQ")){
                continue;
            }
            JSONObject postdata = new JSONObject();
            postdata.set("username",vAdmin.getUsername());
            vAdminService.getAdmin(postdata);
        }
        return R.ok();
    }

    @GetMapping("/checkSex")
    public R<JSONObject> checkSex(HttpServletRequest request){
        //获取所有的正式库的用户信息
        ISysUserService iSysUserService = SpringUtils.getBean(ISysUserService.class);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(-1);
        pageQuery.setPageSize(999999);
        TableDataInfo<SysUserVo> sysUserVoTableDataInfo = iSysUserService.selectPageUserList(new SysUserBo(), pageQuery);
        IIaEmployeexService iIaEmployeexService = SpringUtils.getBean(IIaEmployeexService.class);
        //循环list
        for (SysUserVo vo : sysUserVoTableDataInfo.getRows()) {
            if (vo.getUserName().equals("admin")){
                continue;
            }
            //查询
            LambdaQueryWrapper<IaEmployeex> lqw = Wrappers.lambdaQuery(IaEmployeex.class);
            lqw.eq(IaEmployeex::getEmployeeNo,vo.getUserName());
            IaEmployeexVo iaEmployeexVo = iIaEmployeexService.queryByWrappers(lqw);
            if (ObjectUtil.isEmpty(iaEmployeexVo)){
                continue;
            }

            //修改表sysuser
            SysUserBo sysUserBo = new SysUserBo();
            sysUserBo.setUserId(vo.getUserId());
            String sexID = iaEmployeexVo.getSexID();
            sysUserBo.setSex(sexID.equals("F")?"1":"0");
            iSysUserService.updateUser(sysUserBo);

        }

        return R.ok();
    }
}
