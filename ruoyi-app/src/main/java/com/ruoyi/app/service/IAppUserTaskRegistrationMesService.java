package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserTaskRegistrationMes;

import java.util.List;

/**
 * 高佣任务用户提交内容Service接口
 *
 * @author ruoyi
 * @date 2025-10-10
 */
public interface IAppUserTaskRegistrationMesService extends IService<AppUserTaskRegistrationMes> {
    /**
     * 查询高佣任务用户提交内容
     *
     * @param id 高佣任务用户提交内容主键
     * @return 高佣任务用户提交内容
     */
    public AppUserTaskRegistrationMes selectAppUserTaskRegistrationMesById(Long id);

    /**
     * 查询高佣任务用户提交内容列表
     *
     * @param appUserTaskRegistrationMes 高佣任务用户提交内容
     * @return 高佣任务用户提交内容集合
     */
    public List<AppUserTaskRegistrationMes> selectAppUserTaskRegistrationMesList(AppUserTaskRegistrationMes appUserTaskRegistrationMes);

    /**
     * 新增高佣任务用户提交内容
     *
     * @param appUserTaskRegistrationMes 高佣任务用户提交内容
     * @return 结果
     */
    public boolean insertAppUserTaskRegistrationMes(AppUserTaskRegistrationMes appUserTaskRegistrationMes);

    /**
     * 修改高佣任务用户提交内容
     *
     * @param appUserTaskRegistrationMes 高佣任务用户提交内容
     * @return 结果
     */
    public boolean updateAppUserTaskRegistrationMes(AppUserTaskRegistrationMes appUserTaskRegistrationMes);

    /**
     * 根据id获取数据
     *
     * @param id 高佣任务用户提交内容主键
     * @return 高佣任务用户提交内容
     */
    public AppUserTaskRegistrationMes getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的高佣任务用户提交内容主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

}
