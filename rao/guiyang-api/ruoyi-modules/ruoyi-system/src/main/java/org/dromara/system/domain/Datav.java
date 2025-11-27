package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("datav")
@DS("screen")
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class Datav implements Serializable{/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@TableField("code")
	private String code;

	@TableField("type")
	private String type;

	@TableField("name")
	private String name;

	@TableField("val")
	private String val;

	@TableField("s")
	private String s;
}
