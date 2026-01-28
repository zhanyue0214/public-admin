package com.ruoyi.common.app;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;

/**
 * 常量
 *
 * @author i
 */
public class AppConst {

    /**
     * 项目名称
     */
    public static final String PROJECT_NAME = "daShang";
    public static final String PROJECT2_NAME = "caiShen";
    public static final String PROJECT3_NAME = "h5Jump";

    /**
     * 请求接口记录类型
     */
    public static final String LOG_TYPE_INSERT = "INSERT";
    public static final String LOG_TYPE_DEL = "DEL";
    public static final String LOG_TYPE_UPDATE = "UPDATE";
    public static final String LOG_TYPE_SELECT = "SELECT";
    public static final String LOG_TYPE_LOGIN = "LOGIN";
    public static final String LOG_TYPE_LOGIN_OUT = "LOGIN_OUT";
    public static final String LOG_TYPE_OTHER = "OTHER";
    public static final String LOG_TYPE_MONEY = "MONEY";
    public static final String LOG_TYPE_CALL_BACK = "CALL_BACK";

    /**
     * 状态标志:
     * 0   关闭
     * 1   开启
     */
    public static final String STATUS_FALSE = "0";
    public static final String STATUS_TRUE = "1";
    public static final Boolean STATUS_FALSE_B = false;
    public static final Boolean STATUS_TRUE_B = true;
    public static final String STATUS_FALSE_TEXT = "冻结";
    public static final String STATUS_TRUE_TEXT = "正常";

    /**
     * 删除标志:
     * 0   代表存在
     * 1   代表删除
     */
    public static final String IS_DEL_FALSE = "0";
    public static final String IS_DEL_TRUE = "1";


    /**
     * redis key
     */
    public static final String REDIS_TB_CONFIG = PROJECT_NAME + ":tb:config";
    public static final String REDIS_TB_TASK_REWARD_CONFIG = PROJECT_NAME + ":tb:taskRewardConfig";
    public static final String REDIS_LIST_TB_CAROUSEL_CHART = PROJECT_NAME + ":list:tb:carouselChart";
    public static final String APP2_REDIS_TB_CONFIG = PROJECT_NAME + ":app2:tb:config";
    public static final String APP2_REDIS_LIST_TEXT_SCROLLING = PROJECT_NAME + ":app2:list:textScrolling";
    public static final String APP3_REDIS_GAME_TRIAL_CONFIG = PROJECT_NAME + ":app3:gameTrial:Config";

    /**
     * JWT加密key
     * id       用户id
     */
    public static final String JWT_ID = "id";

    /**
     * 广告类型
     */
    public static final String AD_TYPE_1 = "1"; //图文广告
    public static final String AD_TYPE_2 = "2"; //信息流广告
    public static final String AD_TYPE_3 = "3"; //全屏广告
    public static final String AD_TYPE_4 = "4"; //激励广告
    public static final String AD_TYPE_5 = "5"; //任务广告
    public static final String AD_TYPE_6 = "6"; //插屏广告

    /**
     * redis key
     */
    public static final String REDIS_TB_APPLET = PROJECT_NAME + ":tb:applet:";
    public static final String REDIS_LIST_APPLET = PROJECT_NAME + ":list:applet";
    public static final String REDIS_LIST_WITHDRAWAL_RULES = PROJECT_NAME + ":list:withdrawalRules";
    public static final String REDIS_LIST_USER_TASK_TYPE = PROJECT_NAME + ":list:userTaskType";
    public static final String REDIS_TB_SYS_DICT_DATA = PROJECT_NAME + ":tb:sysDictData:";
    public static final String REDIS_TIMING_USER_TASK_REGISTRATION = PROJECT_NAME + ":timing:userTaskRegistration:";
    public static final String REDIS_TIMING_USER_TASK_REGISTRATION_REVIEW = PROJECT_NAME + ":timing:userTaskRegistrationReview:";
    public static final String REDIS_TB_H5_LA_XIN = PROJECT_NAME + ":tb:h5LaXin:";
    public static final String REDIS_TB_H5_LA_XIN_FORM = PROJECT_NAME + ":tb:h5LaXinForm:";
    public static final String REDIS_APP4_GAME_TRIAL_AD_TYPE = PROJECT_NAME + ":app4:list:gameTrialAdType:";
    public static final String REDIS_APP4_LIST_WITHDRAWAL_RULES = PROJECT_NAME + ":app4:list:withdrawalRules";

