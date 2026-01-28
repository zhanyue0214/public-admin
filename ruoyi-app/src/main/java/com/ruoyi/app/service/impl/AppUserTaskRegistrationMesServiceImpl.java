package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppUserTaskRegistrationMes;
import com.ruoyi.app.mapper.AppUserTaskRegistrationMesMapper;
import com.ruoyi.app.service.IAppUserTaskRegistrationMesService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 高佣任务用户提交内容Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-10
 */
@Service
public class AppUserTaskRegistrationMesServiceImpl extends ServiceImpl<AppUserTaskRegistrationMesMapper, AppUserTaskRegistrationMes> implements IAppUserTaskRegistrationMesService {

    /**
     * 查询高佣任务用户提交内容
     *
     * @param id 高佣任务用户提交内容主键
     * @return 高佣任务用户提交内容
     */
    @Override
    public AppUserTaskRegistrationMes selectAppUserTaskRegistrationMesById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询高佣任务用户提交内容列表
     *
     * @param appUserTaskRegistrationMes 高佣任务用户提交内容
     * @return 高佣任务用户提交内容
     */
    @Override
    public List<AppUserTaskRegistrationMes> selectAppUserTaskRegistrationMesList(AppUserTaskRegistrationMes appUserTaskRegistrationMes) {
        return this.getBaseMapper().selectAppUserTaskRegistrationMesList(appUserTaskRegistrationMes);
    }

    /**
     * 新增高佣任务用户提交内容
     *
     * @param appUserTaskRegistrationMes 高佣任务用户提交内容
     * @return 结果
     */
    @Override
    public boolean insertAppUserTaskRegistrationMes(AppUserTaskRegistrationMes appUserTaskRegistrationMes) {
        return this.save(appUserTaskRegistrationMes);
    }

    /**
     * 修改高佣任务用户提交内容
     *
     * @param appUserTaskRegistrationMes 高佣任务用户提交内容
     * @return 结果
     */
    @Override
    public boolean updateAppUserTaskRegistrationMes(AppUserTaskRegistrationMes appUserTaskRegistrationMes) {
        return this.updateById(appUserTaskRegistrationMes);
    }

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务用户提交内容主键
     * @return 高佣任务用户提交内容
     */
    @Override
    public AppUserTaskRegistrationMes getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUserTaskRegistrationMes byId = this.getById(id);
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

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppUserTaskRegistrationMes> getLamQ() {
        LambdaQueryWrapper<AppUserTaskRegistrationMes> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppUserTaskRegistrationMes::getCreateTime);
        return lamQ;
    }

}
