package com.ruoyi.app.po.app;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IdNamePo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;
    private String name;

}
