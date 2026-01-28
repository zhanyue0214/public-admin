package com.ruoyi.app.vio;

import com.ruoyi.common.app.AppConst;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageParamVio {

    private Integer pageNum = AppConst.DEFAULT_PAGE_NUM;
    private Integer pageSize = AppConst.DEFAULT_PAGE_SIZE;
    // 搜索内容
    private String mes;

}
