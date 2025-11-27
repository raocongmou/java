package org.dromara.system.service;

import org.dromara.system.domain.IeAuditobjects;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.bo.IeAuditobjectsBo;
import org.dromara.system.domain.vo.IeAuditobjectsVo;

import java.util.List;

/**
* @author XSX
* @description 针对表【IE_AuditObjectS】的数据库操作Service
* @createDate 2025-07-21 10:28:54
*/
public interface IeAuditobjectsService extends IService<IeAuditobjects> {

    List<IeAuditobjectsVo> getObjectList(IeAuditobjectsBo bo);
}
