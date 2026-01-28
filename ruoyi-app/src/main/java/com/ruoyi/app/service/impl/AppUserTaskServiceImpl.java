package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.domain.AppUserTask;
import com.ruoyi.app.domain.AppUserTaskRegistration;
import com.ruoyi.app.mapper.AppUserTaskMapper;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.po.app.task.TaskDraftPo;
import com.ruoyi.app.po.app.task.TaskDraftSeePo;
import com.ruoyi.app.po.app.task.UserTaskDetailPo;
import com.ruoyi.app.po.app.task.UserTaskStepPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetAppIndexUserTaskListPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetUserTaskListPo;
import com.ruoyi.app.po.app.userTask.UserTaskListByStatusPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetCountMapByTaskIdsReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationIsRegistrationPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListReviewByTaskIdPo;
import com.ruoyi.app.po.redis.taskType.RedisTaskTypePo;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.service.IAppUserTaskRegistrationService;
import com.ruoyi.app.service.IAppUserTaskService;
import com.ruoyi.app.service.IAppUserTaskStepService;
import com.ruoyi.app.service.IAppUserTaskTypeService;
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
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.system.service.ISysDictDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 高佣任务Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-04
 */
@Service
public class AppUserTaskServiceImpl extends ServiceImpl<AppUserTaskMapper, AppUserTask> implements IAppUserTaskService {


    @Autowired
    private IAppUserTaskTypeService appTaskTypeService;
    @Autowired
    private ISysDictDataService dictDataService;
    @Autowired
    private IAppUserTaskStepService appUserTaskStepService;
    @Autowired
    private IAppUserService appUserService;
    @Autowired
    private IAppUserTaskRegistrationService appUserTaskRegistrationService;
    @Autowired
    private IAppConfigService appConfigService;

    /**
     * 查询高佣任务
     *
     * @param id 高佣任务主键
     * @return 高佣任务
     */
    @Override
    public AppUserTask selectAppUserTaskById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询高佣任务列表
     *
     * @param appUserTask 高佣任务
     * @return 高佣任务
     */
    @Override
    public List<AppUserTask> selectAppUserTaskList(AppUserTask appUserTask) {
        List<AppUserTask> appUserTasks = this.getBaseMapper().selectAppUserTaskList(appUserTask);
        String backUrlByRedis = this.appConfigService.getBackUrlByRedis();
        for (AppUserTask userTask : appUserTasks) {
            if (!StringUtils.isEmpty(userTask.getImg())) {
                userTask.setImg(backUrlByRedis + userTask.getImg());
            }
        }
        return appUserTasks;
    }

    /**
     * 新增高佣任务
     *
     * @param appUserTask 高佣任务
     * @return 结果
     */
    @Override
    public boolean insertAppUserTask(AppUserTask appUserTask) {
        return this.save(appUserTask);
    }

