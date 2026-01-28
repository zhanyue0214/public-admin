package com.ruoyi.app4GameTrial.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app4GameTrial.po.App4GameTrialGetPageMesPo;
import com.ruoyi.app4GameTrial.po.config.App4GameTrialConfigAppIdAndSecretPo;
import com.ruoyi.app4GameTrial.po.config.App4GameTrialConfigPo;
import com.ruoyi.app4GameTrial.po.quWan.App4TryApiAdClickPo;
import com.ruoyi.app4GameTrial.po.quWan.QuWanTryApiListItemsPo;
import com.ruoyi.app4GameTrial.po.quWan.QuWanTryApiListPo;
import com.ruoyi.app4GameTrial.po.quWan.tryApiAdInfo.App4TryApiAdInfoPo;
import com.ruoyi.app4GameTrial.po.redis.withdrawalRules.App4RedisWithdrawalRulesPo;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialAdTypeService;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialConfigService;
import com.ruoyi.app4GameTrial.service.IApp4Service;
import com.ruoyi.app4GameTrial.service.IApp4WithdrawalRulesService;
import com.ruoyi.app4GameTrial.vio.openInterface.App4MyActionAdListVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiAdClickVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiAdInfoVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiListVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.sign.Md5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;

/**
 * 游戏管理基础配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-13
 */
@Service
public class App4ServiceImpl implements IApp4Service {

    @Autowired
    private IApp4GameTrialAdTypeService app4GameTrialAdTypeService;
    @Autowired
    private IApp4GameTrialConfigService app4GameTrialConfigService;
    @Autowired
    private IApp4WithdrawalRulesService app4WithdrawalRulesService;

    @Override
    public App4GameTrialGetPageMesPo getPageMesByRedis() {
        App4GameTrialGetPageMesPo po = new App4GameTrialGetPageMesPo();
        App4GameTrialConfigPo configPo = this.app4GameTrialConfigService.getByRedis();
        po.setCommission(configPo.getCommission());
        po.setButtonText(configPo.getButtonText());
        po.setServiceWeChat(configPo.getServiceWeChat());
        po.setWithdrawalInstructions(configPo.getWithdrawalInstructions());
        return po;
    }

    @Override
    public List<LabelValuePo> getAdType() {
        return this.app4GameTrialAdTypeService.getByRedis();
    }

