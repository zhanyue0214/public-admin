package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.domain.AppUserTask;
import com.ruoyi.app.domain.AppUserTaskRegistration;
import com.ruoyi.app.domain.AppUserTaskRegistrationMes;
import com.ruoyi.app.domain.AppUserTaskStep;
import com.ruoyi.app.mapper.AppUserTaskRegistrationMapper;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetCountMapByTaskIdsReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetNotNullListPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGetNotNullListReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationGiveUpPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationIsRegistrationPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListByStatusPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListCountByTaskIdsXmlReturnPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListReviewByTaskIdChildrenPo;
import com.ruoyi.app.po.app.userTaskRegistration.UserTaskRegistrationListReviewByTaskIdPo;
import com.ruoyi.app.po.app.userTaskRegistrationMes.AppUserTaskRegistrationMesUploadPo;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.service.IAppUserTaskRegistrationMesService;
import com.ruoyi.app.service.IAppUserTaskRegistrationService;
import com.ruoyi.app.service.IAppUserTaskService;
import com.ruoyi.app.service.IAppUserTaskStepService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userTask.UserTaskRegistrationReviewRejectionVio;
import com.ruoyi.app.vio.app.userTaskRegistration.UserTaskRegistrationListByStatusVio;
import com.ruoyi.app.vio.app.userTaskRegistrationMes.AppUserTaskRegistrationMesUploadVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.core.redis.RedisCache;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 高佣任务报名Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-08
 */
@Service
public class AppUserTaskRegistrationServiceImpl extends ServiceImpl<AppUserTaskRegistrationMapper, AppUserTaskRegistration> implements IAppUserTaskRegistrationService {

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IAppConfigService appConfigService;
    @Autowired
    private IAppUserTaskStepService appUserTaskStepService;
    @Autowired
    private IAppUserTaskRegistrationMesService appUserTaskRegistrationMesService;
    @Lazy
    @Autowired
    private IAppUserTaskService appUserTaskService;
    @Autowired
    private IAppUserService appUserService;

    /**
     * 查询高佣任务报名
     *
     * @param id 高佣任务报名主键
     * @return 高佣任务报名
     */
    @Override
    public AppUserTaskRegistration selectAppUserTaskRegistrationById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询高佣任务报名列表
     *
     * @param appUserTaskRegistration 高佣任务报名
     * @return 高佣任务报名
     */
    @Override
    public List<AppUserTaskRegistration> selectAppUserTaskRegistrationList(AppUserTaskRegistration appUserTaskRegistration) {
        return this.getBaseMapper().selectAppUserTaskRegistrationList(appUserTaskRegistration);
    }

    /**
     * 新增高佣任务报名
     *
     * @param appUserTaskRegistration 高佣任务报名
     * @return 结果
     */
    @Override
    public boolean insertAppUserTaskRegistration(AppUserTaskRegistration appUserTaskRegistration) {
        return this.save(appUserTaskRegistration);
    }

