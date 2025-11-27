package org.dromara.resource.mapper;

import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.resource.domain.SysOss;
import org.dromara.resource.domain.vo.SysOssVo;

import java.util.HashMap;

/**
 * 文件上传 数据层
 *
 * @author Lion Li
 */
public interface SysOssMapper extends BaseMapperPlus<SysOss, SysOssVo> {

    HashMap<String, String> getFileInfoByOssid(Long ossId);
}
