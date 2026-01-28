package com.ruoyi.app2.controller.client;


import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.po.app.userTask.UserTaskGetUserTaskListPo;
import com.ruoyi.app.service.IAppService;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app.vio.app.openInterface.GetAgreementByKeyVio;
import com.ruoyi.app.vio.app.openInterface.GetPageMesVio;
import com.ruoyi.app2.service.IApp2Service;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 开放接口
 *
 * @author i
 */
@RestController
@RequestMapping("/app2Client/openInterface")
public class App2OpenInterfaceController extends BaseController {
    @Autowired
    private IAppService appService;
    @Autowired
    private IApp2Service app2Service;

    @GetMapping("/getPageMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取页面配置")
    public AjaxResult getPageMes(GetPageMesVio vio) {
        return success(this.app2Service.getPageMesByRedis(vio));
    }

    @GetMapping("/getWithdrawalRulesList")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取提现规则列表")
    public AjaxResult getWithdrawalRulesList() {
        return success(this.appService.getWithdrawalRulesList());
    }

    @GetMapping("/getTaskTypeList")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取任务类型列表")
    public AjaxResult getTaskTypeList() {
        return success(this.appService.getTaskTypeList());
    }

    @GetMapping("/getUserTaskList")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取任务列表")
    public TableDataInfo getUserTaskList(@Validated PageParamVio vio) {
        startPage();
        List<UserTaskGetUserTaskListPo> list = this.appService.getUserTaskList(vio);
        return getDataTable(list);
    }

    @GetMapping("/getAgreementByKey")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取协议")
    public AjaxResult getAgreementByKey(@Validated GetAgreementByKeyVio vio) {
        return success(this.appService.getAgreementByKey(vio));
    }

    @GetMapping("/getUserTaskStatusList")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "查询任务状态列表")
    public AjaxResult getUserTaskStatusList() {
        return success(this.appService.getUserTaskStatusList());
    }

    @GetMapping("/getUserTaskFrequencyMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "查询任务重复类型列表")
    public AjaxResult getUserTaskFrequencyMes() {
        return success(this.appService.getUserTaskFrequencyMes());
    }

}
