package com.ruoyi.app4GameTrial.controller.client;


import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app4GameTrial.service.IApp4TestService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试接口
 *
 * @author i
 */
@RestController
@RequestMapping("/app4Client/test")
public class App4TestController extends BaseController {
    @Autowired
    private IApp4TestService app4TestService;

    @GetMapping("/test1")
    public AjaxResult test1(GetByIdVio vio) {
        return success(this.app4TestService.test1(vio));
    }

}
