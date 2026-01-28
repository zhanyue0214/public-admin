package com.ruoyi.app4GameTrial.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app4GameTrial.service.IApp4UserRealNameService;
import com.ruoyi.app4GameTrial.vio.userRealName.App4UserRealNameUpdateVio;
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
@RequestMapping("/app4Client/userRealName")
public class App4ClientUserRealNameController extends BaseController {

    @Autowired
    private IApp4UserRealNameService app4UserRealNameService;

    @GetMapping("/getRealName")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "查看用户实名信息")
    public AjaxResult getRealName() {
        return AjaxResult.success(this.app4UserRealNameService.getRealName());
    }

    @PostMapping("/saveRealName")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "修改用户实名信息")
    public AjaxResult saveRealName(@RequestBody @Validated App4UserRealNameUpdateVio vio) {
        return AjaxResult.success(this.app4UserRealNameService.saveRealName(vio));
    }

}
