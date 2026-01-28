package com.ruoyi.app4GameTrial.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app4GameTrial.service.IApp4UserBalanceLogService;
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
@RequestMapping("/app4Client/userBalanceLog")
public class App4ClientUserBalanceLogController extends BaseController {

    @Autowired
    private IApp4UserBalanceLogService app4UserBalanceLogService;

    @GetMapping("/pageSelect")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "用户查看余额明细")
    public AjaxResult pageSelect(@Validated PageParamVio vio) {
        return success(this.app4UserBalanceLogService.pageSelect(vio));
    }

}
