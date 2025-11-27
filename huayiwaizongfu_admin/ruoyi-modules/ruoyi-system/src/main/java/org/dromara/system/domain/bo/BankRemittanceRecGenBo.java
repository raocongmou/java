package org.dromara.system.domain.bo;

import cn.hutool.json.JSONArray;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BankRemittanceRecGenBo {

    private String ORISEQ;

    private JSONArray selectRow;

    private BigDecimal rmbRate;

    private BigDecimal usdRate;

}
