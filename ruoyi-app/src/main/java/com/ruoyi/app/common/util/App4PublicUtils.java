package com.ruoyi.app.common.util;

import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.common.app.AppConst;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description 公共方法
 * @Author i
 * @Date 2024/6/20 20:10
 */
public class App4PublicUtils {

    /**
     * 获取用户余额变更类型
     */
    public static LabelValueMapListPo getUpdateUserAmountTypeMes() {
        List<LabelValuePo> pos = new ArrayList<>();
        pos.add(new LabelValuePo(AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_1_TEXT, AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_1));
        pos.add(new LabelValuePo(AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_2_TEXT, AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_2));
        pos.add(new LabelValuePo(AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_3_TEXT, AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_3));
        Map<String, String> map = new HashMap<>();
        for (LabelValuePo po : pos) {
            map.put(po.getValue(), po.getLabel());
        }
        return new LabelValueMapListPo(pos, map);
    }

}