package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUserTaskRegistrationMes;

import java.util.List;

/**
 * 高佣任务用户提交内容Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-10
 */
public interface AppUserTaskRegistrationMesMapper extends BaseMapper<AppUserTaskRegistrationMes> {

    /**
     * 查询高佣任务用户提交内容列表
     *
     * @param appUserTaskRegistrationMes 高佣任务用户提交内容
     * @return 高佣任务用户提交内容集合
     */
    public List<AppUserTaskRegistrationMes> selectAppUserTaskRegistrationMesList(AppUserTaskRegistrationMes appUserTaskRegistrationMes);

}
