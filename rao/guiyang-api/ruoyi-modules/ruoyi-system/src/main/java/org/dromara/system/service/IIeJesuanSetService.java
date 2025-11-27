package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.IeJesuanSet;
import org.dromara.system.domain.bo.IeJiesuanSBo;
import org.dromara.system.domain.vo.IeJesuanSetVo;
import org.dromara.system.domain.bo.IeJesuanSetBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.*;

/**
 * 出口结算单收汇信息Service接口
 *
 * @author Xsx
 * @date 2025-01-20
 */
public interface IIeJesuanSetService extends IService<IeJesuanSet> {

    /**
     * 查询出口结算单收汇信息
     *
     * @param MID 主键
     * @return 出口结算单收汇信息
     */
    IeJesuanSetVo queryById(Long MID);

    /**
     * 分页查询出口结算单收汇信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口结算单收汇信息分页列表
     */
    TableDataInfo<IeJesuanSetVo> queryPageList(IeJesuanSetBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口结算单收汇信息列表
     *
     * @param bo 查询条件
     * @return 出口结算单收汇信息列表
     */
    List<IeJesuanSetVo> queryList(IeJesuanSetBo bo);

    /**
     * 新增出口结算单收汇信息
     *
     * @param bo 出口结算单收汇信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeJesuanSetBo bo);

    /**
     * 修改出口结算单收汇信息
     *
     * @param bo 出口结算单收汇信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeJesuanSetBo bo);

    /**
     * 校验并批量删除出口结算单收汇信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeJesuanSetBo> IeJesuanSetBos);



    TableDataInfo<HashMap<String, Object>> shsdlistforadd(PageQuery pageQuery, Map<String, Object> map);

    TableDataInfo<LinkedHashMap<String, Object>> shouhuixinxi(IeJesuanSetBo map, PageQuery pageQuery);

    void add(JSONObject param, IeJiesuanSBo iejiesuanSBo);

    void edit(JSONObject param, IeJiesuanSBo iejiesuanSBo);

    void delList(List<IeJesuanSetBo> ieJesuanSetBosremove);

    void updateList(List<IeJesuanSetBo> ieJesuanSetBosupdate);
}
