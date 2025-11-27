package org.dromara.system.domain;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
public class Spgeneratesequence extends MyBaseEntity {

    @TableField("field1")
    private String field1;
}
