package com.ruoyi.app4GameTrial.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app4GameTrial.service.IApp4LoginService;
import com.ruoyi.app4GameTrial.vio.login.App4CacheLoginVio;
import com.ruoyi.app4GameTrial.vio.login.App4LoginVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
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
@RequestMapping("/app4Client/login")
public class App4ClientLoginController extends BaseController {

    @Autowired
    private IApp4LoginService loginService;

    @PostMapping("/login")
    @OperationLog(operationType = AppConst.LOG_TYPE_LOGIN, operationDesc = "登录")
    public AjaxResult aliPay(@RequestBody @Validated App4LoginVio vio) {
        return AjaxResult.success(this.loginService.login(vio));
    }

    @PostMapping("/cacheLogin")
    @OperationLog(operationType = AppConst.LOG_TYPE_LOGIN, operationDesc = "缓存登录")
    public AjaxResult cacheLogin(@RequestBody @Validated App4CacheLoginVio vio) {
        return AjaxResult.success(this.loginService.cacheLogin(vio));
    }

    @PostMapping("/register")
    @OperationLog(operationType = AppConst.LOG_TYPE_LOGIN, operationDesc = "注册")
    public AjaxResult register(@RequestBody @Validated App4LoginVio vio) {
        return AjaxResult.success(this.loginService.register(vio));
    }

}
