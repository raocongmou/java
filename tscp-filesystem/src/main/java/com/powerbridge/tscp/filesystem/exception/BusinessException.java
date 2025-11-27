package com.powerbridge.tscp.filesystem.exception;
import com.powerbridge.tscp.filesystem.enums.BaseResultEnum;

public class BusinessException extends Exception {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public BusinessException() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BusinessException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		// TODO Auto-generated constructor stub
	}

	public BusinessException(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}

	public BusinessException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public BusinessException(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

	/**枚举*/
    private BaseResultEnum resultEnum;
    /**参数属性*/
    private String param;

	/**
	 * 统一异常枚举处理
	 * @param resultEnum
	 */
	public BusinessException(BaseResultEnum resultEnum) {
		super(resultEnum.getMsg());
		this.resultEnum = resultEnum;
	}

	public BusinessException(BaseResultEnum resultEnum,String param) {
		super(resultEnum.getMsg());
		this.resultEnum = resultEnum;
		this.param = param;
	}

	public BaseResultEnum getResultEnum() {
		return resultEnum;
	}

	public void setResultEnum(BaseResultEnum resultEnum) {
		this.resultEnum = resultEnum;
	}
	public String getParam() {
		return param;
	}
	public void setParam(String param) {
		this.param = param;
	}

}
