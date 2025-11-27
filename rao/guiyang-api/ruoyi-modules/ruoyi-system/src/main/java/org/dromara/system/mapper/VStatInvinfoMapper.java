package org.dromara.system.mapper;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.VStatInvinfo;
import org.dromara.system.domain.vo.VStatInvinfoVo;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import java.util.List;

/**
 * 开票信息Mapper接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Mapper
public interface VStatInvinfoMapper extends BaseMapperPlus<VStatInvinfo, VStatInvinfoVo> {
    /**
    * 批量插入，针对sqlserver无法批量插入问题
     * @param VStatInvinfos
     * @return
    */
    boolean saveBatchCom(List<VStatInvinfo> VStatInvinfos);

    Page<JSONObject> querynokplist(String where, @Param("page") Page<Object> build, Long employeeid, Long deptid, String nokp);

    Page<VStatInvinfoVo> queryVoPagelist(@Param("page") Page<Object> build,@Param("whereOr") String whereOr,@Param(Constants.WRAPPER) Wrapper<VStatInvinfo> lqw);
}
