package org.dromara.system.domain.bo;

import lombok.Data;

import java.util.List;

/**
 * @author hudongdong
 * @version 1.0
 * @date 2025/5/26
 */

@Data
public class AcctCurrencyDictUserSortBatchBo {

    private Long userId;

    private  List<AcctCurrencyDictUserSortBo> currencySortList;
}
