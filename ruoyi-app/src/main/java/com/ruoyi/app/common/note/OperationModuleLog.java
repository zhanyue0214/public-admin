package com.ruoyi.app.common.note;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义操作日志模块注解
 *
 * @author i
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME) //注解在哪个阶段执行
public @interface OperationModuleLog {
    String operModul() default ""; // 操作模块

}
