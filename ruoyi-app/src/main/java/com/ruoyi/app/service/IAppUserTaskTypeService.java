package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserTaskType;
import com.ruoyi.app.po.redis.taskType.RedisTaskTypePo;
import com.ruoyi.app.vio.UpdateStatusVio;

import java.util.List;

/**
 * 任务类型Service接口
 *
 * @author ruoyi
 * @date 2025-10-01
 */
public interface IAppUserTaskTypeService extends IService<AppUserTaskType> {
    /**
     * 查询任务类型
     *
     * @param id 任务类型主键
     * @return 任务类型
     */
    public AppUserTaskType selectAppTaskTypeById(Long id);

    /**
     * 查询任务类型列表
     *
     * @param appTaskType 任务类型
     * @return 任务类型集合
     */
    public List<AppUserTaskType> selectAppTaskTypeList(AppUserTaskType appTaskType);

    /**
     * 新增任务类型
     *
     * @param appTaskType 任务类型
     * @return 结果
     */
    public boolean insertAppTaskType(AppUserTaskType appTaskType);

    /**
     * 修改任务类型
     *
     * @param appTaskType 任务类型
     * @return 结果
     */
    public boolean updateAppTaskType(AppUserTaskType appTaskType);

    /**
     * 根据id获取数据
     *
     * @param id 任务类型主键
     * @return 任务类型
     */
    public AppUserTaskType getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的任务类型主键集合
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
     * 删除缓存信息
     */
    void delRedis();

    /**
     * 获取所有状态正常的列表
     *
     * @return 列表
     */
    List<RedisTaskTypePo> listAllByRedis();

}
