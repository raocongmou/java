package org.dromara.workflow.api.domain;

import java.util.HashMap;

public interface RemoteAdPaymentsService {
    HashMap<String, Object> queryById(Long id);

    HashMap<String, Object> queryByDocentry(Long docentry);

    HashMap<String, Object> insertByBo(HashMap<String, Object> bo);

}
