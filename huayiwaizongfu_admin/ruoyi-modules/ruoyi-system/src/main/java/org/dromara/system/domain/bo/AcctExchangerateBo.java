package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.AcctExchangerate;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 汇率业务对象 Acct_ExchangeRate
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@AutoMapper(target = AcctExchangerate.class, reverseConvertGenerate = false)
@EqualsAndHashCode(callSuper = true)
public class AcctExchangerateBo extends MyBaseEntity {

    /**
     * 币符
     */
    @NotBlank(message = "币符不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 日期
     */
    @NotBlank(message = "日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String ratedate;

    /**
     * 基准汇率
     */
    @NotNull(message = "基准汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rateforrmb1;

    /**
     * 录入日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date inputdate;

    private Long pkid;



}
