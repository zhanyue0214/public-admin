package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUserTaskRegistration;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetNotNullListPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetNotNullListReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListByStatusPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListCountByTaskIdsXmlReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListReviewByTaskIdPo;
import com.ruoyi.app.vio.app.userTaskRegistration.UserTaskRegistrationListByStatusVio;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 高佣任务报名Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-08
 */
public interface AppUserTaskRegistrationMapper extends BaseMapper<AppUserTaskRegistration> {

    /**
     * 查询高佣任务报名列表
     *
     * @param appUserTaskRegistration 高佣任务报名
     * @return 高佣任务报名集合
     */
    public List<AppUserTaskRegistration> selectAppUserTaskRegistrationList(AppUserTaskRegistration appUserTaskRegistration);

    /**
     * 分页查询
     *
     * @param vio 查询条件
     * @return 数据
     */
    List<UserTaskRegistrationListByStatusPo> listByStatus(UserTaskRegistrationListByStatusVio vio);

    /**
     * 获取不能为空的步骤列表
     *
     * @param vio 查询条件
     * @return 必填但没有传值的列表
     */
    List<UserTaskRegistrationGetNotNullListReturnPo> getNotNullList(UserTaskRegistrationGetNotNullListPo vio);

    /**
     * @param taskIds
     */
    List<UserTaskRegistrationListCountByTaskIdsXmlReturnPo> listCountByTaskIds(@Param("taskIds") List<Long> taskIds);

    /**
     * 获取指定id或指定任务待审核的列表
     *
     * @param id     指定报名信息（不管状态）
     * @param taskId 任务id（只返回待审核）
     * @return 报名表信息
     */
    List<UserTaskRegistrationListReviewByTaskIdPo> listReviewByIdOrTaskId(@Param("id") Long id, @Param("taskId") Long taskId);
}
