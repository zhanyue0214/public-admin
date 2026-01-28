package com.ruoyi.app4GameTrial.po.quWan.tryApiAdInfo;

import lombok.Data;

@Data
public class App4TryApiAdInfoAdInfoButInfoPo {

    /**
     * 按钮名称 （需支持html）
     */
    private String butName;
    /**
     * 是否允许存在本地APP 0:否（如果存在 提示：请先卸载本地APP） 1：是
     */
    private Integer isLocalAPP;
    /**
     * 是否显示按钮 0:否【APP不做任何判断】 1：是
     */
    private Integer showBut;

}
