package com.ruoyi.app.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserTask;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.task.TaskDraftPo;
import com.ruoyi.app.po.app.task.TaskDraftSeePo;
import com.ruoyi.app.po.app.task.UserTaskDetailPo;
import com.ruoyi.app.po.app.task.UserTaskStepPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetAppIndexUserTaskListPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetUserTaskListPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListReviewByTaskIdPo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userTask.UserTaskDelVio;
import com.ruoyi.app.vio.app.userTask.UserTaskListByStatusVio;
import com.ruoyi.app.vio.app.userTask.UserTaskRegistrationReviewRejectionVio;
import com.ruoyi.app.vio.app.userTask.UserTaskReviewVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUpdateSingleMesVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUpdateSortMesVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUploadImgVio;
import com.ruoyi.app.vio.app.userTaskStep.UserTaskSaveTaskStepVio;

import java.util.List;

/**
 * 高佣任务Service接口
 *
 * @author ruoyi
 * @date 2025-10-04
 */
public interface IAppUserTaskService extends IService<AppUserTask> {
    /**
     * 查询高佣任务
     *
     * @param id 高佣任务主键
     * @return 高佣任务
     */
    public AppUserTask selectAppUserTaskById(Long id);

    /**
     * 查询高佣任务列表
     *
     * @param appUserTask 高佣任务
     * @return 高佣任务集合
     */
    public List<AppUserTask> selectAppUserTaskList(AppUserTask appUserTask);

    /**
     * 新增高佣任务
     *
     * @param appUserTask 高佣任务
     * @return 结果
     */
    public boolean insertAppUserTask(AppUserTask appUserTask);

    /**
     * 修改高佣任务
     *
     * @param appUserTask 高佣任务
     * @return 结果
     */
    public boolean updateAppUserTask(AppUserTask appUserTask);

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务主键
     * @return 高佣任务
     */
    public AppUserTask getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的高佣任务主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 修改状态
     *
     * @param vio 修改内容
     * @return 结果
     */
    boolean updateStatus(UpdateStatusVio vio);

    /**
     * 获取任务草稿
     *
     * @return 草稿内容
     */
    TaskDraftSeePo getByIdOrTaskDraft(GetByIdVio vio);

    /**
     * 修改任务草稿单个字段
     *
     * @param vio 修改内容
     * @return 修改结果
     */
    Boolean updateSingleMes(UserTaskUpdateSingleMesVio vio);

    /**
     * 修改任务草稿
     *
     * @param po 修改内容
     * @return 结果
     */
    Boolean updateMes(TaskDraftPo po);

    /**
     * 查看任务详情
     *
     * @param vio 任务id
     * @return 详情
     */
    UserTaskDetailPo getTaskDetailById(GetByIdVio vio);

    /**
     * 新增任务步骤
     *
     * @param vio 新增步骤
     * @return 最新的步骤列表
     */
    List<UserTaskStepPo> saveTaskStep(UserTaskSaveTaskStepVio vio);

    /**
     * 修改任务步骤排序
     *
     * @param vio 修改内容
     * @return 最新的步骤列表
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
     * 发布任务
     *
     * @param po 发布内容
     * @return 发布结果
     */
    Boolean taskRelease(TaskDraftPo po);

    /**
     * 根据状态查询任务列表
     *
     * @param vio 任务状态
     * @return 列表
     */
    IPage<AppUserTask> listByStatus(UserTaskListByStatusVio vio);


    /**
     * 后台审核任务
     *
     * @param vio 审核结果
     * @return 结果
     */
    Boolean review(UserTaskReviewVio vio);

    /**
     * 任务下架
     *
     * @param vio 任务id
     * @return 结果
     */
    Boolean takeDown(GetByIdVio vio);

    /**
     * 任务暂停
     *
     * @param vio 任务id
     * @return 结果
     */
    Boolean taskPause(GetByIdVio vio);

    /**
     * 任务暂停恢复
     *
     * @param vio 任务id
     * @return 结果
     */
    Boolean taskRecover(GetByIdVio vio);

    /**
     * 分页获取任务列表
     *
     * @return 分页数据
     */
    List<UserTaskGetUserTaskListPo> getAppIndexUserTaskList(UserTaskGetAppIndexUserTaskListPo po);

    /**
     * 报名
     *
     * @param vio 任务id
     * @return 结果
     */
    Boolean registration(GetByIdVio vio);

    /**
     * 查询任务状态列表
     *
     * @return 列表
     */
    LabelValueMapListPo getStatusList();

    /**
     * 获取任务重复次数类型
     *
     * @return 重复次数类型
     */
    LabelValueMapListPo getFrequencyMes();

    /**
     * 查看用户提交的审核
     *
     * @param vio 任务id
     * @return 用户提交内容
     */
    List<UserTaskRegistrationListReviewByTaskIdPo> getUserTaskReview(GetByIdVio vio);

    /**
     * 任务审核通过
     *
     * @param vio 报名表id
     * @return 结果
     */
    Boolean registrationReviewApprove(GetByIdVio vio);

    /**
     * 任务审核驳回
     *
     * @param vio
     * @return
     */
    Boolean registrationReviewRejection(UserTaskRegistrationReviewRejectionVio vio);

    /**
     * 上传任务图标
     *
     * @param vio 上传内容
     * @return 上传结果
     */
    String uploadImg(UserTaskUploadImgVio vio);

    /**
     * 获取待审核数量,大于99返回99+
     *
     * @return 待审核数量
     */
    String obtainTheNumberOfPendingAudits();

}
