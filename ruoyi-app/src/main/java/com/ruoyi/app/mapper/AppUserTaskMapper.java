package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUserTask;
import com.ruoyi.app.po.app.userTask.UserTaskGetAppIndexUserTaskListPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetUserTaskListPo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 高佣任务Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-04
 */
public interface AppUserTaskMapper extends BaseMapper<AppUserTask> {

    /**
     * 查询高佣任务列表
     *
     * @param appUserTask 高佣任务
     * @return 高佣任务集合
     */
    public List<AppUserTask> selectAppUserTaskList(AppUserTask appUserTask);

    /**
     * 获取用户端首页展示的任务列表
     *
     * @return 任务列表
     */
    List<UserTaskGetUserTaskListPo> getAppIndexUserTaskList(UserTaskGetAppIndexUserTaskListPo po);

    /**
     * 获取用户端待审核的任务数量
     *
     * @return 数量
     */
    long obtainTheNumberOfPendingAudits(@Param("userTbId") String userTbId);
}
