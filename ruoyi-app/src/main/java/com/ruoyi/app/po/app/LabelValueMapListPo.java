package com.ruoyi.app.po.app;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LabelValueMapListPo {

    private List<LabelValuePo> list;
    private Map<String, String> map;

}