    /**
     * 修改高佣任务
     *
     * @param appUserTask 高佣任务
     * @return 结果
     */
    @Override
    public boolean updateAppUserTask(AppUserTask appUserTask) {
        return this.updateById(appUserTask);
    }

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务主键
     * @return 高佣任务
     */
    @Override
    public AppUserTask getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUserTask byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppUserTask> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppUserTask::getId, vio.getId());
        lamU.set(AppUserTask::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    public TaskDraftSeePo getByIdOrTaskDraft(GetByIdVio vio) {
        this.appUserService.checkLoginIdVipStatus();
        String userTbId = UserUtil.appGetLoginId();
        LambdaQueryWrapper<AppUserTask> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserTask::getUserTbId, userTbId);
        lamQ.eq(AppUserTask::getDelFlag, AppConst.IS_DEL_FALSE);
        if (!ObjectUtils.isEmpty(vio.getId())) {
            lamQ.eq(AppUserTask::getId, vio.getId());
        } else {
            // 草稿
            lamQ.eq(AppUserTask::getStatus, AppConst.TASK_STATUS_01);
        }
        lamQ.orderByDesc(AppUserTask::getCreateTime);
        lamQ.last("limit 1");
        List<AppUserTask> list = this.list(lamQ);
        AppUserTask userTask;
        if (CollectionUtils.isEmpty(list)) {
            if (!ObjectUtils.isEmpty(vio.getId())) {
                // 修改没找到数据
                throw new RuntimeException("未找到对应数据");
            }
            // 新增草稿
            userTask = new AppUserTask();
            userTask.setUserTbId(userTbId);
            userTask.setStatus(AppConst.TASK_STATUS_01);
            this.save(userTask);
        } else {
            userTask = list.get(0);
        }
        TaskDraftSeePo po = new TaskDraftSeePo();
        BeanUtils.copyProperties(userTask, po);
        // 获取任务步骤
        po.setStepList(this.appUserTaskStepService.listByTaskId(po.getId()));
        if (!StringUtils.isEmpty(po.getImg())) {
            po.setImg(this.appConfigService.getBackUrlByRedis() + po.getImg());
        }
        return po;
    }

    @Override
    public Boolean updateSingleMes(UserTaskUpdateSingleMesVio vio) {
        AppUserTask userTask = this.getAndCheckById(vio.getId());
        PublicUtils.modifyFieldByReflection(userTask, vio.getKey(), vio.getMes());
        return this.updateById(userTask);
    }

    @Override
    public Boolean updateMes(TaskDraftPo po) {
        AppUserTask userTask = this.getAndCheckById(po.getId());
        BeanUtils.copyProperties(po, userTask);
        return this.updateById(userTask);
    }

    @Override
    public UserTaskDetailPo getTaskDetailById(GetByIdVio vio) {
        // 获取任务详情
        AppUserTask mesById = this.getMesById(vio.getId());
        UserTaskDetailPo po = new UserTaskDetailPo();
        BeanUtils.copyProperties(mesById, po);
        // 获取方法类型
        List<RedisTaskTypePo> redisTaskTypePos = this.appTaskTypeService.listAllByRedis();
        for (RedisTaskTypePo redisTaskTypePo : redisTaskTypePos) {
            if (redisTaskTypePo.getId().equals(po.getType())) {
                po.setTypeString(redisTaskTypePo.getName());
                break;
            }
        }
        // 获取字典对应数据
        Map<String, String> appTaskEquipment = this.dictDataService.getMapByDictTyp("app_task_equipment");
        po.setEquipmentString(appTaskEquipment.get(po.getEquipment()));
        Map<String, String> appTaskTime = this.dictDataService.getMapByDictTyp("app_task_time");
        po.setLimitedTimeString(appTaskTime.get(String.valueOf(po.getLimitedTime())));
        po.setReviewTimeString(appTaskTime.get(String.valueOf(po.getReviewTime())));
        // 重复类型
        String frequencyType = po.getFrequencyType();
        if (!StringUtils.isEmpty(frequencyType) && !AppConst.USER_TASK_FREQUENCY_TYPE_1.equals(frequencyType)) {
            String frequencyText = null;
            // 重复次数
            Long numberOfRepetitions = po.getNumberOfRepetitions();
            if (AppConst.USER_TASK_FREQUENCY_TYPE_2.equals(frequencyType)) {
                // 一人多次
                if (-1L == numberOfRepetitions) {
                    // 不限
                    frequencyText = "不限次数，不限天数";
                } else {
                    frequencyText = "可做" + numberOfRepetitions + "次" + "，不限天数";
                }
            } else if (AppConst.USER_TASK_FREQUENCY_TYPE_3.equals(frequencyType)) {
                // 每天一次
                if (-1L == numberOfRepetitions) {
                    // 不限
                    frequencyText = "每天1次，不限天数";
                } else {
                    frequencyText = "每天1次" + "可做" + numberOfRepetitions + "天";
                }
            }
            po.setFrequencyText(frequencyText);
        }
        String userId = UserUtil.appGetLoginId();
        LabelValueMapListPo userTaskStatusMes = this.getStatusList();
        po.setStatusString(userTaskStatusMes.getMap().get(String.valueOf(po.getStatus())));
        // 获取发布者信息
        po.setIsAuthor(userId.equals(mesById.getUserTbId()));
        // 完成数量（伪数据）
        List<Long> taskIds = new ArrayList<>();
        taskIds.add(po.getId());
        Map<Long, UserTaskRegistrationGetCountMapByTaskIdsReturnPo> countMapByTaskIds = this.appUserTaskRegistrationService.getCountMapByTaskIds(taskIds);
        UserTaskRegistrationGetCountMapByTaskIdsReturnPo countMesPo = countMapByTaskIds.get(po.getId());
        po.setNumberOfTasksCompleted(countMesPo.getSuccess());
        po.setCurrentNumberOfRegistrations(countMesPo.getCount());
        if (!StringUtils.isEmpty(po.getImg())) {
            String backUrlByRedis = this.appConfigService.getBackUrlByRedis();
            po.setImg(backUrlByRedis + po.getImg());
        }
        // 判断当前用户是否已报名该任务
        UserTaskRegistrationIsRegistrationPo registrationPo = this.appUserTaskRegistrationService.isRegistrationPo(mesById.getId());
        po.setCountdownToEnd(registrationPo.getCountdown());
        po.setRegistrationId(registrationPo.getRegistrationId());
        if (!StringUtils.isEmpty(registrationPo.getStatus())) {
            List<LabelValuePo> statusList = PublicUtils.getUserTaskRegistrationList();
            po.setRegistrationStatus(registrationPo.getStatus());
            for (LabelValuePo labelValuePo : statusList) {
                if (labelValuePo.getValue().equals(registrationPo.getStatus())) {
                    po.setRegistrationStatusText(labelValuePo.getLabel());
                    break;
                }
            }
        }
        // 获取任务步骤
        po.setStepList(this.appUserTaskStepService.listByTaskId(po.getId(), userId, registrationPo.getRegistrationId()));
        return po;
    }

    @Override
    public List<UserTaskStepPo> saveTaskStep(UserTaskSaveTaskStepVio vio) {
        this.getAndCheckById(vio.getTaskId());
        return this.appUserTaskStepService.saveTaskStep(vio);
    }

    @Override
    public List<UserTaskStepPo> updateTaskStepSort(UserTaskUpdateSortMesVio vio) {
        this.getAndCheckById(vio.getTaskId());
        return this.appUserTaskStepService.updateTaskStepSort(vio);
    }

    @Override
    public List<UserTaskStepPo> delTaskStep(UserTaskDelVio vio) {
        this.getAndCheckById(vio.getTaskId());
        return this.appUserTaskStepService.delTaskStep(vio);
    }

    @Override
    public Boolean taskRelease(TaskDraftPo po) {
        this.appUserService.checkLoginIdVipStatus();
        AppUserTask userTask = this.getAndCheckById(po.getId());
        switch (userTask.getStatus()) {
            case AppConst.TASK_STATUS_01:
            case AppConst.TASK_STATUS_2:
            case AppConst.TASK_STATUS_3:
            case AppConst.TASK_STATUS_4:
                break;
            default:
                throw new RuntimeException("当前任务状态不支持该操作");
        }
        if (!ObjectUtils.isEmpty(po.getId()) && !ObjectUtils.isEmpty(userTask.getNumberOfTask()) && userTask.getNumberOfTask() > po.getNumberOfTask()) {
            throw new RuntimeException("新的任务数不能小于之前的任务数：" + userTask.getNumberOfTask());
        }
        BeanUtils.copyProperties(po, userTask);
        if (ObjectUtils.isEmpty(userTask.getSort())) {
            userTask.setSort(0L);
        }
        if (ObjectUtils.isEmpty(userTask.getLimitedTime())) {
            throw new RuntimeException("接单限时不能为空");
        }
        if (ObjectUtils.isEmpty(userTask.getReviewTime())) {
            throw new RuntimeException("用户审核时间不能为空");
        }
        if ("1".equals(userTask.getFrequencyType()) && ObjectUtils.isEmpty(userTask.getNumberOfRepetitions())) {
            // 支持多次完成
            throw new RuntimeException("重复次数不能为空");
        }
        if (ObjectUtils.isEmpty(userTask.getCommission())) {
            throw new RuntimeException("任务佣金不能为空");
        }
        if (ObjectUtils.isEmpty(userTask.getNumberOfTask())) {
            throw new RuntimeException("任务数量不能为空");
        }
        Boolean userTaskReviewStatus = this.appConfigService.getUserTaskReviewStatus();
        if (userTaskReviewStatus) {
            // 需要审核
            userTask.setStatus(AppConst.TASK_STATUS_0);
        } else {
            // 不用审核
            userTask.setStatus(AppConst.TASK_STATUS_1);
        }
        userTask.setSubmissionReviewTime(new Date());
        userTask.setBackendReviewTime(null);
        this.appUserTaskStepService.taskReleaseCheck(userTask.getId());
        return this.updateById(userTask);
    }

    @Override
    public IPage<AppUserTask> listByStatus(UserTaskListByStatusVio vio) {
        LambdaQueryWrapper<AppUserTask> lamQ = this.getLamQ();
        lamQ.eq(AppUserTask::getStatus, vio.getStatus());
        lamQ.eq(AppUserTask::getUserTbId, UserUtil.appGetLoginId());
        lamQ.orderByDesc(AppUserTask::getSort);
        lamQ.orderByDesc(AppUserTask::getCreateTime);
        Page<AppUserTask> pageS = new Page<>();
        pageS.setSize(vio.getPageSize());
        pageS.setCurrent(vio.getPageNum());
        IPage<AppUserTask> page = this.page(pageS, lamQ);
        Map<Long, UserTaskRegistrationGetCountMapByTaskIdsReturnPo> countMap = this.getCountMapByRecords(page.getRecords());
        String backUrlByRedis = this.appConfigService.getBackUrlByRedis();
        page.convert(u -> {
            UserTaskListByStatusPo v = new UserTaskListByStatusPo();
            BeanUtils.copyProperties(u, v);
            // 计算任务完成数
            UserTaskRegistrationGetCountMapByTaskIdsReturnPo countMes = countMap.get(v.getId());
            v.setNumberOfTasksCompleted(countMes.getSuccess());
            v.setCurrentNumberOfRegistrations(countMes.getCount());
            v.setNumberPendingReview(countMes.getNumberPendingReview());
            v.setNumberOfPendingSubmissions(countMes.getNumberOfPendingSubmissions());
            if (!StringUtils.isEmpty(v.getImg())) {
                v.setImg(backUrlByRedis + v.getImg());
            }
            return v;
        });
        return page;
    }

    @Override
    public Boolean review(UserTaskReviewVio vio) {
        if (!vio.getStatus() && StringUtils.isEmpty(vio.getReasonForRejection())) {
            throw new RuntimeException("驳回理由不能为空");
        }
        AppUserTask mesById = this.getMesById(vio.getTaskId());
        if (!AppConst.TASK_STATUS_0.equals(mesById.getStatus())) {
            throw new RuntimeException("当前任务状态非待审核");
        }
        if (vio.getStatus()) {
            // 通过
            mesById.setStatus(AppConst.TASK_STATUS_1);
        } else {
            // 驳回
            mesById.setStatus(AppConst.TASK_STATUS_2);
            mesById.setReasonForRejection(vio.getReasonForRejection());
        }
        mesById.setBackendReviewTime(new Date());
        return this.updateById(mesById);
    }

    @Override
    public Boolean takeDown(GetByIdVio vio) {
        AppUserTask andCheckById = this.getAndCheckById(vio.getId());
        switch (andCheckById.getStatus()) {
            case AppConst.TASK_STATUS_2:
            case AppConst.TASK_STATUS_4:
                // 未通过 或者 已暂停的才可以下架
                break;
            default:
                throw new RuntimeException("当前状态不支持该操作");
        }
        andCheckById.setStatus(AppConst.TASK_STATUS_3);
        return this.updateById(andCheckById);
    }

    @Override
    public Boolean taskPause(GetByIdVio vio) {
        AppUserTask andCheckById = this.getAndCheckById(vio.getId());
        if (!AppConst.TASK_STATUS_1.equals(andCheckById.getStatus())) {
            throw new RuntimeException("当前状态不支持该操作");
        }
        andCheckById.setStatus(AppConst.TASK_STATUS_4);
        return this.updateById(andCheckById);
    }

    @Override
    public Boolean taskRecover(GetByIdVio vio) {
        AppUserTask andCheckById = this.getAndCheckById(vio.getId());
        if (!AppConst.TASK_STATUS_4.equals(andCheckById.getStatus())) {
            throw new RuntimeException("当前状态不支持该操作");
        }
        andCheckById.setStatus(AppConst.TASK_STATUS_1);
        return this.updateById(andCheckById);
    }

    @Override
    public List<UserTaskGetUserTaskListPo> getAppIndexUserTaskList(UserTaskGetAppIndexUserTaskListPo po) {
        return this.getBaseMapper().getAppIndexUserTaskList(po);
    }

    private Map<Long, UserTaskRegistrationGetCountMapByTaskIdsReturnPo> getCountMapByRecords(List<AppUserTask> records) {
        List<Long> taskIds = new ArrayList<>();
        if (!CollectionUtils.isEmpty(records)) {
            for (AppUserTask u : records) {
                taskIds.add(u.getId());
            }
        }
        return this.appUserTaskRegistrationService.getCountMapByTaskIds(taskIds);
    }

    @Override
    public Boolean registration(GetByIdVio vio) {
        AppUserTask userTask = this.getMesById(vio.getId());
        if (!AppConst.TASK_STATUS_1.equals(userTask.getStatus())) {
            throw new RuntimeException("当前任务非悬赏中");
        }
        return this.appUserTaskRegistrationService.registration(userTask);
    }

    @Override
    public LabelValueMapListPo getStatusList() {
        return PublicUtils.getUserTaskStatusMes();
    }

    @Override
    public LabelValueMapListPo getFrequencyMes() {
        return PublicUtils.getUserTaskFrequencyMes();
    }

    @Override
    public List<UserTaskRegistrationListReviewByTaskIdPo> getUserTaskReview(GetByIdVio vio) {
        this.getAndCheckById(vio.getId());
        return this.appUserTaskRegistrationService.listReviewByTaskId(vio.getId());
    }

    @Override
    public Boolean registrationReviewApprove(GetByIdVio vio) {
        AppUserTaskRegistration registration = this.appUserTaskRegistrationService.getMesById(vio.getId());
        this.getAndCheckById(registration.getTaskId());
        return appUserTaskRegistrationService.reviewApprove(registration);
    }

    @Override
    public Boolean registrationReviewRejection(UserTaskRegistrationReviewRejectionVio vio) {
        AppUserTaskRegistration registration = this.appUserTaskRegistrationService.getMesById(vio.getRegistrationId());
        this.getAndCheckById(registration.getTaskId());
        return this.appUserTaskRegistrationService.reviewRejection(registration, vio);
    }

    @Override
    public String uploadImg(UserTaskUploadImgVio vio) {
        AppUserTask userTask = this.getAndCheckById(vio.getId());
        String oldImg = userTask.getImg();
        String filePath = AppConst.GET_FILE_SAVE_APP_USER_TASK(vio.getId(), false);
        String newImg = AppFileUtil.uploadFile(vio.getFile(), filePath);
        userTask.setImg(newImg);
        if (this.updateById(userTask) && !StringUtils.isEmpty(oldImg)) {
            AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
        }
        return this.appConfigService.getBackUrlByRedis() + newImg;
    }

    @Override
    public String obtainTheNumberOfPendingAudits() {
        long count = this.getBaseMapper().obtainTheNumberOfPendingAudits(String.valueOf(UserUtil.appGetLoginId()));
        if (count > 99) {
            return "99+";
        } else {
            return String.valueOf(count);
        }
    }

    private AppUserTask getAndCheckById(Long id) {
        AppUserTask userTask = this.getMesById(id);
        if (!UserUtil.appGetLoginId().equals(userTask.getUserTbId())) {
            throw new RuntimeException("您暂无权限修改该信息");
        }
        return userTask;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppUserTask> getLamQ() {
        LambdaQueryWrapper<AppUserTask> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppUserTask::getCreateTime);
        return lamQ;
    }

}
