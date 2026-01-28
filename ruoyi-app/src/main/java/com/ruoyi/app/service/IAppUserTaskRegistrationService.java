package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserTask;
import com.ruoyi.app.domain.AppUserTaskRegistration;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetCountMapByTaskIdsReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetNotNullListPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetNotNullListReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGiveUpPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationIsRegistrationPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListByStatusPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListReviewByTaskIdPo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userTask.UserTaskRegistrationReviewRejectionVio;
import com.ruoyi.app.vio.app.userTaskRegistration.UserTaskRegistrationListByStatusVio;
import com.ruoyi.app.vio.app.userTaskRegistrationMes.AppUserTaskRegistrationMesUploadVio;

import java.util.List;
import java.util.Map;

/**
 * 高佣任务报名Service接口
 *
 * @author ruoyi
 * @date 2025-10-08
 */
public interface IAppUserTaskRegistrationService extends IService<AppUserTaskRegistration> {
    /**
     * 查询高佣任务报名
     *
     * @param id 高佣任务报名主键
     * @return 高佣任务报名
     */
    public AppUserTaskRegistration selectAppUserTaskRegistrationById(Long id);

    /**
     * 查询高佣任务报名列表
     *
     * @param appUserTaskRegistration 高佣任务报名
     * @return 高佣任务报名集合
     */
    public List<AppUserTaskRegistration> selectAppUserTaskRegistrationList(AppUserTaskRegistration appUserTaskRegistration);

    /**
     * 新增高佣任务报名
     *
     * @param appUserTaskRegistration 高佣任务报名
     * @return 结果
     */
    public boolean insertAppUserTaskRegistration(AppUserTaskRegistration appUserTaskRegistration);

    /**
     * 修改高佣任务报名
     *
     * @param appUserTaskRegistration 高佣任务报名
     * @return 结果
     */
    public boolean updateAppUserTaskRegistration(AppUserTaskRegistration appUserTaskRegistration);

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务报名主键
     * @return 高佣任务报名
     */
    public AppUserTaskRegistration getMesById(Long id);

    public AppUserTaskRegistration getMesAndCheckById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的高佣任务报名主键集合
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
     * 获取状态列表
     *
     * @return 状态列表
     */
    List<LabelValuePo> getStatusList();

    /**
     * 报名前校验
     *
     * @param userTask 任务
     */
    Boolean registration(AppUserTask userTask);

    /**
     * 报名有效期失效
     *
     * @param id 订单id
     */
    void expiredCheck(Long id);

    /**
     * 审核时间到期
     *
     * @param id 订单id
     */
    void expiredCheckReview(Long id);

    /**
     * 获取当前报名状态，与倒计时
     *
     * @param taskId 任务id
     * @return 完成倒计时(单位 ： 秒)
     */
    UserTaskRegistrationIsRegistrationPo isRegistrationPo(Long taskId);

    /**
     * 根据状态查询已接任务
     *
     * @param vio 状态
     * @return 任务列表
     */
    List<UserTaskRegistrationListByStatusPo> listByStatus(UserTaskRegistrationListByStatusVio vio);

    /**
     * 放弃任务
     *
     * @param vio 任务id
     * @return 结果
     */
    UserTaskRegistrationGiveUpPo giveUp(GetByIdVio vio);

    /**
     * 用户提交任务步骤内容
     *
     * @param vio
     * @return
     */
    Boolean userTaskRegistrationUpload(AppUserTaskRegistrationMesUploadVio vio);

    /**
     * 用户提交任务步骤内容后提交验证
     *
     * @param vio 报名id
     * @return 结果
     */
    Boolean userTaskRegistrationSubmit(GetByIdVio vio);

    /**
     * 获取不能为空的步骤列表
     *
     * @param vio 查询条件
     * @return 必填但没有传值的列表
     */
    List<UserTaskRegistrationGetNotNullListReturnPo> getNotNullList(UserTaskRegistrationGetNotNullListPo vio);

    /**
     * 获取任务报名数量
     *
     * @param taskIds 查询的任务id列表
     * @return 任务id：报名信息
     */
    Map<Long, UserTaskRegistrationGetCountMapByTaskIdsReturnPo> getCountMapByTaskIds(List<Long> taskIds);

    /**
     * 获取待审核的列表
     *
     * @param taskId 任务id
     * @return 待审核的任务列表
     */
    List<UserTaskRegistrationListReviewByTaskIdPo> listReviewByTaskId(Long taskId);

    /**
     * 审核通过
     *
     * @param registration 报名表
     * @return 结果
     */
    Boolean reviewApprove(AppUserTaskRegistration registration);

    /**
     * 审核驳回
     *
     * @param registration 报名表
     * @param vio          驳回内容
     * @return 结果
     */
    Boolean reviewRejection(AppUserTaskRegistration registration, UserTaskRegistrationReviewRejectionVio vio);

    /**
     * 查询审核结果
     *
     * @param vio 报名表id
     * @return 结果
     */
    UserTaskRegistrationListReviewByTaskIdPo getAuditResults(GetByIdVio vio);

}
