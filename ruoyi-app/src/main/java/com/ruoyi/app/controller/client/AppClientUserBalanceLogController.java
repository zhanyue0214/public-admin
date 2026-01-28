package com.ruoyi.app.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.service.IAppUserBalanceLogService;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 余额变更记录
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/appClient/userBalanceLog")
public class AppClientUserBalanceLogController extends BaseController {

    @Autowired
    private IAppUserBalanceLogService appUserBalanceLogService;

    @GetMapping("/pageSelect")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "用户查看余额明细")
    public AjaxResult pageSelect(@Validated PageParamVio vio) {
        return success(this.appUserBalanceLogService.pageSelect(vio));
    }

    @GetMapping("/getTodayCompleteGameTasks")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "用户查看今日完成游戏任务数")
    public AjaxResult getTodayCompleteGameTasks() {
        return success(this.appUserBalanceLogService.getTodayCompleteGameTasks());
    }

}
