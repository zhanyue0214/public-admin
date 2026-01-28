package com.ruoyi.app.common.management;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.common.note.OperationModuleLog;
import com.ruoyi.app.domain.log.AppExceptionLog;
import com.ruoyi.app.domain.log.AppOperationLog;
import com.ruoyi.app.service.log.IExceptionLogService;
import com.ruoyi.app.service.log.IOperationLogService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.utils.ip.IpUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static com.ruoyi.common.utils.SecurityUtils.getLoginAppUser;

/**
 * 切面处理类，操作日志异常日志记录处理
 *
 * @author wu
 * @date 2019/03/21
 */
@Aspect
@Component
public class OperLogAspect {

    @Autowired
    private IOperationLogService operationLogService;

    @Autowired
    private IExceptionLogService exceptionLogService;

    /**
     * 设置操作日志切入点 记录操作日志 在注解的位置切入代码
     */
    @Pointcut("@annotation(com.ruoyi.app.common.note.OperationLog)")
    public void operLogPoinCut() {
    }

    /**
     * 设置操作异常切入点记录异常日志 扫描所有controller包下操作
     */
    @Pointcut("execution(* com.ruoyi.app.controller..*.*(..))")
    public void operExceptionLogPoinCut() {
    }

    /**
     * 操作前切入
     *
     * @param joinPoint 切入点
     */
    @Before("operLogPoinCut()")
    public void before(JoinPoint joinPoint) {
        try {
//            System.out.println(123);
        } catch (Exception e) {

        }
    }

    /**
     * 正常返回通知，拦截用户操作日志，连接点正常执行完成后执行， 如果连接点抛出异常，则不会执行
     *
     * @param joinPoint 切入点
     * @param keys      返回结果
     */
    @AfterReturning(value = "operLogPoinCut()", returning = "keys")
    public void saveOperLog(JoinPoint joinPoint, Object keys) {
        try {
            // 获取RequestAttributes
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            // 从获取RequestAttributes中获取HttpServletRequest的信息
            HttpServletRequest request = (HttpServletRequest) requestAttributes
                    .resolveReference(RequestAttributes.REFERENCE_REQUEST);

            AppOperationLog operlog = new AppOperationLog();
            // 从切面织入点处通过反射机制获取织入点处的方法
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            // 获取切入点所在的方法
            Method method = signature.getMethod();
            // 获取请求的类
            Class<?> aClass = joinPoint.getTarget().getClass();
            OperationModuleLog opModuleLog = aClass.getAnnotation(OperationModuleLog.class);
            if (null != opModuleLog) {
                // 操作模块
                operlog.setModule(opModuleLog.operModul());
            }
            // 获取操作
            OperationLog opLog = method.getAnnotation(OperationLog.class);
            if (opLog != null) {
                // 操作类型
                String operationType = opLog.operationType();
                switch (operationType) {
                    // 过滤保存类型
                    case AppConst.LOG_TYPE_SELECT:
                        return;
                    default:
                        break;
                }
                operlog.setType(operationType);
                // 操作描述
                operlog.setDescription(opLog.operationDesc());
            }
            // 获取请求的方法名
            String methodName = method.getName();
//            // 判断是否是登录接口
//            boolean isLogin = "Login".equals(methodName);
//            if (isLogin) {
//                // 登陆接口不做记录
//                return;
//            }
            // 获取请求的类名
            String className = aClass.getName();
            methodName = className + "." + methodName;
            // 请求方法
            operlog.setMethod(methodName);
            // 请求的参数
            Map<String, String> rtnMap = converMap(request.getParameterMap());
            // 将参数所在的数组转换成json
            String params = JSONObject.toJSONString(rtnMap);
            // 请求参数
            operlog.setReqParam(params);
            // 返回结果
            operlog.setResParam(JSONObject.toJSONString(keys));
            // 请求用户ID
            String loginId = UserUtil.getLoginIdOrNull();
            if (!StringUtils.isEmpty(loginId)) {
                operlog.setUserId(loginId);
            }
            // 请求IP
            operlog.setIp(IpUtils.getIpAddr());
            // 请求URI
            operlog.setUri(request.getRequestURI());
            this.operationLogService.save(operlog);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 异常返回通知，用于拦截异常日志信息 连接点抛出异常后执行
     *
     * @param joinPoint 切入点
     * @param e         异常信息
     */
    @AfterThrowing(pointcut = "operExceptionLogPoinCut()", throwing = "e")
    public void saveExceptionLog(JoinPoint joinPoint, Throwable e) {
        String eClassName = e.getClass().getName();
        if ("java.lang.RuntimeException".equals(eClassName) || "RuntimeException".equals(eClassName)) {
            // 手动抛出的异常不存储
            return;
        }
        // 获取RequestAttributes
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        // 从获取RequestAttributes中获取HttpServletRequest的信息
        HttpServletRequest request = (HttpServletRequest) requestAttributes
                .resolveReference(RequestAttributes.REFERENCE_REQUEST);
        AppExceptionLog excLog = new AppExceptionLog();
        try {
            // 从切面织入点处通过反射机制获取织入点处的方法
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            // 获取切入点所在的方法
            Method method = signature.getMethod();
            // 获取请求的类名
            String className = joinPoint.getTarget().getClass().getName();
            // 获取请求的方法名
            String methodName = method.getName();
            methodName = className + "." + methodName;
            // 请求的参数
            Map<String, String> rtnMap = converMap(request.getParameterMap());
            // 将参数所在的数组转换成json
            String params = JSONObject.toJSONString(rtnMap);
            // 请求参数
            excLog.setReqParam(params);
            // 请求方法名
            excLog.setMessage(methodName);
            // 异常名称
            excLog.setName(e.getClass().getName());
            // 异常信息
            excLog.setMessage(stackTraceToString(e.getClass().getName(), e.getMessage(), e.getStackTrace()));
            // 操作员ID
            excLog.setUserId(String.valueOf(getLoginAppUser().getUserId()));
            // 操作URI
            excLog.setUri(request.getRequestURI());
            // 操作员IP
            excLog.setIp(getLoginAppUser().getIpaddr());
            this.exceptionLogService.save(excLog);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /**
     * 转换request 请求参数
     *
     * @param paramMap request获取的参数数组
     */
    private Map<String, String> converMap(Map<String, String[]> paramMap) {
        Set<String> strings = paramMap.keySet();
        Map<String, String> rtnMap = new HashMap<String, String>(strings.size());
        for (String key : strings) {
            rtnMap.put(key, paramMap.get(key)[0]);
        }
        return rtnMap;
    }

    /**
     * 转换异常信息为字符串
     *
     * @param exceptionName    异常名称
     * @param exceptionMessage 异常信息
     * @param elements         堆栈信息
     */
    private String stackTraceToString(String exceptionName, String exceptionMessage, StackTraceElement[] elements) {
        StringBuffer strbuff = new StringBuffer();
        for (StackTraceElement stet : elements) {
            strbuff.append(stet + "\n");
        }
        String message = exceptionName + ":" + exceptionMessage + "\n\t" + strbuff.toString();
        return message;
    }
}
