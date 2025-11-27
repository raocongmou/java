package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("v_stat_signout")
@DS("kingbase")
public class BaobiaoSignout extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 部门ID
     */
    @TableId(value = "id")
    private Integer id;

    /**
     * 部门ID(与id相同)
     */
    @TableField("deptid")
    private Integer deptid;

    /**
     * 签到员工数
     */
    @TableField("signcount")
    private Integer signcount;

    /**
     * 外出员工数
     */
    @TableField("outcount")
    private Integer outcount;

    /**
     * 未外出员工数(签到员工数-外出员工数)
     */
    @TableField("nooutcount")
    private Integer nooutcount;

    /**
     * 部门名称
     */
    @TableField("deptname")
    private String deptname;
}
