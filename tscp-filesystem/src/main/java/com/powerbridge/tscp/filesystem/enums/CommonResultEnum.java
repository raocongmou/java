package com.powerbridge.tscp.filesystem.enums;

/**
 * 公共返回码定义 1-1000
 */
public enum CommonResultEnum implements BaseResultEnum {
	/**
	 * 请求成功
	 */
	SUCCESS(200, "成功"),
	/**
	 * 请求失败
	 */
	BAD_REQUEST(400, "请求失败"),
	/**
	 * 请求无权限
	 */
	NOTAUTHORIZATION(401, "请求无权限"),
	/**
	 * 您的账号已在别处登录，请重新登陆
	 */
	NOTAUTHORIZATION_402(402, "您的账号已在别处登录，请重新登陆"),
	/**
	 * 请求地址不存在
	 */
	NO_ERROR(404, "请求地址不存在"),

	TOKEN_EXPIRE(414, "token已过期，请重新登录"),

	/**
	 * 服务器发生异常
	 */
	SERVER_ERROR(500, "服务器发生异常"),

	/**
	 * 系统异常
	 */
	COMMON_ERROR_601(601, "系统异常"),
	/**
	 * 缺少参数或值为空
	 */
	COMMON_ERROR_602(602,"缺少参数或值为空或参数不合法"),

	/**
	 * 参数{0}不能为空
	 */
	COMMON_ERROR_603(603,"参数{0}不能为空"),
	/**
	 * 参数{0}无效
	 */
	COMMON_ERROR_604(604,"参数{0}无效"),

	COMMON_ERROR_605(605,"该记录不存在"),
	/**
	 * 更新密码时原密码不正确
	 */
	COMMON_ERROR_609(609,"原密码不正确"),

	/**
	 * 更新密码时两次输入的不一致
	 */
	COMMON_ERROR_610(610,"两次密码不一致"),

	/**
	 * 新密码与原密码一致
	 */
	COMMON_ERROR_611(611,"新密码与原密码一致"),

	/**
	 * 用户密码不能为空
	 */
	COMMON_ERROR_613(613,"用户密码不能为空"),

	COMMON_ERROR_613_1(6131,"密码长度不能小于6!"),

	COMMON_ERROR_613_2(6132,"密码强度不够，至少包含数字、大小写字母、特殊符号中的2种"),

	/**
	 * 验证码错误
	 */
	VERIFICODE_ERROR_614(614, "验证码错误"),

	VERIFICODE_ERROR_614_1(612, "验证码不能为空"),
	/**
	 * 用户名或密码错误
	 */
	COMMON_ERROR_615(615,"用户名或密码错误"),

	/**
	 * 账户被冻结,用户是停用状态（useStatus：1）
	 */
	COMMON_ERROR_617(617,"账户被冻结"),

	/**
	 * 该账号超过有效期
	 */
	COMMON_ERROR_617_1(618,"该账号超过有效期"),

	/**
	 * 手机号码格式错误
	 */
	COMMON_ERROR_616(616,"手机号码格式错误"),
	/**
	 * 密码输入错误，请重新输入
	 */
	COMMON_ERROR_619(619,"密码输入错误，请重新输入"),
	/**
	 * 文件大小超出限制
	 */
	COMMON_ERROR_620(620,"文件大小不能超过20M"),
	/**
	 * 密钥错误
	 */
	COMMON_ERROR_621(621,"{0}密钥错误"),

	/**远程服务调用出现异常**/
	SERVICE_EXCEPTION(9000,"{0}"),

	//========================= 以下为具体业务类 =========================

	ROLE_SUPER_ADMIN_EXITS(2000,"超级管理员已存在"),

	/** excel表数据格式错误  **/
	ENTERPRISE_EXCEL_ERROR(1000,"{0}"),

	ENTERPRISE_NOT_ESIST(1001,"该企业主表信息不存在！"),

	ORG_PARAME_NOT_EXIST(1003,"当前组织机构编码不存在Redis参数！"),

	UNIFIED_CREDIT_CODE_EXIST(1004,"统一社会信用代码已存在！"),
	;

	private int code;

	private String msg;

	CommonResultEnum(int code, String msg) {
		this.code = code;
		this.msg = msg;
	}

	public int getCode() {
		return code;
	}

	public String getMsg() {
		return msg;
	}

}
