package com.ruoyi.app.po.app.userBalanceLog;

import lombok.Data;

import java.util.List;

@Data
public class UserBalanceLogGetSumBalanceChangePo {

    private List<String> userTbIdList;
    private String type;
    private String status;

}
