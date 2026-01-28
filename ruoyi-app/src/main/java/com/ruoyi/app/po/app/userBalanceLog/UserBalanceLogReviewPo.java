package com.ruoyi.app.po.app.userBalanceLog;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserBalanceLogReviewPo {

    private Boolean isSuccess;
    private String errMes;

    public UserBalanceLogReviewPo(Boolean isSuccess) {
        this.isSuccess = isSuccess;
    }

    public UserBalanceLogReviewPo(String errMes) {
        this.isSuccess = false;
        this.errMes = errMes;
    }
}
