package com.ruoyi.app4GameTrial.service;

import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app4GameTrial.po.App4GameTrialGetPageMesPo;
import com.ruoyi.app4GameTrial.po.quWan.App4TryApiAdClickPo;
import com.ruoyi.app4GameTrial.po.quWan.QuWanTryApiListPo;
import com.ruoyi.app4GameTrial.po.quWan.tryApiAdInfo.App4TryApiAdInfoPo;
import com.ruoyi.app4GameTrial.po.redis.withdrawalRules.App4RedisWithdrawalRulesPo;
import com.ruoyi.app4GameTrial.vio.openInterface.App4MyActionAdListVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiAdClickVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiAdInfoVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiListVio;

import java.util.List;

/**
 * 游戏管理基础配置Service接口
 *
 * @author ruoyi
 * @date 2025-11-13
 */
public interface IApp4Service {

    /**
     * 获取页面配置
     *
     * @return 页面配置
     */
    App4GameTrialGetPageMesPo getPageMesByRedis();

    /**
     * 获取广告类型列表
     *
     * @return 广告类型列表
     */
    List<LabelValuePo> getAdType();

    /**
     * 获取广告列表
     * https://www.showdoc.com.cn/xianwanv2/3152913582933884
     *
     * @param vio 查询条件
     * @return 广告列表
     */
    QuWanTryApiListPo tryApiList(App4TryApiListVio vio);

    /**
     * 我参与的广告列表
     * https://www.showdoc.com.cn/xianwanv2/4054739229830765
     *
     * @param vio 查询条件
     * @return 广告列表
     */
    QuWanTryApiListPo myActionAdList(App4MyActionAdListVio vio);

    /**
     * 广告详情
     * https://www.showdoc.com.cn/xianwanv2/3153571923300849
     *
     * @param vio 查询条件
     * @return 广告详情
     */
    App4TryApiAdInfoPo tryApiAdInfo(App4TryApiAdInfoVio vio);

    /**
     * 用户点击-下载APP
     *
     * @param vio 查询条件
     * @return 结果
     */
    App4TryApiAdClickPo tryApiAdClick(App4TryApiAdClickVio vio);

    /**
     * 获取提现规则列表
     *
     * @return 列表
     */
    List<App4RedisWithdrawalRulesPo> getWithdrawalRulesList();

}
