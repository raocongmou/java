package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeWindControls;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;
import java.util.List;

/**
 * 风控单业务对象 ie_windcontrols
 *
 * @author skype
 * @date 2025-03-12
 */
@Data
@AutoMapper(target = IeWindControls.class, reverseConvertGenerate = false)
public class IeWindControlsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    private Long docid;

    /**
     * 风控单号
     */
    private String docno;

    /**
     * 单据来源
     */
    private String sourcetype;

    /**
     * 发票号
     */
    private String invoiceno;

    /**
     * 报关金额
     */
    private BigDecimal amount;

    /**
     * 目的国代码
     */
    private String countrycode;

    /**
     * 目的国(中文)
     */
    private String countryname;

    /**
     * 目的国(英文)
     */
    private String countrynamee;

    /**
     * 工厂
     */
    private String vendorname;

    /**
     * 审核结果
     */
    private Long auditflag;

    /**
     * 审核意见
     */
    private String auditopinion;

    /**
     * 审核日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date auditdate;

    /**
     * 业务员编码
     */
    private String employeeno;

    /**
     * 业务员ID
     */
    private Long employeeid;

    /**
     * 部门ID
     */
    private Long deptid;

    /**
     * 录入人ID
     */
    private Long empid;

    /**
     * 录入日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date docdate;

    /**
     * 备注
     */
    private String remark;

    /**
     * 系统日期
     */
    private Date sysdate;

    /**
     * 标记
     */
    private Long flag1;

    /**
     * 扩展
     */
    private Long flag2;

    /**
     * 扩展
     */
    private Long flag3;

    /**
     * 扩展
     */
    private String refno1;

    /**
     * 扩展
     */
    private String refno2;

    /**
     * 扩展
     */
    private String refno3;

    /**
     * 新增商品大类
     */
    List<IeWindcontrolPdtBo> insertIeWindcontrolPdts;

    /**
     * 更新商品大类
     */
    List<IeWindcontrolPdtBo> updateIeWindcontrolPdts;

    /**
     * 删除商品大类
     */
    List<Long> deleteIeWindcontrolPdtIds;


    /**
     * 新增风控事由
     */
    List<IeWindcontrolReasonBo> insertIeWindcontrolReasons;

    /**
     * 更新风控事由
     */
    List<IeWindcontrolReasonBo> updateIeWindcontrolReasons;

    /**
     * 删除风控事由
     */
    List<Long> deleteIeWindcontrolReasonIds;


    /**
     * 新增持续关注
     */
    List<IeWindcontrolAttentionBo>  insertIeWindcontrolAttentions;

    /**
     * 更新持续关注
     */
    List<IeWindcontrolAttentionBo>  updateIeWindcontrolAttentions;

    /**
     * 删除持续关注
     */
    List<Long> deleteIeWindcontrolAttentionIds;


    List<IeFilesuploadBo> insertIeFilesuploads;

    List<Long> removeFilesuploads;

    private String sd01;

    private String iniQuerySyntax1;
}
