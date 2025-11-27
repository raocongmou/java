package org.dromara.system.dubbo;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.system.api.RemoteDataPermissionService;
import org.dromara.system.domain.DataPermissions;
import org.dromara.system.mapper.DataPermissionsMapper;

import java.util.List;
import java.util.Map;

/**
 * @author 任可
 *
 */
@DubboService
@RequiredArgsConstructor
public class RemoteDataPermissionServiceImpl implements RemoteDataPermissionService {

    private final DataPermissionsMapper dataPermissionsMapper;

    @Override
    public List<Map<String, Object>> queryDataPermissionList(Long userId, String mapperName) {
        QueryWrapper<DataPermissions> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.eq("objno", mapperName);
        wrapper.select("distinct user_id ,company_id,project_id,dept_id");
        List<DataPermissions> dataPermissions = dataPermissionsMapper.selectList(wrapper);
        return CollUtil.map(dataPermissions, BeanUtil::beanToMap, false);
    }
}
