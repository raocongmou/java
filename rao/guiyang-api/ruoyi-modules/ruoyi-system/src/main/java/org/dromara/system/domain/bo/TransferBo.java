package org.dromara.system.domain.bo;

import lombok.Data;

import java.util.List;

@Data
public class TransferBo {
    private List<Long> ids;
    private Long transferUserId;
    private Long flag;
}
