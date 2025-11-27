package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;


@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
public class Baobiao extends MyBaseEntity {
}
