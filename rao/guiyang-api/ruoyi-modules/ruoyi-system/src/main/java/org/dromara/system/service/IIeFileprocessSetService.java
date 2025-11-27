package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.IeAuditgroupBo;
import org.dromara.system.domain.bo.IeAuditgroupmemberBo;
import org.dromara.system.domain.bo.IeAuditobjectsBo;
import org.dromara.system.domain.vo.IeAuditgroupVo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.vo.IeAuditobjectsVo;

/**
 * 审批流程Service接口
 *
 * @author Xsx
 * @date 2025-02-04
 */
public interface IIeFileprocessSetService {


    TableDataInfo<IeAuditobjectsVo> getObjectList(IeAuditobjectsBo bo);

    TableDataInfo<IeAuditgroupmemberVo> getAuditmenber(IeAuditgroupmemberBo bo, PageQuery pageQuery);
}
