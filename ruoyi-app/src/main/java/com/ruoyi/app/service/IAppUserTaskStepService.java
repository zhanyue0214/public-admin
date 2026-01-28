package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserTaskStep;
import com.ruoyi.app.po.app.task.UserTaskStepPo;
import com.ruoyi.app.vio.app.userTask.UserTaskDelVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUpdateSortMesVio;
import com.ruoyi.app.vio.app.userTaskStep.UserTaskSaveTaskStepVio;

import java.util.List;

/**
 * 高佣任务步骤Service接口
 *
 * @author ruoyi
 * @date 2025-10-04
 */
public interface IAppUserTaskStepService extends IService<AppUserTaskStep> {
    /**
     * 查询高佣任务步骤
     *
     * @param id 高佣任务步骤主键
     * @return 高佣任务步骤
     */
    public AppUserTaskStep selectAppUserTaskStepById(Long id);

    /**
     * 查询高佣任务步骤列表
     *
     * @param appUserTaskStep 高佣任务步骤
     * @return 高佣任务步骤集合
     */
    public List<AppUserTaskStep> selectAppUserTaskStepList(AppUserTaskStep appUserTaskStep);

    /**
     * 新增高佣任务步骤
     *
     * @param appUserTaskStep 高佣任务步骤
     * @return 结果
     */
    public boolean insertAppUserTaskStep(AppUserTaskStep appUserTaskStep);

    /**
     * 修改高佣任务步骤
     *
     * @param appUserTaskStep 高佣任务步骤
     * @return 结果
     */
    public boolean updateAppUserTaskStep(AppUserTaskStep appUserTaskStep);

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务步骤主键
     * @return 高佣任务步骤
     */
    public AppUserTaskStep getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的高佣任务步骤主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 获取任务步骤
     *
     * @param taskId 任务id
     * @return 步骤列表
     */
    List<UserTaskStepPo> listByTaskId(Long taskId);

    /**
     * 获取任务步骤并填充用户报名提交内容
     *
     * @param taskId         任务id
     * @param userTbId       用户表id
     * @param registrationId 报名id
     * @return 步骤列表
     */
    List<UserTaskStepPo> listByTaskId(Long taskId, String userTbId, Long registrationId);

    List<AppUserTaskStep> listTbByTaskId(Long taskId);

    /**
     * 新增任务步骤
     *
     * @param vio 新增内容
     * @return 新增的表id
     */
    List<UserTaskStepPo> saveTaskStep(UserTaskSaveTaskStepVio vio);

    /**
     * 任务步骤修改排序
     *
     * @param vio
     * @return
     */
    List<UserTaskStepPo> updateTaskStepSort(UserTaskUpdateSortMesVio vio);

    /**
     * 删除任务步骤
     *
     * @param vio 删除的步骤id
     * @return 最新的步骤列表
     */
    List<UserTaskStepPo> delTaskStep(UserTaskDelVio vio);

    /**
     * 任务发布前校验，未通过则抛出异常
     *
     * @param taskId 任务id
     */
    void taskReleaseCheck(Long taskId);
}
