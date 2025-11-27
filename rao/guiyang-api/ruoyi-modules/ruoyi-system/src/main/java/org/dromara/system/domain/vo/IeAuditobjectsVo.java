package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeAuditobjects;

import java.io.Serial;
import java.io.Serializable;

/**
 *
 * @TableName IE_AuditObjectS
 */
@ExcelIgnoreUnannotated
@Data
@AutoMapper(target = IeAuditobjects.class)
public class IeAuditobjectsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("pkid")
    private Integer pkid;

    @JsonProperty("objectno")
    private String objectno;

    @JsonProperty("objectname")
    private String objectname;

    @JsonProperty("mappingobjectno")
    private String mappingobjectno;
    @JsonProperty("sortorder")
    private Integer sortorder;
    @JsonProperty("useflag")
    private Integer useflag;

}
