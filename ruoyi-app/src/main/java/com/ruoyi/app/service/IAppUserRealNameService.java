package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserRealName;
import com.ruoyi.app.po.app.userRealName.AppUserRealNameGetPo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app.vio.app.userRealName.AppUserRealNameUpdateVio;

import java.util.List;

/**
 * 用户实名Service接口
 *
 * @author ruoyi
 * @date 2025-10-25
 */
public interface IAppUserRealNameService extends IService<AppUserRealName> {
    /**
     * 查询用户实名
     *
     * @param id 用户实名主键
     * @return 用户实名
     */
    public AppUserRealName selectAppUserRealNameById(Long id);

    /**
     * 查询用户实名列表
     *
     * @param appUserRealName 用户实名
     * @return 用户实名集合
     */
    public List<AppUserRealName> selectAppUserRealNameList(AppUserRealName appUserRealName);

    /**
     * 新增用户实名
     *
     * @param appUserRealName 用户实名
     * @return 结果
     */
    public boolean insertAppUserRealName(AppUserRealName appUserRealName);

    /**
     * 修改用户实名
     *
     * @param appUserRealName 用户实名
     * @return 结果
     */
    public boolean updateAppUserRealName(AppUserRealName appUserRealName);

    /**
     * 根据id获取数据
     *
     * @param id 用户实名主键
     * @return 用户实名
     */
    public AppUserRealName getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的用户实名主键集合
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
     * 获取用户实名认证状态，为空返回未实名
     *
     * @param userTbId 用户表
     * @return 实名状态
     */
    String getRealNameStatusByUserTbId(String userTbId);

    /**
     * 获取当前用户的实名信息
     *
     * @param userTbId 用户表id
     * @return 实名信息
     */
    AppUserRealName getRealNameByUserTbId(String userTbId);

    /**
     * 修改用户实名信息
     *
     * @param vio 实名信息
     * @return 实名状态
     */
    String saveRealName(AppUserRealNameUpdateVio vio);

    /**
     * 查看用户实名信息（脱敏）
     *
     * @return 实名信息
     */
    AppUserRealNameGetPo getRealName();

    /**
     * 审核通过
     */
    boolean reviewPass(GetByIdVio vio);

    /**
     * 审核驳回
     */
    boolean reviewReject(UserBalanceLogReviewPassVio vio);

    /**
     * 查看用户实名状态
     *
     * @return 状态
     */
    String getRealNameStatus();

}
