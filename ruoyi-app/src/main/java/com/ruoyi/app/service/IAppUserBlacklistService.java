package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserBlacklist;
import com.ruoyi.app.po.app.userBlacklist.AppUserBlacklistCheckPo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBlacklist.AppUserBlacklistAddVio;

import java.util.List;

/**
 * 用户黑名单Service接口
 *
 * @author ruoyi
 * @date 2025-11-04
 */
public interface IAppUserBlacklistService extends IService<AppUserBlacklist> {
    /**
     * 查询用户黑名单
     *
     * @param id 用户黑名单主键
     * @return 用户黑名单
     */
    public AppUserBlacklist selectAppUserBlacklistById(Long id);

    /**
     * 查询用户黑名单列表
     *
     * @param appUserBlacklist 用户黑名单
     * @return 用户黑名单集合
     */
    public List<AppUserBlacklist> selectAppUserBlacklistList(AppUserBlacklist appUserBlacklist);

    /**
     * 新增用户黑名单
     *
     * @param vio 用户黑名单
     * @return 结果
     */
    public boolean insertAppUserBlacklist(AppUserBlacklistAddVio vio);

    /**
     * 修改用户黑名单
     *
     * @param appUserBlacklist 用户黑名单
     * @return 结果
     */
    public boolean updateAppUserBlacklist(AppUserBlacklist appUserBlacklist);

    /**
     * 根据id获取数据
     *
     * @param id 用户黑名单主键
     * @return 用户黑名单
     */
    public AppUserBlacklist getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的用户黑名单主键集合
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
     * 校验userId或openId是否存在
     *
     * @param checkPo 查询条件
     * @return 是否存在
     */
    boolean checkByUserIdOrOpenId(AppUserBlacklistCheckPo checkPo);

    /**
     * 登录校验账号是否是黑名单，是的话抛出异常
     *
     * @param checkPo 查询条件
     */
    void loginCheckByUserIdOrOpenId(AppUserBlacklistCheckPo checkPo);

}
