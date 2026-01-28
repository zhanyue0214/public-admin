package com.ruoyi.common.app.util;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.ruoyi.common.core.domain.model.LoginAppUser;
import com.ruoyi.common.utils.SecurityUtils;

import static com.ruoyi.common.utils.SecurityUtils.getLoginAppUser;

/**
 * 方法名app开头则针对移动端用户
 * ruoyi开头则针对后端
 * 如果没有都没有则先获取后台或者移动端id
 *
 * @author i
 */
public class UserUtil {

//    /**
//     * 获取登录人id，没有则抛出异常
//     * 先获取后台登录人id没有在获取移动端id
//     */
//    public static Long getLoginId() {
//        Long userId = getLoginIdOrNull();
//        if (ObjectUtils.isEmpty(userId)) {
//            throw new RuntimeException("请先登录");
//        }
//        return userId;
//    }

    /**
     * 获取登录人id,没有则返回null
     * 先获取后台登录人id没有在获取移动端id
     */
    public static String getLoginIdOrNull() {
        Long userId = ruoYiGetLoginId();
        if (!ObjectUtils.isEmpty(userId)) {
            return String.valueOf(userId);
        }
        LoginAppUser appUser = appGetUserMesMapOrNull();
        if (ObjectUtils.isEmpty(appUser)) {
            return null;
        }
        return appUser.getUserId();
    }

    /**
     * 获取登录人id,没有则返回null
     * 先获取后台登录人id没有在获取移动端id
     */
    public static String getLoginIdOrNullStr() {
        String userId = getLoginIdOrNull();
        if (ObjectUtils.isEmpty(userId)) {
            return null;
        } else {
            return userId;
        }
    }

    /**
     * 获取token中的用户信息(没有就抛异常)
     */
    public static LoginAppUser appGetLoginUser() {
        return getLoginAppUser();
    }

    /**
     * 获取token中的用户信息(没有返回null)
     */
    public static LoginAppUser appGetUserMesMapOrNull() {
        try {
            return appGetLoginUser();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取移动端登录人id
     */
    public static String appGetLoginId() {
        try {
            return appGetLoginUser().getUserId();
        } catch (Exception e) {
            throw new RuntimeException("请先登录");
        }
    }

    /**
     * 获取移动端登录人id
     */
    public static String appGetLoginIdOrNull() {
        try {
            return appGetLoginUser().getUserId();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取后台管理登录人id
     */
    public static Long ruoYiGetLoginId() {
        try {
            return SecurityUtils.getLoginUser().getUserId();
        } catch (Exception e) {
            return null;
        }
    }


}
