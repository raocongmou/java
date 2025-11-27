package org.dromara.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.DecList;
import org.dromara.system.mapper.DecListMapper;
import org.dromara.system.service.IDecListService;
import org.springframework.stereotype.Service;

/**
 * 报关单商品Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-22
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class DecListServiceImpl extends ServiceImpl<DecListMapper, DecList> implements IDecListService {

    private final DecListMapper baseMapper;


}
