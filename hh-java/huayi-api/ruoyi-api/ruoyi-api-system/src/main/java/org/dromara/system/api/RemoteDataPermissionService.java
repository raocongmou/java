package org.dromara.system.api;

import java.util.List;
import java.util.Map;

/**
 * @author 任可
 *
 */
public interface RemoteDataPermissionService {
    List<Map<String,Object>> queryDataPermissionList(Long userId, String mapperName);
}
