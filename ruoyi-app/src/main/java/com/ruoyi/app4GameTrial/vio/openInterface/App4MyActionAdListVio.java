package com.ruoyi.app4GameTrial.vio.openInterface;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class App4MyActionAdListVio {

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
    // 加密校验 MD5(appid+androidosv+ptype+appsign+alldevices+appsecret)
    private String keycode;
    /**
     * 广告类型 （不参与签名）0：全部，-99:推荐，-98：简单广告，-97:有福利活动，1：益智 2：应用（已弃用）3：手游 6：捕鱼 7：免安装
     */
    private String adtype;
    // 排序 0：默认 1 根据用户参与的广告最后领取时间降序 2 根据广告即将到期时间升序
    private String orderby;
    // 查询页，默认1（不参与签名）
    private String page;
    // 页大小，默认200（不参与签名）
    private String pagesize;


}
