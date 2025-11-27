package org.dromara.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class IeVPurchaseOrderSTermsVO implements Serializable {
    @JsonProperty(value = "LglName")
    private String LglName;

    @JsonProperty(value = "LglContent")
    private String LglContent;

}
