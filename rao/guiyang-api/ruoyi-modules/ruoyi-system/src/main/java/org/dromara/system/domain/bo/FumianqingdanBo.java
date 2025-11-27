package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.Fumianqingdan;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 负面清单业务对象 fumianqingdan
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@AutoMapper(target = Fumianqingdan.class, reverseConvertGenerate = false)
public class FumianqingdanBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 企业名称
     */
    @NotNull(message = "企业名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cname;

    /**
     * 统一社会信用代码
     */
    @NotNull(message = "统一社会信用代码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String code;

    /**
     * 成立时间
     */
    @NotNull(message = "成立时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date startdate;


    /**
     * 注册资本(万元)
     */
    @NotNull(message = "注册资本(万元)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount;

    /**
     * 企业类型
     */
    @NotNull(message = "企业类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String qiyetype;

    /**
     * 纳税人资质
     */
    @NotNull(message = "纳税人资质不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zizhi;

    /**
     * 行政处罚
     */
    private String chufa;

    /**
     * 纳税信用等级
     */
    private String nslevel;


    /**
     * 备注
     */
    private String remark;

    private List<Long> exportIdList;

}
