package com.ruoyi.app4GameTrial.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app4GameTrial.po.callBack.XianWanCallBackPo;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialCallBackService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 回调
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/app4Client/callBack")
public class App4ClientCallBackController extends BaseController {

    @Autowired
    private IApp4GameTrialCallBackService app4GameTrialCallBackService;

    @GetMapping("/xianWan")
    @OperationLog(operationType = AppConst.LOG_TYPE_CALL_BACK, operationDesc = "闲玩回调内容")
    public XianWanCallBackPo xianWan(@RequestParam Map<String, Object> params) {
        return this.app4GameTrialCallBackService.callBack(params);
    }

}
