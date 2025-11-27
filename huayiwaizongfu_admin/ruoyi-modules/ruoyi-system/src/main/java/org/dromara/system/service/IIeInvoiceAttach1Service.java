package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeInvoiceAttach1;
import org.dromara.system.domain.bo.IeInvoiceAttach1Bo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeInvoiceAttach1Vo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 单证单据打印Service接口
 *
 * @author Xsx
 * @date 2025-01-08
 */
public interface IIeInvoiceAttach1Service {

    /**
     * 查询单证单据打印
     *
     * @param attchid 主键
     * @return 单证单据打印
     */
    IeInvoiceAttach1Vo queryById(Long attchid);

    /**
     * 分页查询单证单据打印列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单证单据打印分页列表
     */
    TableDataInfo<IeInvoiceAttach1Vo> queryPageList(IeInvoiceAttach1Bo bo, PageQuery pageQuery);

    List<IeInvoiceAttach1Vo> getListWithNameC(IeInvoiceAttach1Bo bo);

    /**
     * 查询符合条件的单证单据打印列表
     *
     * @param bo 查询条件
     * @return 单证单据打印列表
     */
    List<IeInvoiceAttach1Vo> queryList(IeInvoiceAttach1Bo bo);

    /**
     * 新增单证单据打印
     *
     * @param bo 单证单据打印
     * @return 是否新增成功
     */
    Boolean insertByBo(IeInvoiceAttach1Bo bo);

    /**
     * 修改单证单据打印
     *
     * @param bo 单证单据打印
     * @return 是否修改成功
     */
    Boolean updateByBo(IeInvoiceAttach1Bo bo);

    /**
     * 校验并批量删除单证单据打印信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean insertBatch(List<IeInvoiceAttach1Bo> ieInvoiceAttach1bos);

    void updateList(ArrayList<IeInvoiceAttach1> ieInvoiceAttach1s);

    void edit(JSONObject param, IeInvoicesBo ieInvoicesBo);

    boolean removeallByinvoiceNos(String[] invoiceNos);

    IeInvoiceAttach1Vo selectVoOne(QueryWrapper<IeInvoiceAttach1> qw);
}