    /**
     * 证书加密方式
     * 1    密钥
     * 2    证书
     */
    public static final String ENCRYPTION_1 = "1";
    public static final String ENCRYPTION_2 = "2";

    /**
     * 跳转方式
     */
    public static final String JUMP_TYPE_0 = "0";
    public static final String JUMP_TYPE_1 = "1";
    public static final String JUMP_TYPE_2 = "2";
    public static final String JUMP_TYPE_3 = "3";
    public static final String JUMP_TYPE_4 = "4";
    public static final String JUMP_TYPE_0_TEXT = "不跳转";
    public static final String JUMP_TYPE_1_TEXT = "h5";
    public static final String JUMP_TYPE_2_TEXT = "小程序";
    public static final String JUMP_TYPE_3_TEXT = "任务";
    public static final String JUMP_TYPE_4_TEXT = "webView";

    /**
     * 文件保存地址
     */
    public static final String FILE_SAVE_SPLIT = "/";
    public static final String FILE_SAVE_APP = PROJECT_NAME + FILE_SAVE_SPLIT;
    public static final String FILE_SAVE_APP_APPLET = FILE_SAVE_APP + "applet";
    public static final String FILE_SAVE_APP_CAROUSEL_CHART = FILE_SAVE_APP + "carouselChart";
    public static final String FILE_SAVE_APP_TASK_REGISTRATION_REJECTION = FILE_SAVE_APP + "taskRegistrationRejection";
    public static final String FILE_SAVE_APP_TASK_REGISTRATION_MES = FILE_SAVE_APP + "taskRegistrationMes";
    public static final String FILE_SAVE_APP_USER = FILE_SAVE_APP + "user";
    public static final String FILE_SAVE_APP2 = PROJECT2_NAME + FILE_SAVE_SPLIT;
    public static final String FILE_SAVE_APP2_CONFIG = FILE_SAVE_APP2 + "config";
    public static final String FILE_SAVE_APP2_TEXT_SCROLLING = FILE_SAVE_APP2 + "textScrolling";
    public static final String FILE_SAVE_APP3 = PROJECT3_NAME + FILE_SAVE_SPLIT;
    public static final String FILE_SAVE_APP3_LA_XIN = FILE_SAVE_APP3 + "laXin";

    /**
     * 获取用户任务文件保存地址
     *
     * @param userTaskId  任务表id
     * @param getTaskStep 是否返回任务步骤目录
     * @return 文件保存地址
     */
    public static String GET_FILE_SAVE_APP_USER_TASK(Long userTaskId, boolean getTaskStep) {
        if (ObjectUtils.isEmpty(userTaskId)) {
            throw new RuntimeException("获取文件地址失败,id为空");
        }
        String path = AppConst.FILE_SAVE_APP + "userTask" + FILE_SAVE_SPLIT + userTaskId;
        if (getTaskStep) {
            path = path + FILE_SAVE_SPLIT + "userTaskStep";
        }
        return path;
    }

    /**
     * 更新用户余额类型
     * 5   任务广告奖励
     */
    public static final String UPDATE_USER_AMOUNT_TYPE_1 = "1"; // 图文广告
    public static final String UPDATE_USER_AMOUNT_TYPE_2 = "2"; // 信息流广告
    public static final String UPDATE_USER_AMOUNT_TYPE_3 = "3"; // 全屏广告
    public static final String UPDATE_USER_AMOUNT_TYPE_4 = "4"; // 激励广告
    public static final String UPDATE_USER_AMOUNT_TYPE_5 = "5"; // 任务广告
    public static final String UPDATE_USER_AMOUNT_TYPE_6 = "6"; // 插屏广告
    public static final String UPDATE_USER_AMOUNT_TYPE_7 = "7"; // 提现申请
    public static final String UPDATE_USER_AMOUNT_TYPE_8 = "8"; // 提现驳回
    public static final String UPDATE_USER_AMOUNT_TYPE_9 = "9"; // 高佣任务
    public static final String UPDATE_USER_AMOUNT_TYPE_1_TEXT = "图文广告";
    public static final String UPDATE_USER_AMOUNT_TYPE_2_TEXT = "信息流广告";
    public static final String UPDATE_USER_AMOUNT_TYPE_3_TEXT = "全屏广告";
    public static final String UPDATE_USER_AMOUNT_TYPE_4_TEXT = "激励广告";
    public static final String UPDATE_USER_AMOUNT_TYPE_5_TEXT = "任务广告";
    public static final String UPDATE_USER_AMOUNT_TYPE_6_TEXT = "插屏广告";
    public static final String UPDATE_USER_AMOUNT_TYPE_7_TEXT = "提现申请";
    public static final String UPDATE_USER_AMOUNT_TYPE_8_TEXT = "提现驳回";
    public static final String UPDATE_USER_AMOUNT_TYPE_9_TEXT = "高佣任务";

