package org.dromara.common.log.annotation;

import java.lang.annotation.*;

/**
 * 特殊字段注解 - 用于标识实体类中的特殊字段
 */
@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DocumentNumber {

    String value() default ""; // 单据类型描述，如"产品编码", "订单号"等
    int order() default 0;     // 排序，如果一个实体有多个单据号字段时使用
}