    /**
     * 修改高佣任务报名
     *
     * @param appUserTaskRegistration 高佣任务报名
     * @return 结果
     */
    @Override
    public boolean updateAppUserTaskRegistration(AppUserTaskRegistration appUserTaskRegistration) {
        return this.updateById(appUserTaskRegistration);
    }

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务报名主键
     * @return 高佣任务报名
     */
    @Override
    public AppUserTaskRegistration getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUserTaskRegistration byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    public AppUserTaskRegistration getMesAndCheckById(Long id) {
        String userId = UserUtil.appGetLoginId();
        AppUserTaskRegistration mesById = this.getMesById(id);
        if (!mesById.getUserTbId().equals(userId)) {
            throw new RuntimeException("您没有权限操作此数据");
        }
        return mesById;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppUserTaskRegistration> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppUserTaskRegistration::getId, vio.getId());
        lamU.set(AppUserTaskRegistration::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    public List<LabelValuePo> getStatusList() {
        return PublicUtils.getUserTaskRegistrationList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean registration(AppUserTask userTask) {
        if (ObjectUtils.isEmpty(userTask)) {
            throw new RuntimeException("任务id不能为空");
        }
        String userId = UserUtil.appGetLoginId();
        Long taskId = userTask.getId();
        if (userId.equals(userTask.getUserTbId())) {
            throw new RuntimeException("您不能报名自己的任务");
        }
        // 接单限时
        Long limitedTime = userTask.getLimitedTime();
        if (ObjectUtils.isEmpty(limitedTime)) {
            throw new RuntimeException("接单限时有误，请联系后台");
        }
        // 校验当前任务是否还能报名
        LambdaQueryWrapper<AppUserTaskRegistration> lamQ = this.getListByTaskIdAndUserIdLamQ(taskId);
        lamQ.select(AppUserTaskRegistration::getId, AppUserTaskRegistration::getUserTbId, AppUserTaskRegistration::getStatus, AppUserTaskRegistration::getCreateTime);
        List<AppUserTaskRegistration> list = this.list(lamQ);
        if (userTask.getNumberOfTask() <= list.size()) {
            throw new RuntimeException("此任务已抢光");
        }
        // 次数校验
        String frequencyType = userTask.getFrequencyType();
        int counted;
        if (AppConst.USER_TASK_FREQUENCY_TYPE_1.equals(frequencyType) || AppConst.USER_TASK_FREQUENCY_TYPE_2.equals(frequencyType)) {
            counted = this.registrationCheck(taskId, userId, null);
            if (AppConst.USER_TASK_FREQUENCY_TYPE_1.equals(frequencyType) && counted > 0) {
                // 每人一次
                throw new RuntimeException("该任务您已完成过");
            } else if (AppConst.USER_TASK_FREQUENCY_TYPE_2.equals(frequencyType) && userTask.getNumberOfRepetitions() != -1 && counted >= userTask.getNumberOfRepetitions()) {
                // 每人多次
                throw new RuntimeException("该任务您已完成上限次数");
            }
        } else if (AppConst.USER_TASK_FREQUENCY_TYPE_3.equals(frequencyType)) {
            // 每天一次
            counted = this.registrationCheck(taskId, userId, new Date());
            if (counted > 0) {
                throw new RuntimeException("您今天已报名过该任务");
            }
        }
        // 报名
        AppUserTaskRegistration app = new AppUserTaskRegistration();
        app.setUserTbId(userId);
        app.setTaskId(taskId);
        app.setStatus(AppConst.TASK_REGISTRATION_STATUS_0);
        app.setCommission(userTask.getCommission());
        boolean save = this.save(app);
        if (save) {
            // 缓存
            String redisKey = this.getRedisKey(app.getId());
            redisCache.setCacheObject(redisKey, null, Integer.parseInt(String.valueOf(limitedTime)), TimeUnit.HOURS);
//            redisCache.setCacheObject(redisKey, app, 5, TimeUnit.SECONDS);
        }
        return save;
    }

    @Override
    public void expiredCheck(Long id) {
        AppUserTaskRegistration registration = this.getMesById(id);
        if (!AppConst.TASK_REGISTRATION_STATUS_0.equals(registration.getStatus())) {
            // 非未提交状态
            return;
        }
        registration.setStatus(AppConst.TASK_REGISTRATION_STATUS_5);
        this.updateById(registration);
    }

    @Override
    public void expiredCheckReview(Long id) {
        AppUserTaskRegistration registration = this.getMesById(id);
        if (!AppConst.TASK_REGISTRATION_STATUS_1.equals(registration.getStatus())) {
            // 非未提交状态
            return;
        }
        // 设置为已通过
        this.reviewApprove(registration);
    }

    @Override
    public UserTaskRegistrationIsRegistrationPo isRegistrationPo(Long taskId) {
        LambdaQueryWrapper<AppUserTaskRegistration> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserTaskRegistration::getTaskId, taskId);
        lamQ.eq(AppUserTaskRegistration::getUserTbId, UserUtil.appGetLoginId());
        lamQ.and(a -> a.eq(AppUserTaskRegistration::getStatus, AppConst.TASK_REGISTRATION_STATUS_0).or().eq(AppUserTaskRegistration::getStatus, AppConst.TASK_REGISTRATION_STATUS_1));
        lamQ.select(AppUserTaskRegistration::getId, AppUserTaskRegistration::getStatus);
        List<AppUserTaskRegistration> list = this.list(lamQ);
        if (!CollectionUtils.isEmpty(list)) {
            // 已报名
            AppUserTaskRegistration registration = list.get(0);
            String redisKey = this.getRedisKey(registration.getId());
            return new UserTaskRegistrationIsRegistrationPo(registration.getId(), redisCache.getExpire(redisKey), registration.getStatus());
        } else {
            return new UserTaskRegistrationIsRegistrationPo(null, 0L, null);
        }
    }

    @Override
    public List<UserTaskRegistrationListByStatusPo> listByStatus(UserTaskRegistrationListByStatusVio vio) {
        String userId = UserUtil.appGetLoginId();
        if (StringUtils.isEmpty(userId)) {
            throw new RuntimeException("登录异常");
        }
        vio.setUserId(userId);
        if (!StringUtils.isEmpty(vio.getStatus()) && "-1".equals(vio.getStatus())) {
            vio.setStatus(null);
        }
        List<LabelValuePo> statusList = PublicUtils.getUserTaskRegistrationList();
        Map<String, String> statusMap = new HashMap<>();
        for (LabelValuePo labelValuePo : statusList) {
            statusMap.put(labelValuePo.getValue(), labelValuePo.getLabel());
        }
        List<UserTaskRegistrationListByStatusPo> list = this.getBaseMapper().listByStatus(vio);
        if (!CollectionUtils.isEmpty(list)) {
            for (UserTaskRegistrationListByStatusPo po : list) {
                if (!StringUtils.isEmpty(po.getImg())) {
                    po.setImg(this.appConfigService.getBackUrlByRedis() + po.getImg());
                }
                if (!StringUtils.isEmpty(po.getStatus())) {
                    po.setStatusText(statusMap.get(po.getStatus()));
                }
            }
        }
        return list;
    }

    @Override
    public UserTaskRegistrationGiveUpPo giveUp(GetByIdVio vio) {
        AppUserTaskRegistration registration = this.getMesAndCheckById(vio.getId());
        if (!AppConst.TASK_REGISTRATION_STATUS_0.equals(registration.getStatus())) {
            throw new RuntimeException("当前状态不支持放弃");
        }
        registration.setStatus(AppConst.TASK_REGISTRATION_STATUS_4);
        boolean b = this.updateById(registration);
        if (b) {
            String redisKey = this.getRedisKey(registration.getId());
            redisCache.deleteObject(redisKey);
        }
        List<LabelValuePo> statusList = PublicUtils.getUserTaskRegistrationList();
        UserTaskRegistrationGiveUpPo po = new UserTaskRegistrationGiveUpPo();
        po.setStatus(registration.getStatus());
        for (LabelValuePo labelValuePo : statusList) {
            if (labelValuePo.getValue().equals(po.getStatus())) {
                po.setStatusText(labelValuePo.getLabel());
                break;
            }
        }
        return po;
    }

    @Override
    public Boolean userTaskRegistrationUpload(AppUserTaskRegistrationMesUploadVio vio) {
        AppUserTaskRegistration userTaskRegistration = this.getMesAndCheckById(vio.getRegistrationId());
        String userTbId = userTaskRegistration.getUserTbId();
        AppUserTaskStep userTaskStep = this.appUserTaskStepService.getMesById(vio.getTaskStepId());
        AppUserTaskRegistrationMes taskRegistrationMes;
        boolean isAdd = ObjectUtils.isEmpty(vio.getId());
        String oldImg = null;
        // 任务步骤对应信息
        if (isAdd) {
            // 新增
            taskRegistrationMes = new AppUserTaskRegistrationMes();
            taskRegistrationMes.setTaskId(userTaskRegistration.getTaskId());
            taskRegistrationMes.setRegistrationId(vio.getRegistrationId());
            taskRegistrationMes.setTaskStepId(vio.getTaskStepId());
            taskRegistrationMes.setInstructions(userTaskStep.getInstructions());
            taskRegistrationMes.setSort(userTaskStep.getSort());
            taskRegistrationMes.setUserTbId(userTbId);
        } else {
            // 修改
            taskRegistrationMes = this.appUserTaskRegistrationMesService.getMesById(vio.getId());
            if (!userTbId.equals(taskRegistrationMes.getUserTbId())) {
                throw new RuntimeException("您暂无该权限");
            }
            oldImg = taskRegistrationMes.getImgPath();
        }
        switch (userTaskStep.getType()) {
            case "5":
                // 收集截图
                String fileUrl = AppConst.FILE_SAVE_APP_TASK_REGISTRATION_MES + AppConst.FILE_SAVE_SPLIT + taskRegistrationMes.getRegistrationId();
                taskRegistrationMes.setImgPath(AppFileUtil.uploadFile(vio.getFile(), fileUrl));
                break;
            case "6":
                // 收集信息
                taskRegistrationMes.setTextMes(vio.getTextMes());
                break;
            default:
                throw new RuntimeException("类型有误");
        }
        boolean success;
        if (isAdd) {
            // 新增
            success = this.appUserTaskRegistrationMesService.save(taskRegistrationMes);
        } else {
            // 修改
            success = this.appUserTaskRegistrationMesService.updateById(taskRegistrationMes);
            // 删除旧文件
            AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
        }
        AppUserTaskRegistrationMesUploadPo po = new AppUserTaskRegistrationMesUploadPo();
        BeanUtils.copyProperties(taskRegistrationMes, po);
        if (!StringUtils.isEmpty(po.getImgPath())) {
            po.setImgPath(this.appConfigService.getBackUrlByRedis() + po.getImgPath());
        }
        return success;
    }

    @Override
    public Boolean userTaskRegistrationSubmit(GetByIdVio vio) {
        // 获取并校验任务报名表信息
        AppUserTaskRegistration userTaskRegistration = this.getMesAndCheckById(vio.getId());
        // 获取不能为空的步骤列表
        List<UserTaskRegistrationGetNotNullListReturnPo> notNullList = this.getNotNullList(new UserTaskRegistrationGetNotNullListPo(userTaskRegistration.getUserTbId(), userTaskRegistration.getId(), userTaskRegistration.getTaskId()));
        if (!CollectionUtils.isEmpty(notNullList)) {
            UserTaskRegistrationGetNotNullListReturnPo returnPo = notNullList.get(0);
            throw new RuntimeException("第" + (returnPo.getSort() + 1) + "个步骤不能为空，请补充完整");
        }
        userTaskRegistration.setStatus(AppConst.TASK_REGISTRATION_STATUS_1);
        userTaskRegistration.setSubmitTime(new Date());
        boolean b = this.updateById(userTaskRegistration);
        if (b) {
            // 删除提交倒计时
            redisCache.deleteObject(this.getRedisKey(userTaskRegistration.getId()));
            // 新增审核倒计时
            // 获取任务审核时间
            AppUserTask appUserTask = this.appUserTaskService.getMesById(userTaskRegistration.getTaskId());
            Long reviewTime = appUserTask.getReviewTime();
            if (ObjectUtils.isEmpty(reviewTime)) {
                reviewTime = 1L;
            }
            redisCache.setCacheObject(this.getReviewRedisKey(userTaskRegistration.getId()), null, Integer.parseInt(String.valueOf(reviewTime)), TimeUnit.HOURS);
//            redisCache.setCacheObject(this.getReviewRedisKey(userTaskRegistration.getId()), null, 5, TimeUnit.SECONDS);
        }
        return b;
    }

    @Override
    public List<UserTaskRegistrationGetNotNullListReturnPo> getNotNullList(UserTaskRegistrationGetNotNullListPo vio) {
        return this.getBaseMapper().getNotNullList(vio);
    }

    @Override
    public Map<Long, UserTaskRegistrationGetCountMapByTaskIdsReturnPo> getCountMapByTaskIds(List<Long> taskIds) {
        Map<Long, UserTaskRegistrationGetCountMapByTaskIdsReturnPo> map = new HashMap<>();
        if (CollectionUtils.isEmpty(taskIds)) {
            return map;
        }
        List<UserTaskRegistrationListCountByTaskIdsXmlReturnPo> xmlReturnPos = this.getBaseMapper().listCountByTaskIds(taskIds);
        for (UserTaskRegistrationListCountByTaskIdsXmlReturnPo xmlReturnPo : xmlReturnPos) {
            UserTaskRegistrationGetCountMapByTaskIdsReturnPo returnPo = map.get(xmlReturnPo.getTaskId());
            if (ObjectUtils.isEmpty(returnPo)) {
                returnPo = new UserTaskRegistrationGetCountMapByTaskIdsReturnPo();
                returnPo.setTaskId(xmlReturnPo.getTaskId());
            }
            Long count = xmlReturnPo.getCount();
            switch (xmlReturnPo.getStatus()) {
                case AppConst.TASK_REGISTRATION_STATUS_0:
                    // 未提交
                    returnPo.setCount(returnPo.getCount() + count);
                    returnPo.setNumberOfPendingSubmissions(returnPo.getNumberOfPendingSubmissions() + count);
                    break;
                case AppConst.TASK_REGISTRATION_STATUS_1:
                    // 审核中
                    returnPo.setCount(returnPo.getCount() + count);
                    returnPo.setNumberPendingReview(returnPo.getNumberPendingReview() + count);
                    break;
                case AppConst.TASK_REGISTRATION_STATUS_2:
                    // 审核通过
                    returnPo.setCount(returnPo.getCount() + count);
                    returnPo.setSuccess(returnPo.getSuccess() + count);
                    break;
                default:
                    continue;
            }
            map.put(xmlReturnPo.getTaskId(), returnPo);
        }
        // 没有记录的填充0
        for (Long taskId : taskIds) {
            UserTaskRegistrationGetCountMapByTaskIdsReturnPo returnPo = map.get(taskId);
            if (ObjectUtils.isEmpty(returnPo)) {
                returnPo = new UserTaskRegistrationGetCountMapByTaskIdsReturnPo();
                returnPo.setTaskId(taskId);
                map.put(taskId, returnPo);
            }
        }
        return map;
    }

    @Override
    public List<UserTaskRegistrationListReviewByTaskIdPo> listReviewByTaskId(Long taskId) {
        return this.listReviewByIdOrTaskIdAndSetImg(null, taskId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean reviewApprove(AppUserTaskRegistration registration) {
        if (!AppConst.TASK_REGISTRATION_STATUS_1.equals(registration.getStatus())) {
            throw new RuntimeException("当前状态不支持该操作");
        }
        // 修改订单状态
        registration.setStatus(AppConst.TASK_REGISTRATION_STATUS_2);
        boolean b = this.updateById(registration);
        if (b) {
            // 修改用户余额
            String userTbId = registration.getUserTbId();
            this.appUserService.addBalanceWhenTask(userTbId, registration.getCommission(), AppConst.UPDATE_USER_AMOUNT_TYPE_9, String.valueOf(registration.getTaskId()));
            // 删除缓存
            redisCache.deleteObject(this.getRedisKey(registration.getId()));
        }
        return b;
    }

    @Override
    public Boolean reviewRejection(AppUserTaskRegistration registration, UserTaskRegistrationReviewRejectionVio vio) {
        if (!AppConst.TASK_REGISTRATION_STATUS_1.equals(registration.getStatus())) {
            throw new RuntimeException("当前状态不支持该操作");
        }
        registration.setReasonForRejection(vio.getText());
        if (vio.getUploadImg()) {
            registration.setReasonForImg(AppFileUtil.uploadFile(vio.getFile(), this.getImgPathById(registration.getId())));
        }
        registration.setStatus(AppConst.TASK_REGISTRATION_STATUS_3);
        registration.setIsComplaint(vio.getIsComplaint());
        boolean b = this.updateById(registration);
        if (b) {
            // 删除缓存
            redisCache.deleteObject(this.getRedisKey(registration.getId()));
        }
        return b;
    }

    @Override
    public UserTaskRegistrationListReviewByTaskIdPo getAuditResults(GetByIdVio vio) {
        List<UserTaskRegistrationListReviewByTaskIdPo> pos = this.listReviewByIdOrTaskIdAndSetImg(vio.getId(), null);
        if (!CollectionUtils.isEmpty(pos)) {
            return pos.get(0);
        } else {
            throw new RuntimeException("未找到对应数据");
        }
    }

    /**
     * 获取指定id或指定任务待审核的列表
     *
     * @param id     指定报名信息（不管状态）
     * @param taskId 任务id（只返回待审核）
     * @return 报名表信息
     */
    private List<UserTaskRegistrationListReviewByTaskIdPo> listReviewByIdOrTaskIdAndSetImg(Long id, Long taskId) {
        List<UserTaskRegistrationListReviewByTaskIdPo> pos = this.listReviewByIdOrTaskId(id, taskId);
        if (!CollectionUtils.isEmpty(pos)) {
            String backUrlByRedis = this.appConfigService.getBackUrlByRedis();
            for (UserTaskRegistrationListReviewByTaskIdPo po : pos) {
                List<UserTaskRegistrationListReviewByTaskIdChildrenPo> childrenList = po.getChildrenList();
                if (!StringUtils.isEmpty(po.getUserImg())) {
                    po.setUserImg(backUrlByRedis + po.getUserImg());
                }
                if (!StringUtils.isEmpty(po.getReasonForImg())) {
                    po.setReasonForImg(backUrlByRedis + po.getReasonForImg());
                }
                if (!CollectionUtils.isEmpty(childrenList)) {
                    for (UserTaskRegistrationListReviewByTaskIdChildrenPo childrenPo : childrenList) {
                        if (!StringUtils.isEmpty(childrenPo.getImgPath())) {
                            childrenPo.setImgPath(backUrlByRedis + childrenPo.getImgPath());
                        }
                    }
                }
            }
        }
        return pos;
    }


    /**
     * 获取指定id或指定任务待审核的列表
     *
     * @param id     指定报名信息（不管状态）
     * @param taskId 任务id（只返回待审核）
     * @return 报名表信息
     */
    private List<UserTaskRegistrationListReviewByTaskIdPo> listReviewByIdOrTaskId(Long id, Long taskId) {
        if (ObjectUtils.isEmpty(id) && ObjectUtils.isEmpty(taskId)) {
            throw new RuntimeException("查询的表id或任务id不能都为空");
        }
        return this.getBaseMapper().listReviewByIdOrTaskId(id, taskId);
    }

    private String getImgPathById(Long id) {
        return AppConst.FILE_SAVE_APP_TASK_REGISTRATION_REJECTION + AppConst.FILE_SAVE_SPLIT + id;
    }

    /**
     * 获取提交倒计时key
     *
     * @param id 申请表id
     * @return redis key
     */
    private String getRedisKey(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        return AppConst.REDIS_TIMING_USER_TASK_REGISTRATION + id;
    }

    /**
     * 获取审核倒计时key
     *
     * @param id 申请表id
     * @return redis key
     */
    private String getReviewRedisKey(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        return AppConst.REDIS_TIMING_USER_TASK_REGISTRATION_REVIEW + id;
    }

    private Integer registrationCheck(Long taskId, String userId, Date date) {
        List<AppUserTaskRegistration> appUserTaskRegistrations = this.listByTaskIdAndUserId(taskId, userId, date);
        for (AppUserTaskRegistration appUserTaskRegistration : appUserTaskRegistrations) {
            if (AppConst.TASK_REGISTRATION_STATUS_0.equals(appUserTaskRegistration.getStatus())) {
                throw new RuntimeException("您已经报名过当前任务");
            }
        }
        return appUserTaskRegistrations.size();
    }

    /**
     * 查询指定任务指定用户报名信息
     *
     * @param taskId 任务id
     * @param userId 用户id
     * @param date   时间
     * @return 报名id、状态、创建时间
     */
    private List<AppUserTaskRegistration> listByTaskIdAndUserId(Long taskId, String userId, Date date) {
        LambdaQueryWrapper<AppUserTaskRegistration> lamQ = this.getListByTaskIdAndUserIdLamQ(taskId);
        lamQ.eq(AppUserTaskRegistration::getUserTbId, userId);
        if (!ObjectUtils.isEmpty(date)) {
            // 设置日期范围
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
            Date startDate = cal.getTime();
            cal.set(Calendar.HOUR_OF_DAY, 23);
            cal.set(Calendar.MINUTE, 59);
            cal.set(Calendar.SECOND, 59);
            cal.set(Calendar.MILLISECOND, 999);
            Date endDate = cal.getTime();
            lamQ.between(AppUserTaskRegistration::getCreateTime, startDate, endDate);
        }
        lamQ.select(AppUserTaskRegistration::getId, AppUserTaskRegistration::getStatus, AppUserTaskRegistration::getCreateTime);
        return this.list(lamQ);
    }

    private LambdaQueryWrapper<AppUserTaskRegistration> getListByTaskIdAndUserIdLamQ(Long taskId) {
        List<String> statusList = new ArrayList<>();
        statusList.add(AppConst.TASK_REGISTRATION_STATUS_0);
        statusList.add(AppConst.TASK_REGISTRATION_STATUS_1);
        statusList.add(AppConst.TASK_REGISTRATION_STATUS_2);
        LambdaQueryWrapper<AppUserTaskRegistration> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserTaskRegistration::getTaskId, taskId);
        lamQ.in(AppUserTaskRegistration::getStatus, statusList);
        return lamQ;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppUserTaskRegistration> getLamQ() {
        LambdaQueryWrapper<AppUserTaskRegistration> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppUserTaskRegistration::getCreateTime);
        return lamQ;
    }

}
