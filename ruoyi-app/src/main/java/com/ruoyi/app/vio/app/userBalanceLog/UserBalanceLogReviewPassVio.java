package com.ruoyi.app.vio.app.userBalanceLog;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class UserBalanceLogReviewPassVio {

    @NotNull(message = "id不能为空")
    private Long id;

    @NotBlank(message = "驳回理由不能为空")
    private String reasonForRejection;

}
