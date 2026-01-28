package com.ruoyi.app.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.service.IAppLoginService;
import com.ruoyi.app.vio.app.login.LoginTestVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.framework.vio.login.AppByCodeVio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录验证
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/appClient/login")
public class AppClientLoginController extends BaseController {

    @Autowired
    private IAppLoginService appLoginService;

    @PostMapping("/aliPay")
    @OperationLog(operationType = AppConst.LOG_TYPE_LOGIN, operationDesc = "支付宝登录")
    public AjaxResult aliPay(@RequestBody @Validated AppByCodeVio vio) {
        return AjaxResult.success(this.appLoginService.aliPay(vio));
    }

    @PostMapping("/aliPayTest")
    @OperationLog(operationType = AppConst.LOG_TYPE_LOGIN, operationDesc = "支付宝登录-测试环境")
    public AjaxResult aliPayTest(@RequestBody @Validated LoginTestVio vio) {
        return AjaxResult.success(this.appLoginService.aliPayTest(vio));
    }

}
