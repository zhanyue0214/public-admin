package com.ruoyi.app.controller.client;


import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListByStatusPo;
import com.ruoyi.app.service.IAppUserTaskRegistrationService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.app.userTaskRegistration.UserTaskRegistrationListByStatusVio;
import com.ruoyi.app.vio.app.userTaskRegistrationMes.AppUserTaskRegistrationMesUploadVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 开放接口
 *
 * @author i
 */
@RestController
@RequestMapping("/appClient/userTaskRegistration")
public class AppClientUserTaskRegistrationController extends BaseController {
    @Autowired
    private IAppUserTaskRegistrationService appUserTaskRegistrationService;

    @GetMapping("/listByStatus")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "根据状态查询已接任务")
    public TableDataInfo listByStatus(@Validated UserTaskRegistrationListByStatusVio vio) {
        startPage();
        List<UserTaskRegistrationListByStatusPo> list = this.appUserTaskRegistrationService.listByStatus(vio);
        return getDataTable(list);
    }

    @PutMapping("/giveUp")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "放弃任务")
    public AjaxResult giveUp(@RequestBody @Validated GetByIdVio vio) {
        return success(this.appUserTaskRegistrationService.giveUp(vio));
    }

    @PostMapping("/userTaskRegistrationUploadFile")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "用户提交任务步骤内容（带文件）")
    public AjaxResult userTaskRegistrationUploadFile(@Validated AppUserTaskRegistrationMesUploadVio vio) {
        return success(this.appUserTaskRegistrationService.userTaskRegistrationUpload(vio));
    }

    @PostMapping("/userTaskRegistrationUploadText")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "用户提交任务步骤内容（不带文件）")
    public AjaxResult userTaskRegistrationUploadText(@RequestBody @Validated AppUserTaskRegistrationMesUploadVio vio) {
        return success(this.appUserTaskRegistrationService.userTaskRegistrationUpload(vio));
    }

    @PostMapping("/userTaskRegistrationSubmit")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "用户提交任务步骤内容后提交验证")
    public AjaxResult userTaskRegistrationSubmit(@RequestBody @Validated GetByIdVio vio) {
        return success(this.appUserTaskRegistrationService.userTaskRegistrationSubmit(vio));
    }

    @GetMapping("/getAuditResults")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "查询审核结果")
    public AjaxResult getAuditResults(@Validated GetByIdVio vio) {
        return success(this.appUserTaskRegistrationService.getAuditResults(vio));
    }


}
