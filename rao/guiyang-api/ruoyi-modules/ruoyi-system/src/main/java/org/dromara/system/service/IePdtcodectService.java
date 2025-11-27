package org.dromara.system.service;

import org.dromara.system.domain.IePdtcodect;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author XSX
* @description 针对表【IE_PdtCodeCT】的数据库操作Service
* @createDate 2025-01-09 21:26:07
*/
public interface IePdtcodectService extends IService<IePdtcodect> {


    IePdtcodect getBclass(String PdtCodeC);
}
