package com.ruoyi.app.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 回调
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/appClient/callBack")
public class AppClientCallBackController extends BaseController {

    @PostMapping("/alipay")
    @OperationLog(operationType = AppConst.LOG_TYPE_CALL_BACK, operationDesc = "支付宝回调内容")
    public String aliPay() {
        // 未作处理
        return "success";
    }

}
