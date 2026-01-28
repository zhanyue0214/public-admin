package com.ruoyi.app.po.app.userBalanceLog;

import com.ruoyi.app.domain.AppUserBalanceLog;
import lombok.Data;

@Data
public class UserBalanceLogListPo extends AppUserBalanceLog {

    // 今日完成游戏次数
    private Long todayGameTaskCount;
    // 提现次数
    private Long withdrawCount;

}
