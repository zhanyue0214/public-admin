package com.ruoyi.app.po.app.applet;

import com.ruoyi.app.domain.AppApplet;
import lombok.Data;

import java.util.List;

@Data
public class AppAppletPo extends AppApplet {

    /**
     * 不重复任务开关
     */
    private List<String> ad5NotTaskCategoryList;

}
