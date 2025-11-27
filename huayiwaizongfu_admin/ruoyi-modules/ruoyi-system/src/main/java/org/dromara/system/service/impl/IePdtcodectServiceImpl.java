package org.dromara.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.IePdtcodect;
import org.dromara.system.mapper.IePdtcodectMapper;
import org.dromara.system.service.IePdtcodectService;
import org.springframework.stereotype.Service;

/**
* @author XSX
* @description 针对表【IE_PdtCodeCT】的数据库操作Service实现
* @createDate 2025-01-09 21:26:07
*/
@Service
public class IePdtcodectServiceImpl extends ServiceImpl<IePdtcodectMapper, IePdtcodect>
    implements IePdtcodectService{

    @Override
    public IePdtcodect getBclass(String PdtCodeC) {
        String tempno = StrUtil.sub(PdtCodeC,0,2);
        if(StrUtil.isNotBlank(PdtCodeC)){
            QueryWrapper<IePdtcodect> qw= new QueryWrapper<>();
            qw.eq("needuse","0");
            qw.eq("PdtCodeC",tempno);
            IePdtcodect iePdtcodect = baseMapper.selectOne(qw);
            return iePdtcodect;
        }else{
            return null;
        }

    }
}




