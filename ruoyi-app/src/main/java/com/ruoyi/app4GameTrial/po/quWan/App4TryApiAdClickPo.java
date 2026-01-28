package com.ruoyi.app4GameTrial.po.quWan;

import lombok.Data;

@Data
public class App4TryApiAdClickPo {

    /**
     * 状态判断 0：正常 其他错误
     */
    private Integer status;
    /**
     * 应用下载地址
     */
    private String APPUrl;
    /**
     * 下载类型 0:直接下载 1：在客户端外部默认浏览器打开url（下载地址或h5链接 ） 2：H5游戏（可webview打开，需要渠道webview支持对接文档中的方法）
     */
    private String DownType;
    /**
     * 返回消息
     */
    private String msg;

}
