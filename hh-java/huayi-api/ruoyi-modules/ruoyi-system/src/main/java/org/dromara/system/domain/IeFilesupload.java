package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.BaseEntity;

import java.io.Serial;

/**
 * 通用单据附件对象 ie_filesupload
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ie_filesupload")
@DS("master")
public class IeFilesupload extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 对应表id
     */
    private Long docentry;

    /**
     * ossid
     */
    private Long ossid;

    /**
     * 文件url
     */
    private String fileurl;

    /**
     * 附件标题
     */
    private String title;

    /**
     * 文件后缀名
     */
    private String fileSuffix;

    /**
     * 上传的对应的表模块编号
     */
    private String objectno;


    private String objno;


    private String fileclass;

}
