package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app4GameTrial.domain.App4UserRealName;
import com.ruoyi.app4GameTrial.po.userRealName.App4UserRealNameGetPo;
import com.ruoyi.app4GameTrial.vio.userRealName.App4UserRealNameUpdateVio;

import java.util.List;

/**
 * 用户实名Service接口
 *
 * @author ruoyi
 * @date 2025-11-25
 */
public interface IApp4UserRealNameService extends IService<App4UserRealName> {
    /**
     * 查询用户实名
     *
     * @param id 用户实名主键
     * @return 用户实名
     */
    public App4UserRealName selectApp4UserRealNameById(Long id);

    /**
     * 查询用户实名列表
     *
     * @param app4UserRealName 用户实名
     * @return 用户实名集合
     */
    public List<App4UserRealName> selectApp4UserRealNameList(App4UserRealName app4UserRealName);

    /**
     * 新增用户实名
     *
     * @param app4UserRealName 用户实名
     * @return 结果
     */
    public boolean insertApp4UserRealName(App4UserRealName app4UserRealName);

    /**
     * 修改用户实名
     *
     * @param app4UserRealName 用户实名
     * @return 结果
     */
    public boolean updateApp4UserRealName(App4UserRealName app4UserRealName);

    /**
     * 根据id获取数据
     *
     * @param id 用户实名主键
     * @return 用户实名
     */
    public App4UserRealName getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的用户实名主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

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
    App4UserRealName getRealNameByUserTbId(String userTbId);


    /**
     * 查看用户实名信息（脱敏）
     *
     * @return 实名信息
     */
    App4UserRealNameGetPo getRealName();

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

    /**
     * 修改用户实名信息
     *
     * @param vio 实名信息
     * @return 实名状态
     */
    String saveRealName(App4UserRealNameUpdateVio vio);

}
