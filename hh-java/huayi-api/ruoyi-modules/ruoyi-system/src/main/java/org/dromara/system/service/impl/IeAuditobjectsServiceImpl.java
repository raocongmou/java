package org.dromara.system.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IeAuditobjects;
import org.dromara.system.domain.bo.IeAuditobjectsBo;
import org.dromara.system.domain.vo.IeAuditobjectsVo;
import org.dromara.system.mapper.IeAuditobjectsMapper;
import org.dromara.system.service.IeAuditobjectsService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
* @author XSX
* @description 针对表【IE_AuditObjectS】的数据库操作Service实现
* @createDate 2025-07-21 10:28:54
*/
@Service
@DS("sqlserverdb")
@RequiredArgsConstructor
public class IeAuditobjectsServiceImpl extends ServiceImpl<IeAuditobjectsMapper, IeAuditobjects>
    implements IeAuditobjectsService{



    @Autowired
    private IeAuditobjectsMapper ieAuditobjectsMapper;
    /**
     * 获取审批的obiject
     * @param bo
     * @return
     */
    @Override
    public List<IeAuditobjectsVo> getObjectList(IeAuditobjectsBo bo){
        LambdaQueryWrapper<IeAuditobjects> lqw = buildQueryWrapper(bo);

        List<IeAuditobjectsVo> list = Convert.toList(IeAuditobjectsVo.class, ieAuditobjectsMapper.selectList(lqw));
        CommTools.clearStrBlank(list);
        return list;
    }



    private LambdaQueryWrapper<IeAuditobjects> buildQueryWrapper(IeAuditobjectsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<IeAuditobjects> lqw = Wrappers.lambdaQuery();
        if(ObjectUtil.isNotEmpty(params.get("objlist"))){
            lqw.in(IeAuditobjects::getObjectno, Convert.toList(String.class,params.get("objlist")));
        }

        return lqw;
    }

}




