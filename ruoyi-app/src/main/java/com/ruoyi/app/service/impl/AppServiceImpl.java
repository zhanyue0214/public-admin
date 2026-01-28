package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.po.app.agreement.GetAgreementByKeyPo;
import com.ruoyi.app.po.app.openInterface.GetPageMesApp1Po;
import com.ruoyi.app.po.app.openInterface.GetPageMesApp2Po;
import com.ruoyi.app.po.app.openInterface.GetPageMesPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetAppIndexUserTaskListPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetUserTaskListPo;
import com.ruoyi.app.po.redis.applet.RedisAppAppletPo;
import com.ruoyi.app.po.redis.taskType.RedisTaskTypePo;
import com.ruoyi.app.po.redis.withdrawalRules.RedisWithdrawalRulesPo;
import com.ruoyi.app.service.IAppAgreementService;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.service.IAppCarouselChartService;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.service.IAppService;
import com.ruoyi.app.service.IAppTaskRewardConfigService;
import com.ruoyi.app.service.IAppUserTaskService;
import com.ruoyi.app.service.IAppUserTaskTypeService;
import com.ruoyi.app.service.IAppWithdrawalRulesService;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app.vio.app.openInterface.GetAgreementByKeyVio;
import com.ruoyi.app.vio.app.openInterface.GetPageMesVio;
import com.ruoyi.app2.po.config.App2ConfigIndexPo;
import com.ruoyi.app2.service.IApp2ConfigService;
import com.ruoyi.app2.service.IApp2TextScrollingService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


/**
 * 移动端用户Service业务层处理
 *
 * @author i
 * @date 2024-02-07
 */
@Service
public class AppServiceImpl implements IAppService {

    @Autowired
    private IAppAppletService appAppletService;
    @Autowired
    private IAppCarouselChartService appCarouselChartService;
    @Autowired
    private IAppWithdrawalRulesService appWithdrawalRulesService;
    @Autowired
    private IAppUserTaskService appUserTaskService;
    @Autowired
    private IAppUserTaskTypeService appTaskTypeService;
    @Autowired
    private IAppAgreementService appAgreementService;
    @Autowired
    private IAppConfigService appConfigService;
    @Autowired
    private IAppTaskRewardConfigService appTaskRewardConfigService;
    @Autowired
    private IApp2ConfigService app2ConfigService;
    @Autowired
    private IApp2TextScrollingService app2TextScrollingService;

    @Override
    public GetPageMesPo getPageMesByRedis(GetPageMesVio vio) {
        RedisAppAppletPo appAppletPo = this.appAppletService.getByRedis(vio);
        String modelType = appAppletPo.getModelType();
        if (StringUtils.isEmpty(modelType)) {
            modelType = AppConst.APPLET_MODEL_TYPE_1;
            appAppletPo.setModelType(modelType);
        }
        switch (modelType) {
            case AppConst.APPLET_MODEL_TYPE_2:
                // 财神
                GetPageMesApp2Po po2 = new GetPageMesApp2Po();
                App2ConfigIndexPo app2ConfigIndexPo = this.app2ConfigService.getAppIndexByRedis();
                if (!StringUtils.isEmpty(appAppletPo.getBackImg())) {
                    app2ConfigIndexPo.setBackImg(appAppletPo.getBackImg());
                }
                if (!StringUtils.isEmpty(appAppletPo.getButtonImg())) {
                    app2ConfigIndexPo.setButtonImg(appAppletPo.getButtonImg());
                }
                if (!StringUtils.isEmpty(appAppletPo.getTaskImg())) {
                    app2ConfigIndexPo.setTaskImg(appAppletPo.getTaskImg());
                }
                if (!StringUtils.isEmpty(appAppletPo.getTaskButtonImg())) {
                    app2ConfigIndexPo.setTaskButtonImg(appAppletPo.getTaskButtonImg());
                }
                po2.setModelType(modelType);
                po2.setTextScrollingList(this.app2TextScrollingService.listByRedis());
                po2.setConfigMes(app2ConfigIndexPo);
                po2.setAdMes(appAppletPo.getAdMes());
                return po2;
            default:
                // 其他
//            case AppConst.APPLET_MODEL_TYPE_1:
                GetPageMesApp1Po po1 = new GetPageMesApp1Po();
                po1.setModelType(modelType);
                po1.setConfig(appAppletPo);
                po1.setCarouselChartList(this.appCarouselChartService.listByRedisByAppId(vio.getAppId()));
                po1.setServiceWeChat(this.appConfigService.getServiceWeChatByRedis());
                // 高佣任务奖励金额
                po1.setAd5Commission(this.appTaskRewardConfigService.getCommissionByType(AppConst.AD_TYPE_5));
                return po1;
        }
    }

    @Override
    public List<RedisWithdrawalRulesPo> getWithdrawalRulesList() {
        return this.appWithdrawalRulesService.listAllByRedis();
    }

    @Override
    public List<RedisTaskTypePo> getTaskTypeList() {
        return this.appTaskTypeService.listAllByRedis();
    }

    @Override
    public GetAgreementByKeyPo getAgreementByKey(GetAgreementByKeyVio vio) {
        return this.appAgreementService.getAgreementByKey(vio.getKey());
    }

    @Override
    public List<UserTaskGetUserTaskListPo> getUserTaskList(PageParamVio vio) {
        UserTaskGetAppIndexUserTaskListPo po = new UserTaskGetAppIndexUserTaskListPo();
//        po.setAppid(UserUtil.appGetLoginUser().getAppUser().getAppId());
        List<UserTaskGetUserTaskListPo> pos = this.appUserTaskService.getAppIndexUserTaskList(po);
        if (!CollectionUtils.isEmpty(pos)) {
            String backUrlByRedis = this.appConfigService.getBackUrlByRedis();
            for (UserTaskGetUserTaskListPo userTaskGetUserTaskListPo : pos) {
                if (!StringUtils.isEmpty(userTaskGetUserTaskListPo.getImg())) {
                    userTaskGetUserTaskListPo.setImg(backUrlByRedis + userTaskGetUserTaskListPo.getImg());
                }
            }
        }
        return pos;
    }

    @Override
    public LabelValueMapListPo getUserTaskStatusList() {
        LabelValueMapListPo po = this.appUserTaskService.getStatusList();
        Map<String, String> map = po.getMap();
        List<LabelValuePo> list = po.getList();
        map.remove(AppConst.TASK_STATUS_01);
        for (LabelValuePo labelValuePo : list) {
            if (labelValuePo.getValue().equals(AppConst.TASK_STATUS_01)) {
                list.remove(labelValuePo);
                break;
            }
        }
        return new LabelValueMapListPo(list, map);
    }

    @Override
    public LabelValueMapListPo getUserTaskFrequencyMes() {
        return this.appUserTaskService.getFrequencyMes();
    }

}
