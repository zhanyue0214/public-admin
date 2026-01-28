package com.ruoyi.app4GameTrial.po.callBack;

import lombok.Data;

@Data
public class XianWanCallBackPo {

    /**
     * 1：接受成功 ； 其他接受失败
     */
    private Integer success;

    /**
     * 描述信息
     */
    private String message;

}