    @Override
    public QuWanTryApiListPo tryApiList(App4TryApiListVio vio) {
        App4GameTrialConfigPo app4GameTrialConfigPo = this.app4GameTrialConfigService.getByRedis();
        String ptype = vio.getPtype();
        App4GameTrialConfigAppIdAndSecretPo appIdAndSecretPo = this.getAppIdAndSecretPoByRedis(app4GameTrialConfigPo, ptype);
        String baseUrl = app4GameTrialConfigPo.getTryApiListUrl();
        String appid = appIdAndSecretPo.getAppid();
        String appsecret = appIdAndSecretPo.getAppsecret();
        if (StringUtils.isEmpty(baseUrl) || StringUtils.isEmpty(appid) || StringUtils.isEmpty(appsecret)) {
            throw new RuntimeException("请联系后台配置获取广告列表信息");
        }
        // 用户id
        String userId = UserUtil.appGetLoginIdOrNull();
        String alldevices = vio.getAlldevices();
        StringBuilder sb = new StringBuilder();
        StringBuilder keycode = new StringBuilder();
        sb.append(baseUrl).append("?ptype=").append(ptype).append("&appid=").append(appid);
        String androidosv = vio.getAndroidosv();
        if (!StringUtils.isEmpty(androidosv)) {
            sb.append("&androidosv=").append(androidosv);
        }
        String alldevicesEncode = null;
        try {
            alldevicesEncode = URLEncoder.encode(alldevices, "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException("alldevices转换失败");
        }
        String keycodeMd5 = Md5Utils.hash(keycode.append(appid).append(androidosv).append(ptype).append(userId).append(alldevices).append(appsecret).toString());
        sb.append("&alldevices=").append(alldevicesEncode).append("&appsign=").append(userId).append("&keycode=").append(keycodeMd5);
        if (!StringUtils.isEmpty(vio.getAdtype())) {
            sb.append("&adtype=").append(vio.getAdtype());
        }
        if (!StringUtils.isEmpty(vio.getAdname())) {
            sb.append("&adname=").append(vio.getAdname());
        }
        if (!StringUtils.isEmpty(vio.getPage())) {
            sb.append("&page=").append(vio.getPage());
        }
        if (!StringUtils.isEmpty(vio.getPagesize())) {
            sb.append("&pagesize=").append(vio.getPagesize());
        }
        String res = this.toHttpGet(sb.toString());
        return JSONObject.parseObject(res, QuWanTryApiListPo.class);
    }

    @Override
    public QuWanTryApiListPo myActionAdList(App4MyActionAdListVio vio) {
        App4GameTrialConfigPo app4GameTrialConfigPo = this.app4GameTrialConfigService.getByRedis();
        String ptype = vio.getPtype();
        App4GameTrialConfigAppIdAndSecretPo appIdAndSecretPo = this.getAppIdAndSecretPoByRedis(app4GameTrialConfigPo, ptype);
        String baseUrl = app4GameTrialConfigPo.getMyActionAdListUrl();
        String appid = appIdAndSecretPo.getAppid();
        String appsecret = appIdAndSecretPo.getAppsecret();
        if (StringUtils.isEmpty(baseUrl) || StringUtils.isEmpty(appid) || StringUtils.isEmpty(appsecret)) {
            throw new RuntimeException("请联系后台配置获取广告列表信息");
        }
        // 用户id
        String userId = UserUtil.appGetLoginIdOrNull();
        String alldevices = vio.getAlldevices();
        StringBuilder sb = new StringBuilder();
        StringBuilder keycode = new StringBuilder();
        sb.append(baseUrl).append("?ptype=").append(ptype).append("&appid=").append(appid);
        String androidosv = vio.getAndroidosv();
        if (!StringUtils.isEmpty(androidosv)) {
            sb.append("&androidosv=").append(androidosv);
        }
        String alldevicesEncode = null;
        try {
            alldevicesEncode = URLEncoder.encode(alldevices, "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException("alldevices转换失败");
        }
        String keycodeMd5 = Md5Utils.hash(keycode.append(appid).append(androidosv).append(ptype).append(userId).append(alldevices).append(appsecret).toString());
        sb.append("&alldevices=").append(alldevicesEncode).append("&appsign=").append(userId).append("&keycode=").append(keycodeMd5);
        if (!StringUtils.isEmpty(vio.getOrderby())) {
            sb.append("&orderby=").append(vio.getOrderby());
        }
        if (!StringUtils.isEmpty(vio.getPage())) {
            sb.append("&page=").append(vio.getPage());
        }
        if (!StringUtils.isEmpty(vio.getPagesize())) {
            sb.append("&pagesize=").append(vio.getPagesize());
        }
        String res = this.toHttpGet(sb.toString());
        JSONObject jsonObject = JSONObject.parseObject(res);
        QuWanTryApiListPo po = JSONObject.parseObject(res, QuWanTryApiListPo.class);
        if (!ObjectUtils.isEmpty(jsonObject.get("list"))) {
            po.setItems(jsonObject.getList("list", QuWanTryApiListItemsPo.class));
        }
        return po;
    }

    @Override
    public App4TryApiAdInfoPo tryApiAdInfo(App4TryApiAdInfoVio vio) {
        App4GameTrialConfigPo app4GameTrialConfigPo = this.app4GameTrialConfigService.getByRedis();
        String ptype = vio.getPtype();
        App4GameTrialConfigAppIdAndSecretPo appIdAndSecretPo = this.getAppIdAndSecretPoByRedis(app4GameTrialConfigPo, ptype);
        String baseUrl = app4GameTrialConfigPo.getTryApiAdInfoUrl();
        String appid = appIdAndSecretPo.getAppid();
        String appsecret = appIdAndSecretPo.getAppsecret();
        String adid = vio.getAdid();
        if (StringUtils.isEmpty(adid)) {
            throw new RuntimeException("参数不完整");
        }
        if (StringUtils.isEmpty(baseUrl) || StringUtils.isEmpty(appid) || StringUtils.isEmpty(appsecret)) {
            throw new RuntimeException("请联系后台配置获取广告列表信息");
        }
        String userId = UserUtil.appGetLoginIdOrNull();
        String alldevices = vio.getAlldevices();
        StringBuilder sb = new StringBuilder();
        StringBuilder keycode = new StringBuilder();
        sb.append(baseUrl).append("?ptype=").append(ptype).append("&appid=").append(appid);
        String androidosv = vio.getAndroidosv();
        if (!StringUtils.isEmpty(androidosv)) {
            sb.append("&androidosv=").append(androidosv);
        }
        String alldevicesEncode = null;
        try {
            alldevicesEncode = URLEncoder.encode(alldevices, "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException("alldevices转换失败");
        }
        String keycodeMd5 = Md5Utils.hash(keycode.append(ptype).append(androidosv).append(appid).append(userId).append(adid).append(alldevices).append(appsecret).toString());
        sb.append("&alldevices=").append(alldevicesEncode).append("&appsign=").append(userId).append("&keycode=").append(keycodeMd5).append("&adid=").append(adid);
        String res = this.toHttpGet(sb.toString());
        return JSONObject.parseObject(res, App4TryApiAdInfoPo.class);
    }

    @Override
    public App4TryApiAdClickPo tryApiAdClick(App4TryApiAdClickVio vio) {
        App4GameTrialConfigPo app4GameTrialConfigPo = this.app4GameTrialConfigService.getByRedis();
        String ptype = vio.getPtype();
        App4GameTrialConfigAppIdAndSecretPo appIdAndSecretPo = this.getAppIdAndSecretPoByRedis(app4GameTrialConfigPo, ptype);
        String baseUrl = app4GameTrialConfigPo.getTryApiAdClickUrl();
        String appid = appIdAndSecretPo.getAppid();
        String appsecret = appIdAndSecretPo.getAppsecret();
        String adid = vio.getAdid();
        if (StringUtils.isEmpty(adid)) {
            throw new RuntimeException("参数不完整");
        }
        if (StringUtils.isEmpty(baseUrl) || StringUtils.isEmpty(appid) || StringUtils.isEmpty(appsecret)) {
            throw new RuntimeException("请联系后台配置获取广告列表信息");
        }
        String userId = UserUtil.appGetLoginIdOrNull();
        String alldevices = vio.getAlldevices();
        StringBuilder sb = new StringBuilder();
        StringBuilder keycode = new StringBuilder();
        sb.append(baseUrl).append("?ptype=").append(ptype).append("&appid=").append(appid).append("&action=").append("UserClick");
        String androidosv = vio.getAndroidosv();
        if (!StringUtils.isEmpty(androidosv)) {
            sb.append("&androidosv=").append(androidosv);
        }
        String alldevicesEncode = null;
        try {
            alldevicesEncode = URLEncoder.encode(alldevices, "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException("alldevices转换失败");
        }
        String keycodeMd5 = Md5Utils.hash(keycode.append(ptype).append(androidosv).append(appid).append(userId).append(adid).append(alldevices).append(appsecret).toString());
        sb.append("&alldevices=").append(alldevicesEncode).append("&appsign=").append(userId).append("&keycode=").append(keycodeMd5).append("&adid=").append(adid);
        String res = this.toHttpGet(sb.toString());
        return JSONObject.parseObject(res, App4TryApiAdClickPo.class);
    }

    @Override
    public List<App4RedisWithdrawalRulesPo> getWithdrawalRulesList() {
        return this.app4WithdrawalRulesService.listAllByRedis();
    }

    private String toHttpGet(String getUrl) {
        try {
            URL url = new URL(getUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            // 获取响应状态码
            int responseCode = conn.getResponseCode();
//            System.out.println("Response Code : " + responseCode);

            // 读取响应内容
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            // 打印结果
//            System.out.println(response.toString());
            return response.toString();
        } catch (Exception e) {
            throw new RuntimeException("操作失败:" + e.getMessage());
        }
    }


    public App4GameTrialConfigAppIdAndSecretPo getAppIdAndSecretPoByRedis(App4GameTrialConfigPo byRedis, String ptype) {
        App4GameTrialConfigAppIdAndSecretPo po = new App4GameTrialConfigAppIdAndSecretPo();
        switch (ptype) {
            case AppConst.APP4_GAME_TRIAL_P_TYPE_1:
                // ios
                po.setAppid(byRedis.getIosAppid());
                po.setAppsecret(byRedis.getIosAppsecret());
                break;
            case AppConst.APP4_GAME_TRIAL_P_TYPE_2:
                // android
                po.setAppid(byRedis.getAndroidAppid());
                po.setAppsecret(byRedis.getAndroidAppsecret());
                break;
            default:
                throw new RuntimeException("暂不支持您当前系统");
        }
        return po;
    }

}
