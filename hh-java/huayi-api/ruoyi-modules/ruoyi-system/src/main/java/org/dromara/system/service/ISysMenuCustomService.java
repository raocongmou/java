package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.bo.SysMenuBo;
import org.dromara.system.domain.vo.RouterVo;
import org.dromara.system.domain.vo.SysMenuCustomVo;
import org.dromara.system.domain.bo.SysMenuCustomBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.SysMenuVo;

import java.util.Collection;
import java.util.List;

/**
 * 常用菜单Service接口
 *
 * @author LionLi
 * @date 2024-12-11
 */
public interface ISysMenuCustomService {

    /**
     * 查询常用菜单
     *
     * @param mcid 主键
     * @return 常用菜单
     */
    SysMenuCustomVo queryById(Long mcid);

    /**
     * 分页查询常用菜单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 常用菜单分页列表
     */
    TableDataInfo<SysMenuCustomVo> queryPageList(SysMenuCustomBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的常用菜单列表
     *
     * @param bo 查询条件
     * @return 常用菜单列表
     */
    List<SysMenuCustomVo> queryList(SysMenuCustomBo bo);

    /**
     * 新增常用菜单
     *
     * @param bo 常用菜单
     * @return 是否新增成功
     */
    Boolean insertByBo(SysMenuCustomBo bo);

    /**
     * 修改常用菜单
     *
     * @param bo 常用菜单
     * @return 是否修改成功
     */
    Boolean updateByBo(SysMenuCustomBo bo);

    /**
     * 校验并批量删除常用菜单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    List<SysMenuVo> selectMenuList(Long userId);

    List<SysMenuVo> selectMenuList(SysMenuBo menu, Long userId);

    boolean insertByIds(JSONObject bo);

    List<RouterVo> selectMenuCustomList();
}
