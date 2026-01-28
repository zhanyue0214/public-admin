package com.ruoyi.app.controller.client;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.service.IAppUserRealNameService;
import com.ruoyi.app.vio.app.userRealName.AppUserRealNameUpdateVio;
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
@RequestMapping("/appClient/userRealName")
public class AppClientUserRealNameController extends BaseController {

    @Autowired
    private IAppUserRealNameService appUserRealNameService;

    @GetMapping("/getRealName")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "查看用户实名信息")
    public AjaxResult getRealName() {
        return AjaxResult.success(this.appUserRealNameService.getRealName());
    }

    @PostMapping("/saveRealName")
    @OperationLog(operationType = AppConst.LOG_TYPE_UPDATE, operationDesc = "修改用户实名信息")
    public AjaxResult saveRealName(@RequestBody @Validated AppUserRealNameUpdateVio vio) {
        return AjaxResult.success(this.appUserRealNameService.saveRealName(vio));
    }

}
