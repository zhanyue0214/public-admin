package com.ruoyi.app.po.app.alipay;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AlipayFundTransUniTransferReturnPo {

    private boolean success;

    /**
     * 网关返回码
     */
    private String responseCode;

    /**
     * 业务返回码
     */
    private String responseSubCode;

    /**
     * 业务返回码描述
     */
    private String responseSubMes;

    /**
     * 业务返回json
     */
    private String responseJson;

    /**
     * 标识类型
     */
    private String identityType;

    /**
     * 参与方的标识 ID
     */
    private String identity;

    /**
     * 收款真实姓名
     */
    private String realName;

    public AlipayFundTransUniTransferReturnPo(String errMes) {
        this.success = false;
        this.responseSubMes = errMes;
    }
}
