package com.ruoyi.app.vio.applet;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class AppLetAddVio {

    /**
     * appId
     */
    @NotBlank(message = "appId不能为空")
    private String appId;

    @NotBlank(message = "加密方式不能为空")
    private String encryption;

    /**
     * 名称
     */
    @NotBlank(message = "名称不能为空")
    private String name;

    /**
     * 支付宝公钥
     */
    private String alipayPublicKey;

    /**
     * 应用私钥
     */
    private String privateKey;

    /**
     * 应用公钥
     */
    private String publicKey;

    /**
     * 证书
     */
    private MultipartFile appCertPathFile;
    private MultipartFile alipayCertPathFile;
    private MultipartFile alipayRootCertPathFile;

    /**
     * 小程序内容模板
     */
    @NotBlank(message = "小程序内容模板不能为空")
    private String modelType;

    /**
     * aes密钥
     */
    private String aes;

    /**
     * 图文广告
     */
    private String ad1SpaceCode;

    /**
     * 广告开关
     */
    private String ad1Status;

    /**
     * 信息流广告
     */
    private String ad2SpaceCode;

    /**
     * 广告开关
     */
    private String ad2Status;

    /**
     * 全屏广告
     */
    private String ad3SpaceCode;

    /**
     * 广告开关
     */
    private String ad3Status;

    /**
     * 激励广告
     */
    private String ad4SpaceCode;

    /**
     * 广告开关
     */
    private String ad4Status;

    /**
     * 任务广告
     */
    private String ad5SpaceCode;

    /**
     * 广告开关
     */
    private String ad5Status;

    /**
     * 广告任务不展示的taskCategory
     */
    private List<String> ad5NotTaskCategoryList;

    /**
     * 插屏广告
     */
    private String ad6SpaceCode;

    /**
     * 广告开关
     */
    private String ad6Status;

    /**
     * 不重复任务开关
     */
    private String doNotRepeatTasksStatus;

    /**
     * 个性化开关
     */
    private String personalizationStatus;
    /**
     * 背景图片
     */
    private MultipartFile backImgFile;
    /**
     * 按钮图片
     */
    private MultipartFile buttonImgFile;
    /**
     * 任务背景
     */
    private MultipartFile taskImgFile;
    /**
     * 任务按钮图片
     */
    private MultipartFile taskButtonImgFile;
    /**
     * 指定打款小程序表id
     */
    private Long designatedPayment;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     */
    @NotBlank(message = "状态不能为空")
    private String status;

}
