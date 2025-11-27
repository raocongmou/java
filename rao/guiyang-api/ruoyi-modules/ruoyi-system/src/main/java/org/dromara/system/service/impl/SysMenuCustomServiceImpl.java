package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.SysMenu;
import org.dromara.system.domain.bo.SysMenuBo;
import org.dromara.system.domain.vo.MetaVo;
import org.dromara.system.domain.vo.RouterVo;
import org.dromara.system.domain.vo.SysMenuVo;
import org.dromara.system.mapper.SysMenuMapper;
import org.springframework.stereotype.Service;
import org.dromara.system.domain.bo.SysMenuCustomBo;
import org.dromara.system.domain.vo.SysMenuCustomVo;
import org.dromara.system.domain.SysMenuCustom;
import org.dromara.system.mapper.SysMenuCustomMapper;
import org.dromara.system.service.ISysMenuCustomService;

import java.time.Duration;
import java.util.*;

/**
 * 常用菜单Service业务层处理
 *
 * @author LionLi
 * @date 2024-12-11
 */
@RequiredArgsConstructor
@Service
public class SysMenuCustomServiceImpl implements ISysMenuCustomService {

    private final SysMenuCustomMapper baseMapper;
    private final SysMenuMapper sysMenuMapper;


    /**
     * 查询常用菜单
     *
     * @param mcid 主键
     * @return 常用菜单
     */
    @Override
    public SysMenuCustomVo queryById(Long mcid) {
        return baseMapper.selectVoById(mcid);
    }

    /**
     * 分页查询常用菜单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 常用菜单分页列表
     */
    @Override
    public TableDataInfo<SysMenuCustomVo> queryPageList(SysMenuCustomBo bo, PageQuery pageQuery) {
        QueryWrapper<SysMenuCustom> wrapper = new QueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(bo.getMenuName()), "m.menu_name", bo.getMenuName())
            .eq("a.create_by", LoginHelper.getUserId());

        Page<SysMenuCustomVo> page = pageQuery.build();
        IPage<SysMenuCustomVo> voPage = new Page<>(page.getCurrent(), page.getSize(), page.getTotal());
        IPage<SysMenuCustomVo> sysMenuCustomIPage = baseMapper.selectMenuCustomList(voPage, wrapper);
        if (CollUtil.isEmpty(sysMenuCustomIPage.getRecords())) {
            return TableDataInfo.build(voPage);
        }
//        voPage.setRecords(sysMenuCustomIPage);

