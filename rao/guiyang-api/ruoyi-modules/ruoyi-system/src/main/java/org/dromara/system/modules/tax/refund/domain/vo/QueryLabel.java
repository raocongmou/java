package org.dromara.system.modules.tax.refund.domain.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema
public class QueryLabel implements Serializable {

    private static final long serialVersionUID = 1L;

    private String label;

    private String value;


}