    /**
     * 更新用户余额类型
     * 5   任务广告奖励
     */
    public static final String APP4_UPDATE_USER_AMOUNT_TYPE_1 = "1"; // 图文广告
    public static final String APP4_UPDATE_USER_AMOUNT_TYPE_2 = "2"; // 信息流广告
    public static final String APP4_UPDATE_USER_AMOUNT_TYPE_3 = "3"; // 全屏广告
    public static final String APP4_UPDATE_USER_AMOUNT_TYPE_1_TEXT = "任务奖励";
    public static final String APP4_UPDATE_USER_AMOUNT_TYPE_2_TEXT = "提现申请";
    public static final String APP4_UPDATE_USER_AMOUNT_TYPE_3_TEXT = "提现驳回";


    /**
     * 用户余额变动日志状态
     * 0   待审核
     * 1   通过
     * 2   驳回
     */
    public static final String USER_BALANCE_LOG_STATUS_0 = "0";
    public static final String USER_BALANCE_LOG_STATUS_1 = "1";
    public static final String USER_BALANCE_LOG_STATUS_2 = "2";
    public static final String USER_BALANCE_LOG_STATUS_0_TEXT = "待审核";
    public static final String USER_BALANCE_LOG_STATUS_1_TEXT = "通过";
    public static final String USER_BALANCE_LOG_STATUS_2_TEXT = "驳回";

    /**
     * 任务状态
     */
    public static final String TASK_STATUS_01 = "-1";
    public static final String TASK_STATUS_0 = "0";
    public static final String TASK_STATUS_1 = "1";
    public static final String TASK_STATUS_2 = "2";
    public static final String TASK_STATUS_3 = "3";
    public static final String TASK_STATUS_4 = "4";
    public static final String TASK_STATUS_01_TEXT = "草稿";
    public static final String TASK_STATUS_0_TEXT = "审核中";
    public static final String TASK_STATUS_1_TEXT = "悬赏中";
    public static final String TASK_STATUS_2_TEXT = "未通过";
    public static final String TASK_STATUS_3_TEXT = "已下架";
    public static final String TASK_STATUS_4_TEXT = "已暂停";

    // 任务重复次数类型
    public static final String USER_TASK_FREQUENCY_TYPE_1 = "1";
    public static final String USER_TASK_FREQUENCY_TYPE_2 = "2";
    public static final String USER_TASK_FREQUENCY_TYPE_3 = "3";
    public static final String USER_TASK_FREQUENCY_TYPE_1_TEXT = "每人一次";
    public static final String USER_TASK_FREQUENCY_TYPE_2_TEXT = "每人多次";
    public static final String USER_TASK_FREQUENCY_TYPE_3_TEXT = "每天一次";

    /**
     * 分页查询默认参数
     */
    public static final Integer DEFAULT_PAGE_NUM = 0;
    public static final Integer DEFAULT_PAGE_SIZE = 10;

    /**
     * 任务报名状态
     */
    public static final String TASK_REGISTRATION_STATUS_0 = "0";
    public static final String TASK_REGISTRATION_STATUS_1 = "1";
    public static final String TASK_REGISTRATION_STATUS_2 = "2";
    public static final String TASK_REGISTRATION_STATUS_3 = "3";
    public static final String TASK_REGISTRATION_STATUS_4 = "4";
    public static final String TASK_REGISTRATION_STATUS_5 = "5";
    public static final String TASK_REGISTRATION_STATUS_0_TEXT = "未提交";
    public static final String TASK_REGISTRATION_STATUS_1_TEXT = "审核中";
    public static final String TASK_REGISTRATION_STATUS_2_TEXT = "已通过";
    public static final String TASK_REGISTRATION_STATUS_3_TEXT = "未通过";
    public static final String TASK_REGISTRATION_STATUS_4_TEXT = "已放弃";
    public static final String TASK_REGISTRATION_STATUS_5_TEXT = "已过期";

