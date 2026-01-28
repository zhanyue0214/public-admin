package com.ruoyi.app4GameTrial.controller.client;


import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app4GameTrial.service.IApp4Service;
import com.ruoyi.app4GameTrial.vio.openInterface.App4MyActionAdListVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiAdClickVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiAdInfoVio;
import com.ruoyi.app4GameTrial.vio.openInterface.App4TryApiListVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 开放接口
 *
 * @author i
 */
@RestController
@RequestMapping("/app4Client/openInterface")
public class App4OpenInterfaceController extends BaseController {
    @Autowired
    private IApp4Service app4Service;

    @GetMapping("/getPageMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取页面配置")
    public AjaxResult getPageMes() {
        return success(this.app4Service.getPageMesByRedis());
    }

    @GetMapping("/getWithdrawalRulesList")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取提现规则列表")
    public AjaxResult getWithdrawalRulesList() {
        return success(this.app4Service.getWithdrawalRulesList());
    }

    @GetMapping("/getAdType")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取广告类型列表")
    public AjaxResult getAdType() {
        return success(this.app4Service.getAdType());
    }

    @GetMapping("/tryApiList")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取广告列表")
    public AjaxResult tryApiList(@Validated App4TryApiListVio vio) {
        return success(this.app4Service.tryApiList(vio));
    }

    @GetMapping("/myActionAdList")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "我参与的广告列表")
    public AjaxResult myActionAdList(@Validated App4MyActionAdListVio vio) {
        return success(this.app4Service.myActionAdList(vio));
    }

    @GetMapping("/tryApiAdInfo")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "广告详情")
    public AjaxResult tryApiAdInfo(@Validated App4TryApiAdInfoVio vio) {
        return success(this.app4Service.tryApiAdInfo(vio));
    }

    @GetMapping("/tryApiAdClick")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "用户点击-下载APP")
    public AjaxResult tryApiAdClick(@Validated App4TryApiAdClickVio vio) {
        return success(this.app4Service.tryApiAdClick(vio));
    }

}
