package org.dromara.system.dubbo;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;
import org.dromara.system.api.RemoteDataPermissionsOnlyuserService;
import org.dromara.system.domain.DataPermissionsOnlyuser;
import org.dromara.system.mapper.DataPermissionsOnlyuserMapper;

import java.util.List;
import java.util.Map;

/**
 * @author 任可
 * 数据权限服务
 */
@DubboService
@RequiredArgsConstructor
public class RemoteDataPermissionsOnlyuserServiceImpl implements RemoteDataPermissionsOnlyuserService {

    private final DataPermissionsOnlyuserMapper dataPermissionsOnlyuserMapper;

    @Override
    public List<Map<String, Object>> queryDataPermissionsOnlyuserList(Long userId, String dataobject) {
        QueryWrapper<DataPermissionsOnlyuser> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.eq("dataobject", dataobject);
        wrapper.select("distinct company_id,project_id,dept_id");
        List<DataPermissionsOnlyuser> dataPermissions = dataPermissionsOnlyuserMapper.selectList(wrapper);
        return CollUtil.map(dataPermissions, BeanUtil::beanToMap, false);
    }
}
