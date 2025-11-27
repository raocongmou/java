package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeAuditobjects;

import java.io.Serial;

/**
 *
 * @TableName IE_AuditObjectS
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AutoMapper(target = IeAuditobjects.class, reverseConvertGenerate = false)
public class IeAuditobjectsBo extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    private Integer pkid;


    private String objectno;


    private String objectname;


    private String mappingobjectno;

    private Integer sortorder;

    private Integer useflag;

}
