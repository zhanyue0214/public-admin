package com.ruoyi.app4GameTrial.vio.openInterface;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class App4TryApiAdClickVio {

    // 1 iPhone 2 安卓
    @NotBlank(message = "系统类型不能为空")
    private String ptype;
    // IOS 忽略此参数 安卓操作系统版本号 如:安卓10对应的是参数：androidosv=29 （androidQ即安卓10对应androidosv=29）
    private String androidosv;
    // 渠道id （由闲玩分配）
    private String appid;
    /**
     * 全部设备号 {“idfa”:””, “imei”:””, “imei2”:””, “meid”:””, “oaid”:””, “oaid2”:””}
     * 定义：
     * idfa: IOS 广告标识
     * imei: 安卓默认imei
     * imei2: 安卓双卡第二个imei
     * meid: 安卓手机meid
     * oaid: 安全联盟OAID
     * oaid2: 针对部分荣耀机型安全联盟和三方开源方案返回oaid不一致时，两个都传过来
     * 注意:定义全部使用小写，传参时需要把整个json值encode，签名时不要encode
     */
    private String alldevices;
    // 渠道用户编号(app中 用户ID)每个用户唯一，且不变
    private String appsign;
    // 广告编号
    private String adid;
    /**
     * 默认值 2 （2 ：表示已实现打开相册 scheme唤醒功能）
     */
    private Integer xwversion = 2;


}
