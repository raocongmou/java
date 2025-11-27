package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 *
 * @TableName v_admin
 */
@TableName(value ="v_admin")
@Data
public class VAdmin implements Serializable {
    /**
     *
     */
    private String usertype;

    /**
     *
     */
    private Integer userid;

    /**
     *
     */
    private String username;

    /**
     *
     */
    private String nickname;

    /**
     *
     */
    private String password;

    /**
     *
     */
    private String deptame;
    @TableField(exist = false)
    private String deptname;

    /**
     *
     */
    private Integer deptid;

    /**
     *
     */
    private Integer healthid;

    @TableField(exist = false)
    @Serial
    private static final long serialVersionUID = 1L;


}
