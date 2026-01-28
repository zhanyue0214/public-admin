package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUserTaskType;

import java.util.List;

/**
 * 任务类型Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-01
 */
public interface AppTaskTypeMapper extends BaseMapper<AppUserTaskType> {

    /**
     * 查询任务类型列表
     *
     * @param appTaskType 任务类型
     * @return 任务类型集合
     */
    public List<AppUserTaskType> selectAppTaskTypeList(AppUserTaskType appTaskType);

}
