package com.ruoyi.app.controller.client;


import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.service.ITaskService;
import com.ruoyi.app.vio.app.task.CheckAdTaskVio;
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
@RequestMapping("/appClient/task")
public class AppClientTaskController extends BaseController {
    @Autowired
    private ITaskService taskService;


    @GetMapping("/checkAdTask")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "任务广告完成状态查询接口")
    public AjaxResult checkAdTask(@Validated CheckAdTaskVio vio) {
        return success(this.taskService.checkAdTask(vio));
    }

}
