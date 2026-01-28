package com.ruoyi.app.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.po.app.user.UserUpdateAvatarVio;
import com.ruoyi.app.po.app.user.UserUpdateNameVio;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestVio;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.vio.app.user.UserRelPhoneNumberVio;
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
@RequestMapping("/appClient/user")
public class AppClientUserController extends BaseController {

    @Autowired
    private IAppUserService appUserService;

    @PostMapping("/withdrawalRequest")
    @OperationLog(operationType = AppConst.LOG_TYPE_MONEY, operationDesc = "分销小程序提现申请")
    public AjaxResult withdrawalRequest(@RequestBody @Validated UserWithdrawalRequestVio vio) {
        return AjaxResult.success(this.appUserService.withdrawalRequest(vio));
    }

    @PostMapping("/withdrawalRequest2")
    @OperationLog(operationType = AppConst.LOG_TYPE_MONEY, operationDesc = "财神小程序提现申请")
    public AjaxResult withdrawalRequest2(@RequestBody @Validated UserWithdrawalRequestVio vio) {
        return AjaxResult.success(this.appUserService.withdrawalRequest2(vio));
    }

    @PostMapping("/updateAvatar")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "修改头像")
    public AjaxResult updateAvatar(@Validated UserUpdateAvatarVio vio) {
        return AjaxResult.success(this.appUserService.updateAvatar(vio));
    }

    @PostMapping("/updateName")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "修改昵称")
    public AjaxResult updateName(@RequestBody @Validated UserUpdateNameVio vio) {
        return AjaxResult.success(this.appUserService.updateName(vio));
    }

    @GetMapping("/getAlipayLoginIdMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取支付宝登录号信息")
    public AjaxResult getAlipayLoginIdMes() {
        return AjaxResult.success(this.appUserService.getAlipayLoginIdMes());
    }

    @GetMapping("/getBalance")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取用户余额")
    public AjaxResult getBalance() {
        return AjaxResult.success(this.appUserService.getBalance());
    }

    @PostMapping("/relPhoneNumber")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "关联手机号")
    public AjaxResult relPhoneNumber(@RequestBody @Validated UserRelPhoneNumberVio vio) {
        return AjaxResult.success(this.appUserService.relPhoneNumber(vio));
    }

    @GetMapping("/app2InitUserMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "财神小程序更新用户信息")
    public AjaxResult app2InitUserMes() {
        return AjaxResult.success(this.appUserService.app2InitUserMes());
    }

}
