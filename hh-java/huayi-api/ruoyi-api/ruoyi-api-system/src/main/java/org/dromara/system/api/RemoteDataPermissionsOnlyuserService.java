package org.dromara.system.api;

import java.util.List;
import java.util.Map;

/**
 * @author 任可
 * 数据权限服务
 */
public interface RemoteDataPermissionsOnlyuserService {
    List<Map<String,Object>> queryDataPermissionsOnlyuserList(Long userId, String dataobject);
}
