package org.dromara.system.service;

import org.dromara.system.domain.TCodesMain;
import org.dromara.system.domain.vo.TCodesMainVo;
import org.dromara.system.domain.bo.TCodesMainBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 海关基础数据主Service接口
 *
 * @author Xsx
 * @date 2025-01-09
 */
public interface ITCodesMainService {

    /**
     * 查询海关基础数据主
     *
     * @param codeobj 主键
     * @return 海关基础数据主
     */
    TCodesMainVo queryById(String codeobj);

    /**
     * 分页查询海关基础数据主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关基础数据主分页列表
     */
    TableDataInfo<TCodesMainVo> queryPageList(TCodesMainBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的海关基础数据主列表
     *
     * @param bo 查询条件
     * @return 海关基础数据主列表
     */
    List<TCodesMainVo> queryList(TCodesMainBo bo);

    /**
     * 新增海关基础数据主
     *
     * @param bo 海关基础数据主
     * @return 是否新增成功
     */
    Boolean insertByBo(TCodesMainBo bo);

    /**
     * 修改海关基础数据主
     *
     * @param bo 海关基础数据主
     * @return 是否修改成功
     */
    Boolean updateByBo(TCodesMainBo bo);

    /**
     * 校验并批量删除海关基础数据主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