        return TableDataInfo.build(sysMenuCustomIPage);
    }

    /**
     * 获取用户常用菜单，多表联查，给前端返回菜单列表信息
     *
     * @return
     */
    public List<RouterVo> selectMenuCustomList(){

        QueryWrapper<HashMap<String,Object>> wrapper = new QueryWrapper<>();
        wrapper.eq("a.create_by", LoginHelper.getUserId());
        List<HashMap<String,Object>> sysMenuCustomVos = baseMapper.selectListByparent(wrapper);
        //组合菜单
        List<RouterVo> routersc = new LinkedList<>();
        for (HashMap<String,Object> vo : sysMenuCustomVos) {
            Dict dict = Dict.parse(vo);
            String path =  getMenupath(dict.getLong("parent_id"))+"/"+dict.getStr("path");
            RouterVo router = new RouterVo();
            router.setPath(path);
            router.setName(StringUtils.capitalize(dict.getStr("path")));
            router.setMeta(new MetaVo(dict.getStr("menu_name"), dict.getStr("icon"), ""));
            routersc.add(router);
        }



        return routersc;


    }

    /**
     * 递归获取path
     * @param pmunuid 父级菜单id
     */
    private String getMenupath(Long pmunuid){
        String path  = "";
        QueryWrapper<SysMenu> wrapper = new QueryWrapper<>();
        wrapper.eq("menu_id",pmunuid);
        SysMenuVo sysMenuVo = sysMenuMapper.selectVoOne(wrapper);
        if(ObjectUtil.isEmpty(sysMenuVo)){
            return path;
        }

        if(sysMenuVo.getParentId()!= 0){
            path = this.getMenupath(sysMenuVo.getParentId())+'/'+sysMenuVo.getPath();
        }else{
            path += "/"+sysMenuVo.getPath();
        }
        return path;
    }

    /**
     * 查询符合条件的常用菜单列表
     *
     * @param bo 查询条件
     * @return 常用菜单列表
     */
    @Override
    public List<SysMenuCustomVo> queryList(SysMenuCustomBo bo) {

        QueryWrapper<SysMenuCustom> wrapper = Wrappers.query();
        wrapper.like(StringUtils.isNotBlank(bo.getMenuName()), "menu_name", bo.getMenuName())
            .eq("create_by", LoginHelper.getUserId());
        List<SysMenuCustomVo> sysMenuCustomVos = baseMapper.selectVoList(wrapper, SysMenuCustomVo.class);
        return sysMenuCustomVos;
    }

    private LambdaQueryWrapper<SysMenuCustom> buildQueryWrapper(SysMenuCustomBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysMenuCustom> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getMenuId() != null, SysMenuCustom::getMenuId, bo.getMenuId());
        return lqw;
    }



    /**
     * 新增常用菜单
     *
     * @param bo 常用菜单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SysMenuCustomBo bo) {
        SysMenuCustom add = MapstructUtils.convert(bo, SysMenuCustom.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setMcid(add.getMcid());
        }
        return flag;
    }

    /**
     * 修改常用菜单
     *
     * @param bo 常用菜单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SysMenuCustomBo bo) {
        SysMenuCustom update = MapstructUtils.convert(bo, SysMenuCustom.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysMenuCustom entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除常用菜单信息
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
     * 根据用户查询系统菜单列表
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    @Override
    public List<SysMenuVo> selectMenuList(Long userId) {
        return selectMenuList(new SysMenuBo(), userId);
    }

    /**
     * 查询系统菜单列表
     *
     * @param menu 菜单信息
     * @return 菜单列表
     */
    @Override
    public List<SysMenuVo> selectMenuList(SysMenuBo menu, Long userId) {
        List<SysMenuVo> menuList;
        // 管理员显示所有菜单信息
        if (LoginHelper.isSuperAdmin(userId)) {
            menuList = sysMenuMapper.selectVoList(new LambdaQueryWrapper<SysMenu>()
                .like(StringUtils.isNotBlank(menu.getMenuName()), SysMenu::getMenuName, menu.getMenuName())
//                .eq(StringUtils.isNotBlank(menu.getVisible()), SysMenu::getVisible, menu.getVisible())
                .eq(StringUtils.isNotBlank(menu.getStatus()), SysMenu::getStatus, menu.getStatus())
                .eq(SysMenu::getMenuType, "C")
                .eq(SysMenu::getVisible, "0")
                .orderByAsc(SysMenu::getParentId)
                .orderByAsc(SysMenu::getOrderNum).select(SysMenu::getOrderNum, SysMenu::getMenuId, SysMenu::getMenuName));
        } else {
            QueryWrapper<SysMenu> wrapper = Wrappers.query();
            wrapper.inSql("r.role_id", "select role_id from sys_user_role where user_id = " + userId)
                .like(StringUtils.isNotBlank(menu.getMenuName()), "m.menu_name", menu.getMenuName())
//                .eq(StringUtils.isNotBlank(menu.getVisible()), "m.visible", menu.getVisible())
                .eq(StringUtils.isNotBlank(menu.getStatus()), "m.status", menu.getStatus())
                .eq("m.menu_type", "C")
                .eq("m.visible", "0")
                .orderByAsc("m.parent_id")
                .orderByAsc("m.order_num").select("menu_id,order_num,menu_name");
            List<SysMenu> list = sysMenuMapper.selectMenuListByUserId(wrapper);
            menuList = MapstructUtils.convert(list, SysMenuVo.class);
        }
        return menuList;
    }

    /**
     * 多个id插入数据
     *
     * @param bo
     * @return
     */
    @Override
    public boolean insertByIds(JSONObject bo) {

        //删除原有的常用菜单
        UpdateWrapper<SysMenuCustom> owr = new UpdateWrapper<>();
        owr.set("create_by", LoginHelper.getUserId());

        baseMapper.delete(owr);

        ArrayList<SysMenuCustom> sysMenuCustoms = new ArrayList<>();

        List<String> menuIds = bo.getBeanList("menuIds", String.class);
        if (CollUtil.isNotEmpty(menuIds)) {
            ArrayList<String> distinct = CollUtil.distinct(menuIds);
            for (String menuId : distinct) {
                SysMenuCustom sysMenuCustom = new SysMenuCustom();
                sysMenuCustom.setMenuId(Long.valueOf(menuId));
                sysMenuCustoms.add(sysMenuCustom);
            }
            baseMapper.insertBatch(sysMenuCustoms);

        }
        return true;

    }
}
