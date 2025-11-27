package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("datav_1")
@DS("screen")
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class Datav1 implements Serializable{/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@TableField("pkid")
	private String pkid;

	@TableField("type")
	private String type;

	@TableField("name")
	private String name;


	@TableField("val")
	private String val;

	@TableField("s")
	private String s;

	@TableField("sortorder")
	private Integer sortorder;

	@TableField("code")
	private String code;

	@TableField("datalevel")
	private String datalevel;

	@TableField("parent_type")
	private String parentType;

	@TableField("parent_name")
	private String parentName;
}
