package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUserTaskStep;
import com.ruoyi.app.po.app.task.UserTaskStepPo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 高佣任务步骤Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-04
 */
public interface AppUserTaskStepMapper extends BaseMapper<AppUserTaskStep> {

    /**
     * 查询高佣任务步骤列表
     *
     * @param appUserTaskStep 高佣任务步骤
     * @return 高佣任务步骤集合
     */
    public List<AppUserTaskStep> selectAppUserTaskStepList(AppUserTaskStep appUserTaskStep);

    List<UserTaskStepPo> listByTaskId(@Param("taskId") Long taskId,@Param("userTbId") String userTbId,@Param("registrationId") Long registrationId);
}
