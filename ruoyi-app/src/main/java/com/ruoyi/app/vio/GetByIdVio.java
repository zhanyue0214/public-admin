package com.ruoyi.app.vio;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author cjx
 * @Date 2024/6/24 16:49
 */
@Data
public class GetByIdVio {

    @NotNull(message = "id不能为空")
    private Long id;

}