    /**
     * 用户任务步骤类型
     */
    public static final String USER_TASK_STEP_TYPE_1 = "1";
    public static final String USER_TASK_STEP_TYPE_2 = "2";
    public static final String USER_TASK_STEP_TYPE_3 = "3";
    public static final String USER_TASK_STEP_TYPE_4 = "4";
    public static final String USER_TASK_STEP_TYPE_5 = "5";
    public static final String USER_TASK_STEP_TYPE_6 = "6";
    public static final String USER_TASK_STEP_TYPE_1_TEXT = "输入网址";
    public static final String USER_TASK_STEP_TYPE_2_TEXT = "图文说明";
    public static final String USER_TASK_STEP_TYPE_3_TEXT = "传二维码";
    public static final String USER_TASK_STEP_TYPE_4_TEXT = "复制数据";
    public static final String USER_TASK_STEP_TYPE_5_TEXT = "收集截图";
    public static final String USER_TASK_STEP_TYPE_6_TEXT = "收集信息";

    /**
     * 支付宝用户登录方式
     * 1    openid
     * 2    userId
     */
    public static final String APP_USER_LOGIN_TYPE_1 = "1";
    public static final String APP_USER_LOGIN_TYPE_2 = "2";
    public static final String APP_USER_LOGIN_TYPE_1_TEXT = "openid";
    public static final String APP_USER_LOGIN_TYPE_2_TEXT = "userId";

    // 字符串切割数组标识
    public static final String STRING_SPLIT = "、";


    public static final String APPLET_MODEL_TYPE_1 = "1";
    public static final String APPLET_MODEL_TYPE_2 = "2";
    public static final String APPLET_MODEL_TYPE_3 = "3";
    public static final String APPLET_MODEL_TYPE_4 = "4";
    public static final String APPLET_MODEL_TYPE_1_TEXT = "悬赏";
    public static final String APPLET_MODEL_TYPE_2_TEXT = "财神";
    public static final String APPLET_MODEL_TYPE_3_TEXT = "悬赏（无高佣任务）";
    public static final String APPLET_MODEL_TYPE_4_TEXT = "游戏（闲玩）";

    /**
     * 拉新表单输入栏类型
     */
    public static final String H5_LA_XIN_INPUT_TYPE_1 = "1";
    public static final String H5_LA_XIN_INPUT_TYPE_2 = "2";
    public static final String H5_LA_XIN_INPUT_TYPE_3 = "3";
    public static final String H5_LA_XIN_INPUT_TYPE_4 = "4";
    public static final String H5_LA_XIN_INPUT_TYPE_1_TEXT = "文本";
    public static final String H5_LA_XIN_INPUT_TYPE_2_TEXT = "身份证";
    public static final String H5_LA_XIN_INPUT_TYPE_3_TEXT = "手机号";
    public static final String H5_LA_XIN_INPUT_TYPE_4_TEXT = "下拉框";

    /**
     * 通过与失败
     */
    public static final String SUCCESS_OR_ERR_STATUS_1 = "1";
    public static final String SUCCESS_OR_ERR_STATUS_2 = "2";
    public static final String SUCCESS_OR_ERR_STATUS_1_TEXT = "通过";
    public static final String SUCCESS_OR_ERR_STATUS_2_TEXT = "失败";

    /**
     * 系统类型
     */
    public static final String APP4_GAME_TRIAL_P_TYPE_1 = "1";
    public static final String APP4_GAME_TRIAL_P_TYPE_2 = "2";
    public static final String APP4_GAME_TRIAL_P_TYPE_1_TEXT = "ios";
    public static final String APP4_GAME_TRIAL_P_TYPE_2_TEXT = "android";

    /**
     * 登录失败
     */
    public static final String LOGIN_ERR_CODE_BLACKLIST = "2001";

}
