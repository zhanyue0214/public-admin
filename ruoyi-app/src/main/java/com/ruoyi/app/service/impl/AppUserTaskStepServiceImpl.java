package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.domain.AppUserTaskStep;
import com.ruoyi.app.mapper.AppUserTaskStepMapper;
import com.ruoyi.app.po.app.task.UserTaskStepPo;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.service.IAppUserTaskStepService;
import com.ruoyi.app.vio.app.userTask.UserTaskDelVio;
import com.ruoyi.app.vio.app.userTask.UserTaskUpdateSortMesVio;
import com.ruoyi.app.vio.app.userTaskStep.UserTaskSaveTaskStepVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 高佣任务步骤Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-04
 */
@Service
public class AppUserTaskStepServiceImpl extends ServiceImpl<AppUserTaskStepMapper, AppUserTaskStep> implements IAppUserTaskStepService {

    @Autowired
    private IAppConfigService appConfigService;

    /**
     * 查询高佣任务步骤
     *
     * @param id 高佣任务步骤主键
     * @return 高佣任务步骤
     */
    @Override
    public AppUserTaskStep selectAppUserTaskStepById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询高佣任务步骤列表
     *
     * @param appUserTaskStep 高佣任务步骤
     * @return 高佣任务步骤
     */
    @Override
    public List<AppUserTaskStep> selectAppUserTaskStepList(AppUserTaskStep appUserTaskStep) {
        return this.getBaseMapper().selectAppUserTaskStepList(appUserTaskStep);
    }

    /**
     * 新增高佣任务步骤
     *
     * @param appUserTaskStep 高佣任务步骤
     * @return 结果
     */
    @Override
    public boolean insertAppUserTaskStep(AppUserTaskStep appUserTaskStep) {
        return this.save(appUserTaskStep);
    }

    /**
     * 修改高佣任务步骤
     *
     * @param appUserTaskStep 高佣任务步骤
     * @return 结果
     */
    @Override
    public boolean updateAppUserTaskStep(AppUserTaskStep appUserTaskStep) {
        return this.updateById(appUserTaskStep);
    }

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务步骤主键
     * @return 高佣任务步骤
     */
    @Override
    public AppUserTaskStep getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUserTaskStep byId = this.getById(id);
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
    public List<UserTaskStepPo> listByTaskId(Long taskId) {
        List<AppUserTaskStep> tbList = this.listTbByTaskId(taskId);
        List<UserTaskStepPo> pos = new ArrayList<>();
        String backUrl = this.appConfigService.getBackUrlByRedis();
        for (AppUserTaskStep userTaskStep : tbList) {
            UserTaskStepPo po = new UserTaskStepPo();
            BeanUtils.copyProperties(userTaskStep, po);
            if (!StringUtils.isEmpty(po.getImg())) {
                po.setImg(backUrl + po.getImg());
            }
            // 必填
            po.setNotNullText(AppConst.USER_TASK_STEP_TYPE_6.equals(po.getType()));
            po.setNotNullImg(AppConst.USER_TASK_STEP_TYPE_5.equals(po.getType()));
            pos.add(po);
        }
        return pos;
    }

    @Override
    public List<UserTaskStepPo> listByTaskId(Long taskId, String userTbId, Long registrationId) {
        List<UserTaskStepPo> userTaskStepPos = this.getBaseMapper().listByTaskId(taskId, userTbId, registrationId);
        String backUrl = this.appConfigService.getBackUrlByRedis();
        for (UserTaskStepPo po : userTaskStepPos) {
            if (!StringUtils.isEmpty(po.getImg())) {
                po.setImg(backUrl + po.getImg());
            }
            if (!StringUtils.isEmpty(po.getImgUserPath())) {
                po.setImgUserPath(backUrl + po.getImgUserPath());
            }
        }
        return userTaskStepPos;
    }

