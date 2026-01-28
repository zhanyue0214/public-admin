package com.ruoyi.app.vio.userBalanceLog;

import com.ruoyi.app.domain.AppUserBalanceLog;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class UserBalanceLogListVio extends AppUserBalanceLog {

    private List<Date> createTimeList;
    // 下面由后台自动生成
    private Date createTimeStart;
    private Date createTimeEnd;

}
