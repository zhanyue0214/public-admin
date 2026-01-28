package com.ruoyi.h5Jump.controller.client;


import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.h5Jump.service.IApp3Service;
import com.ruoyi.h5Jump.vio.openInterface.App3GetPageMesVio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 开放接口
 *
 * @author i
 */
@RestController
@RequestMapping("/app3Client/openInterface")
public class App3OpenInterfaceController extends BaseController {

    @Autowired
    private IApp3Service app3Service;

    @GetMapping("/getPageMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "h5落地页获取页面配置")
    public AjaxResult getPageMes(@Validated App3GetPageMesVio vio) {
        return success(this.app3Service.getPageMesByRedis(vio));
    }

    @PostMapping("/submit")
    @OperationLog(operationType = AppConst.LOG_TYPE_INSERT, operationDesc = "h5落地页表单提交")
    public AjaxResult submit(@Validated @RequestBody JSONObject jsonObject) {
        return success(this.app3Service.submit(jsonObject));
    }

}
