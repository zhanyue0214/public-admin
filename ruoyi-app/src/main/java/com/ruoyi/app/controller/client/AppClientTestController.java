package com.ruoyi.app.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.service.IAppTestService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试接口
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/appClient/test")
public class AppClientTestController extends BaseController {

    @Autowired
    private IAppTestService appTestService;

    @GetMapping("/test1")
    @OperationLog(operationType = AppConst.LOG_TYPE_OTHER, operationDesc = "测试")
    public AjaxResult test1() {
//        this.appTestService.test1();
        return success();
    }


}
