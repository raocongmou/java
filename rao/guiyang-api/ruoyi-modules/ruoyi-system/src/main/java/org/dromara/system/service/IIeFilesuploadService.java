package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.system.domain.IeFilesupload;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.vo.IeFilesuploadVo;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

/**
 * 通用单据附件Service接口
 *
 * @author Xsx
 * @date 2025-01-02
 */
public interface IIeFilesuploadService {




    /**
     * 查询通用单据附件
     *
     * @param id 主键
     * @return 通用单据附件
     */
    IeFilesuploadVo queryById(Long id);

    @DS("master")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    IeFilesuploadVo queryByOssId(Long ossid);

    /**
     * 分页查询通用单据附件列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 通用单据附件分页列表
     */
    TableDataInfo<IeFilesuploadVo> queryPageList(IeFilesuploadBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的通用单据附件列表
     *
     * @param bo 查询条件
     * @return 通用单据附件列表
     */
    List<IeFilesuploadVo> queryList(IeFilesuploadBo bo);

    /**
     * 新增通用单据附件
     *
     * @param bo 通用单据附件
     * @return 是否新增成功
     */
    Boolean insertByBo(IeFilesuploadBo bo);

    /**
     * 修改通用单据附件
     *
     * @param bo 通用单据附件
     * @return 是否修改成功
     */
    Boolean updateByBo(IeFilesuploadBo bo);

    /**
     * 校验并批量删除通用单据附件信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean addall(List<IeFilesuploadBo> boList);

    int delall(List<IeFilesuploadBo> boList);

    List<IeFilesupload> getListByObjno(Long docentry);

    List<IeFilesupload> getListByid(List<Long> ids);

    void edit(JSONObject param, IeInvoicesBo ieInvoicesBo);

    void removeallByinvoiceNos(String[] invoiceNos);

    List<IeFilesuploadVo> getList(Long[] attachmentid);

    List<IeFilesuploadVo> copyfile(List<IeFilesuploadVo> ieFilesuploadVos);

    @DS("master")
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    void updateInvoiceNo(String oldinvoiceno, String invoiceno);

    boolean checkuser(IeFilesuploadVo ossid);
}