    @Override
    public List<AppUserTaskStep> listTbByTaskId(Long taskId) {
        if (ObjectUtils.isEmpty(taskId)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<AppUserTaskStep> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserTaskStep::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(AppUserTaskStep::getTaskId, taskId);
        lamQ.orderByAsc(AppUserTaskStep::getSort);
        return this.list(lamQ);
    }

    @Override
    public List<UserTaskStepPo> saveTaskStep(UserTaskSaveTaskStepVio vio) {
        if (StringUtils.isEmpty(vio.getInstructions())) {
            throw new RuntimeException("步骤说明不能为空");
        }
        AppUserTaskStep userTaskStep;
        String oldImg = null;
        if (ObjectUtils.isEmpty(vio.getStepId())) {
            // 新增
            userTaskStep = new AppUserTaskStep();
            // 提前生成id
            vio.setStepId(IdWorker.getId(AppUserTaskStep.class));
            this.saveTaskStepCheckMes(vio, userTaskStep, true);
            this.save(userTaskStep);
        } else {
            // 修改
            userTaskStep = this.getMesById(vio.getStepId());
            if (!userTaskStep.getTaskId().equals(vio.getTaskId())) {
                throw new RuntimeException("参数有误");
            }
            if (AppConst.STATUS_TRUE_B.equals(vio.getImgUpdate())) {
                oldImg = userTaskStep.getImg();
            }
            this.saveTaskStepCheckMes(vio, userTaskStep, false);
            if (this.updateById(userTaskStep) && !StringUtils.isEmpty(oldImg)) {
                AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
            }
        }
        return this.listByTaskId(userTaskStep.getTaskId());
    }

    private void saveTaskStepCheckMes(UserTaskSaveTaskStepVio vio, AppUserTaskStep userTaskStep, Boolean initSort) {
        String text = vio.getText();
        MultipartFile imgFile = vio.getFile();
        String img = null;
        switch (vio.getType()) {
            case "1":
                // 输入网址
            case "4":
                // 复制数据
                if (StringUtils.isEmpty(text)) {
                    throw new RuntimeException("参数不完整");
                }
                break;
            case "2":
                // 图文说明
            case "3":
                // 传二维码
            case "5":
                // 收集截图
                if (ObjectUtils.isEmpty(imgFile) && StringUtils.isEmpty(userTaskStep.getImg())) {
                    throw new RuntimeException("参数不完整");
                }
                // 保存图片
                if (AppConst.STATUS_TRUE_B.equals(vio.getImgUpdate())) {
                    String filePath = AppConst.GET_FILE_SAVE_APP_USER_TASK(vio.getTaskId(), true);
                    img = AppFileUtil.uploadFile(imgFile, filePath);
                } else {
                    img = userTaskStep.getImg();
                }
                break;
            case "6":
                // 收集信息
                break;
            default:
                throw new RuntimeException("类型有误");
        }
        // 保存数据
        BeanUtils.copyProperties(vio, userTaskStep);
        userTaskStep.setId(vio.getStepId());
        userTaskStep.setImg(img);
        if (initSort) {
            userTaskStep.setSort(this.getMaxSortByTaskId(vio.getTaskId()) + 1);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<UserTaskStepPo> updateTaskStepSort(UserTaskUpdateSortMesVio vio) {
        List<AppUserTaskStep> list = this.listTbByTaskId(vio.getTaskId());
        long sort = 1L;
        Long stepId = vio.getStepId();
        Boolean moveUp = vio.getMoveUp();
        for (int i = 0; i < list.size(); i++) {
            AppUserTaskStep taskStep = list.get(i);
            if (stepId.equals(taskStep.getId())) {
                AppUserTaskStep updateStep;
                if (moveUp) {
                    // 上移
                    if (i == 0) {
                        throw new RuntimeException("上移失败，已经是第一个了");
                    }
                    updateStep = list.get(i - 1);
                    taskStep.setSort(updateStep.getSort());
                    updateStep.setSort(sort++);
                } else {
                    // 下移
                    if (i == list.size() - 1) {
                        throw new RuntimeException("下移失败，已经是最后一个了");
                    }
                    updateStep = list.get(i + 1);
                    updateStep.setSort(sort);
                    taskStep.setSort(++sort);
                    i++;
                    sort++;
                }
            } else {
                taskStep.setSort(sort++);
            }
        }
        this.updateBatchById(list);
        return this.listByTaskId(vio.getTaskId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<UserTaskStepPo> delTaskStep(UserTaskDelVio vio) {
        List<AppUserTaskStep> list = this.listTbByTaskId(vio.getTaskId());
        long sort = 1L;
        AppUserTaskStep del = null;
        for (AppUserTaskStep userTaskStep : list) {
            if (userTaskStep.getId().equals(vio.getStepId())) {
                // 删除
                del = userTaskStep;
                this.removeById(userTaskStep.getId());
                continue;
            }
            userTaskStep.setSort(sort++);
        }
        if (this.updateBatchById(list) && !ObjectUtils.isEmpty(del)) {
            // 删除成功，删除文件实体
            switch (del.getType()) {
                case "2":
                    // 图文说明
                case "3":
                    // 传二维码
                case "5":
                    // 收集截图
                    AppFileUtil.delFileAndParentNullFileBySrc(del.getImg());
                    break;
                default:
                    break;
            }
        }
        return this.listByTaskId(vio.getTaskId());
    }

    @Override
    public void taskReleaseCheck(Long taskId) {
        if (ObjectUtils.isEmpty(taskId)) {
            throw new RuntimeException("任务id不能为空");
        }
        LambdaQueryWrapper<AppUserTaskStep> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserTaskStep::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(AppUserTaskStep::getTaskId, taskId);
        // 任务发布必须要有一个“收集信息”或者“收集截图”类型
        lamQ.and(a -> a.eq(AppUserTaskStep::getType, "5").or().eq(AppUserTaskStep::getType, "6"));
        if (this.count(lamQ) <= 0) {
            throw new RuntimeException("任务步骤必须包含“收集信息”或“收集截图”");
        }
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppUserTaskStep> getLamQ() {
        LambdaQueryWrapper<AppUserTaskStep> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppUserTaskStep::getCreateTime);
        return lamQ;
    }

    /**
     * 获取指定任务步骤的最大排序
     *
     * @param taskId 任务id
     * @return 最大排序
     */
    private Long getMaxSortByTaskId(Long taskId) {
        if (ObjectUtils.isEmpty(taskId)) {
            return 0L;
        }
        LambdaQueryWrapper<AppUserTaskStep> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserTaskStep::getTaskId, taskId);
        lamQ.orderByDesc(AppUserTaskStep::getSort);
        lamQ.select(AppUserTaskStep::getSort);
        lamQ.last("limit 1");
        List<AppUserTaskStep> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return 0L;
        }
        return list.get(0).getSort();
    }

}
