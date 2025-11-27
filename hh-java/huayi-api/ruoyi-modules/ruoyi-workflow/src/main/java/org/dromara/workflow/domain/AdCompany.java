package org.dromara.workflow.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 服务商审批对象 ad_company
 *
 * @author xsx
 * @date 2024-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ad_company")
public class AdCompany extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 名称
     */
    private String title;

    /**
     * 类型
     */
    private String type;

    /**
     * 公司地址
     */
    private String addr;

    /**
     * 联系电话
     */
    private String mobile;

    /**
     * 状态
     */
    private String status;

    /**
     * 金额
     */
    private Double a;

}
