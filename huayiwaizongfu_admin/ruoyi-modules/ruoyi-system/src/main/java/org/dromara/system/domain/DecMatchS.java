package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.util.Date;

/**
 * 报关单匹配对象 dec_match_s
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("dec_match_s")
public class DecMatchS extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableField("pkid")
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     *
     */
    @TableField("flag")
    private Long flag;

    /**
     *
     */
    @TableField("seq_no")
    private String seqNo;

    /**
     * 报关单号
     */
    @TableField("entry_id")
    private String entryId;

    /**
     *
     */
    @TableField("invno")
    private String invno;

    /**
     *
     */
    @TableField("item")
    private String item;

    /**
     *
     */
    @TableField("itemname")
    private String itemname;

    /**
     *
     */
    @TableField("itemtype")
    private String itemtype;

    /**
     *
     */
    @TableField("itemobj")
    private String itemobj;

    /**
     *
     */
    @TableField("itemvalue_1")
    private String itemvalue1;

    /**
     *
     */
    @TableField("itemvalue_2")
    private String itemvalue2;

    /**
     *
     */
    @TableField("itemvalue_3")
    private String itemvalue3;

    /**
     *
     */
    @TableField("matchflag")
    private Long matchflag;

    /**
     *
     */
    @TableField("flag1")
    private Long flag1;

    /**
     *
     */
    @TableField("flag2")
    private Long flag2;

    /**
     *
     */
    @TableField("flag3")
    private Long flag3;

    /**
     *
     */
    @TableField("sortorder")
    private Long sortorder;

    /**
     *
     */
    @TableField("process")
    private String process;

    /**
     *
     */
    @TableField("processid")
    private String processid;

    /**
     *
     */
    @TableField("processdate")
    private Date processdate;


}
