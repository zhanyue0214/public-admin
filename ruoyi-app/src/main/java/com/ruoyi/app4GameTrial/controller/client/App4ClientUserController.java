package com.ruoyi.app4GameTrial.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestVio;
import com.ruoyi.app4GameTrial.service.IApp4UserService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app4Client/user")
public class App4ClientUserController extends BaseController {

    @Autowired
    private IApp4UserService app4UserService;


    @PostMapping("/withdrawalRequest")
    @OperationLog(operationType = AppConst.LOG_TYPE_MONEY, operationDesc = "游戏app序提现申请")
    public AjaxResult withdrawalRequest(@RequestBody @Validated UserWithdrawalRequestVio vio) {
        return AjaxResult.success(this.app4UserService.withdrawalRequest(vio));
    }

    @GetMapping("/getBalance")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取用户余额")
    public AjaxResult getBalance() {
        return AjaxResult.success(this.app4UserService.getBalance());
    }

}
