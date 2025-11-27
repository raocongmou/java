package org.dromara.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import lombok.RequiredArgsConstructor;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.IeAuditgroupBo;
import org.dromara.system.domain.bo.IeAuditgroupmemberBo;
import org.dromara.system.domain.bo.IeAuditobjectsBo;
import org.dromara.system.domain.vo.IeAuditgroupVo;
import org.dromara.system.domain.vo.IeAuditgroupmemberVo;
import org.dromara.system.domain.vo.IeAuditobjectsVo;
import org.dromara.system.service.IIeAuditgroupService;
import org.dromara.system.service.IIeAuditgroupmemberService;
import org.dromara.system.service.IIeFileprocessSetService;
import org.dromara.system.service.IeAuditobjectsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 审批流程Service业务层处理
 *
 * @author Xsx
 * @date 2025-02-04
 */
@RequiredArgsConstructor
@DS("kingbase")
@Service
public class IeFileprocessSetServiceImpl implements IIeFileprocessSetService {


    @Autowired
    private IeAuditobjectsService ieAuditobjectsService;

    @Autowired
    private IIeAuditgroupService ieAuditgroupService;

    @Autowired
    private IIeAuditgroupmemberService ieAuditgroupmemberService;
    /**
     * 获取审批的obiject
     *
     * @return
     */
    @Override
    public TableDataInfo<IeAuditobjectsVo> getObjectList(IeAuditobjectsBo bo) {
        List<IeAuditobjectsVo> list = ieAuditobjectsService.getObjectList(bo);
        return TableDataInfo.build(list);
    }



    /**
     * 获取审批组成员信息
     * @param bo
     * @param pageQuery
     * @return
     */

    @Override
    public TableDataInfo<IeAuditgroupmemberVo> getAuditmenber(IeAuditgroupmemberBo bo, PageQuery pageQuery) {
        TableDataInfo<IeAuditgroupmemberVo> ieAuditgroupmemberVoTableDataInfo = ieAuditgroupmemberService.queryPageList(bo, pageQuery);
        return ieAuditgroupmemberVoTableDataInfo;
    }


}
