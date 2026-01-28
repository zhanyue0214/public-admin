package com.ruoyi.app.controller.client;


import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.po.app.task.TaskDraftPo;
import com.ruoyi.app.service.IAppUserTaskService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.app.userTask.UserTaskDelVio;
import com.ruoyi.app.vio.app.userTask.UserTaskListByStatusVio;
import com.ruoyi.app.vio.app.userTask.UserTaskRegistrationReviewRejectionVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUpdateSingleMesVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUpdateSortMesVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUploadImgVio;
import com.ruoyi.app.vio.app.userTaskStep.UserTaskSaveTaskStepVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 开放接口
 *
 * @author i
 */
@RestController
@RequestMapping("/appClient/userTask")
public class AppClientUserTaskController extends BaseController {
    @Autowired
    private IAppUserTaskService appUserTaskService;

    @GetMapping("/getByIdOrTaskDraft")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "根据id获取任务或草稿")
    public AjaxResult getByIdOrTaskDraft(GetByIdVio vio) {
        return success(this.appUserTaskService.getByIdOrTaskDraft(vio));
    }

    @PutMapping("/updateSingleMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "修改任务草稿单个字段")
    public AjaxResult updateSingleMes(@RequestBody @Validated UserTaskUpdateSingleMesVio vio) {
        return success(this.appUserTaskService.updateSingleMes(vio));
    }

    @PutMapping("/updateMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "修改任务草稿")
    public AjaxResult updateMes(@RequestBody @Validated TaskDraftPo po) {
        return success(this.appUserTaskService.updateMes(po));
    }

    @PostMapping("/saveTaskStepFile")
    @OperationLog(operationType = AppConst.LOG_TYPE_INSERT, operationDesc = "新增任务步骤(带文件)")
    public AjaxResult saveTaskStepFile(@Validated UserTaskSaveTaskStepVio vio) {
        return success(this.appUserTaskService.saveTaskStep(vio));
    }

    @PostMapping("/saveTaskStepText")
    @OperationLog(operationType = AppConst.LOG_TYPE_INSERT, operationDesc = "新增任务步骤（不带文件）")
    public AjaxResult saveTaskStepText(@RequestBody @Validated UserTaskSaveTaskStepVio vio) {
        return success(this.appUserTaskService.saveTaskStep(vio));
    }

    @PostMapping("/uploadImg")
    @OperationLog(operationType = AppConst.LOG_TYPE_INSERT, operationDesc = "上传任务图标")
    public AjaxResult uploadImg(@Validated UserTaskUploadImgVio vio) {
        return success(this.appUserTaskService.uploadImg(vio));
    }

    @PutMapping("/updateTaskStepSort")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "任务步骤修改排序")
    public AjaxResult updateTaskStepSort(@RequestBody @Validated UserTaskUpdateSortMesVio vio) {
        return success(this.appUserTaskService.updateTaskStepSort(vio));
    }

    @DeleteMapping("/delTaskStep")
    @OperationLog(operationType = AppConst.LOG_TYPE_DEL, operationDesc = "删除任务步骤")
    public AjaxResult delTaskStep(@Validated UserTaskDelVio vio) {
        return success(this.appUserTaskService.delTaskStep(vio));
    }

    @PutMapping("/taskRelease")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "发布任务")
    public AjaxResult taskRelease(@RequestBody @Validated TaskDraftPo po) {
        return success(this.appUserTaskService.taskRelease(po));
    }

    @GetMapping("/listByStatus")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "根据状态查询任务")
    public AjaxResult listByStatus(@Validated UserTaskListByStatusVio vio) {
        return success(this.appUserTaskService.listByStatus(vio));
    }

    @PutMapping("/takeDown")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "任务下架")
    public AjaxResult takeDown(@RequestBody @Validated GetByIdVio vio) {
        return success(this.appUserTaskService.takeDown(vio));
    }

    @PutMapping("/taskPause")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "任务暂停")
    public AjaxResult taskPause(@RequestBody @Validated GetByIdVio vio) {
        return success(this.appUserTaskService.taskPause(vio));
    }

    @PutMapping("/taskRecover")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "任务暂停恢复")
    public AjaxResult taskRecover(@RequestBody @Validated GetByIdVio vio) {
        return success(this.appUserTaskService.taskRecover(vio));
    }

    @PutMapping("/registration")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "报名")
    public AjaxResult registration(@RequestBody @Validated GetByIdVio vio) {
        return success(this.appUserTaskService.registration(vio));
    }

    @GetMapping("/getTaskDetailById")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "查看任务详情")
    public AjaxResult getTaskDetailById(@Validated GetByIdVio vio) {
        return success(this.appUserTaskService.getTaskDetailById(vio));
    }

    @GetMapping("/getUserTaskReview")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "查看用户提交的审核")
    public AjaxResult getUserTaskReview(@Validated GetByIdVio vio) {
        return success(this.appUserTaskService.getUserTaskReview(vio));
    }

    @PutMapping("/registrationReviewApprove")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "任务审核通过")
    public AjaxResult registrationReviewApprove(@RequestBody @Validated GetByIdVio vio) {
        return success(this.appUserTaskService.registrationReviewApprove(vio));
    }

    @PostMapping("/registrationReviewRejectionText")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "任务审核驳回")
    public AjaxResult registrationReviewRejectionText(@RequestBody @Validated UserTaskRegistrationReviewRejectionVio vio) {
        return success(this.appUserTaskService.registrationReviewRejection(vio));
    }

    @PostMapping("/registrationReviewRejectionFile")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "任务审核驳回")
    public AjaxResult registrationReviewRejectionFile(@Validated UserTaskRegistrationReviewRejectionVio vio) {
        return success(this.appUserTaskService.registrationReviewRejection(vio));
    }

    @GetMapping("/obtainTheNumberOfPendingAudits")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取待审核数量")
    public AjaxResult obtainTheNumberOfPendingAudits() {
        return success(this.appUserTaskService.obtainTheNumberOfPendingAudits());
    }


}
