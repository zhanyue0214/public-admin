package com.ruoyi.app.common.util;

import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.utils.StringUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description 公共方法
 * @Author i
 * @Date 2024/6/20 20:10
 */
public class PublicUtils {

    /**
     * 数据库文件去掉前面的字符串，返回的字符串与RuoYiConfig.getUploadPath()拼接成完整地址
     *
     * @param str 字符串
     * @return 字符串
     */
    public static String removeStrFileUrl(String str) {
        String delStr = "/profile/upload";
        if (str.indexOf(delStr) == 0) {
            return str.replaceFirst(delStr, "");
        } else {
            return str;
        }
    }

    /**
     * 通过反射修改对象的字段值
     *
     * @param obj       目标对象
     * @param fieldName 字段名
     * @param newValue  新值
     */
    public static void modifyFieldByReflection(Object obj, String fieldName, Object newValue) {
        try {
            Class<?> clazz = obj.getClass();
            Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true); // 设置可访问私有字段
            field.set(obj, newValue);
        } catch (Exception e) {
            throw new RuntimeException("修改表字段失败：" + e.getMessage());
        }
    }

    /**
     * 获取任务报名状态
     */
    public static List<LabelValuePo> getUserTaskRegistrationList() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.TASK_REGISTRATION_STATUS_0_TEXT, AppConst.TASK_REGISTRATION_STATUS_0));
        pos.add(new LabelValuePo(AppConst.TASK_REGISTRATION_STATUS_1_TEXT, AppConst.TASK_REGISTRATION_STATUS_1));
        pos.add(new LabelValuePo(AppConst.TASK_REGISTRATION_STATUS_2_TEXT, AppConst.TASK_REGISTRATION_STATUS_2));
        pos.add(new LabelValuePo(AppConst.TASK_REGISTRATION_STATUS_3_TEXT, AppConst.TASK_REGISTRATION_STATUS_3));
        pos.add(new LabelValuePo(AppConst.TASK_REGISTRATION_STATUS_4_TEXT, AppConst.TASK_REGISTRATION_STATUS_4));
        pos.add(new LabelValuePo(AppConst.TASK_REGISTRATION_STATUS_5_TEXT, AppConst.TASK_REGISTRATION_STATUS_5));
        return pos;
    }

    /**
     * 获取任务报名状态
     */
    public static LabelValueMapListPo getUserTaskStatusMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.TASK_STATUS_01_TEXT, AppConst.TASK_STATUS_01));
        pos.add(new LabelValuePo(AppConst.TASK_STATUS_0_TEXT, AppConst.TASK_STATUS_0));
        pos.add(new LabelValuePo(AppConst.TASK_STATUS_1_TEXT, AppConst.TASK_STATUS_1));
        pos.add(new LabelValuePo(AppConst.TASK_STATUS_2_TEXT, AppConst.TASK_STATUS_2));
        pos.add(new LabelValuePo(AppConst.TASK_STATUS_3_TEXT, AppConst.TASK_STATUS_3));
        pos.add(new LabelValuePo(AppConst.TASK_STATUS_4_TEXT, AppConst.TASK_STATUS_4));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取任务重复次数类型
     */
    public static LabelValueMapListPo getUserTaskFrequencyMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.USER_TASK_FREQUENCY_TYPE_1_TEXT, AppConst.USER_TASK_FREQUENCY_TYPE_1));
        pos.add(new LabelValuePo(AppConst.USER_TASK_FREQUENCY_TYPE_2_TEXT, AppConst.USER_TASK_FREQUENCY_TYPE_2));
        pos.add(new LabelValuePo(AppConst.USER_TASK_FREQUENCY_TYPE_3_TEXT, AppConst.USER_TASK_FREQUENCY_TYPE_3));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取用户余额变更类型
     */
    public static LabelValueMapListPo getUpdateUserAmountTypeMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_1_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_1));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_2_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_2));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_3_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_3));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_4_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_4));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_5_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_5));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_6_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_6));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_7_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_7));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_8_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_8));
        pos.add(new LabelValuePo(AppConst.UPDATE_USER_AMOUNT_TYPE_9_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_9));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取用户余额变更表状态类型
     */
    public static LabelValueMapListPo getUserBalanceLogStatusMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.USER_BALANCE_LOG_STATUS_0_TEXT, AppConst.USER_BALANCE_LOG_STATUS_0));
        pos.add(new LabelValuePo(AppConst.USER_BALANCE_LOG_STATUS_1_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_1));
        pos.add(new LabelValuePo(AppConst.USER_BALANCE_LOG_STATUS_2_TEXT, AppConst.UPDATE_USER_AMOUNT_TYPE_2));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取用户登录方式信息
     */
    public static LabelValueMapListPo getUserLoginTypeMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.APP_USER_LOGIN_TYPE_1_TEXT, AppConst.APP_USER_LOGIN_TYPE_1));
        pos.add(new LabelValuePo(AppConst.APP_USER_LOGIN_TYPE_2_TEXT, AppConst.APP_USER_LOGIN_TYPE_2));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取小程序模板类型
     */
    public static LabelValueMapListPo getAppletModelMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.APPLET_MODEL_TYPE_1_TEXT, AppConst.APPLET_MODEL_TYPE_1));
        pos.add(new LabelValuePo(AppConst.APPLET_MODEL_TYPE_2_TEXT, AppConst.APPLET_MODEL_TYPE_2));
        pos.add(new LabelValuePo(AppConst.APPLET_MODEL_TYPE_3_TEXT, AppConst.APPLET_MODEL_TYPE_3));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取拉新表单输入栏类型
     */
    public static LabelValueMapListPo getH5LaXinInputTypeMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.H5_LA_XIN_INPUT_TYPE_1_TEXT, AppConst.H5_LA_XIN_INPUT_TYPE_1));
        pos.add(new LabelValuePo(AppConst.H5_LA_XIN_INPUT_TYPE_2_TEXT, AppConst.H5_LA_XIN_INPUT_TYPE_2));
        pos.add(new LabelValuePo(AppConst.H5_LA_XIN_INPUT_TYPE_3_TEXT, AppConst.H5_LA_XIN_INPUT_TYPE_3));
        pos.add(new LabelValuePo(AppConst.H5_LA_XIN_INPUT_TYPE_4_TEXT, AppConst.H5_LA_XIN_INPUT_TYPE_4));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取跳转方式类型
     */
    public static LabelValueMapListPo getJumpTypeMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.JUMP_TYPE_0_TEXT, AppConst.JUMP_TYPE_0));
        pos.add(new LabelValuePo(AppConst.JUMP_TYPE_1_TEXT, AppConst.JUMP_TYPE_1));
        pos.add(new LabelValuePo(AppConst.JUMP_TYPE_2_TEXT, AppConst.JUMP_TYPE_2));
        pos.add(new LabelValuePo(AppConst.JUMP_TYPE_3_TEXT, AppConst.JUMP_TYPE_3));
        pos.add(new LabelValuePo(AppConst.JUMP_TYPE_4_TEXT, AppConst.JUMP_TYPE_4));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

    /**
     * 获取成功或失败类型
     */
    public static LabelValueMapListPo getSuccessOrErrMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.SUCCESS_OR_ERR_STATUS_1_TEXT, AppConst.SUCCESS_OR_ERR_STATUS_1));
        pos.add(new LabelValuePo(AppConst.SUCCESS_OR_ERR_STATUS_2_TEXT, AppConst.SUCCESS_OR_ERR_STATUS_2));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }


    /**
     * 初始化url, 去除末尾的斜杠
     *
     * @param url 后台地址
     * @return 处理后的地址
     */
    public static String checkAndSetUrl(String url) {
        if (StringUtils.isEmpty(url)) {
            return "";
        }
        if (url.indexOf("http") != 0) {
            throw new RuntimeException("后台地址必须以‘http’或‘https’开头");
        }
        if (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }
        return url;
    }

}