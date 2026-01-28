package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUser;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.alipay.AlipayLoginPo;
import com.ruoyi.app.po.app.login.UserEncryptionPo;
import com.ruoyi.app.po.app.user.App2InitUserMesPo;
import com.ruoyi.app.po.app.user.UserGetAlipayLoginIdMesPo;
import com.ruoyi.app.po.app.user.UserGetBalancePo;
import com.ruoyi.app.po.app.user.UserUpdateAvatarVio;
import com.ruoyi.app.po.app.user.UserUpdateNameVio;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestReturnPo;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestVio;
import com.ruoyi.app.po.app.user.userPageSelectPo;
import com.ruoyi.app.vio.UpdateStatusStrVio;
import com.ruoyi.app.vio.app.user.UserRelPhoneNumberVio;
import com.ruoyi.app.vio.user.UserUpdateVio;

import java.math.BigDecimal;
import java.util.List;

/**
 * 用户Service接口
 *
 * @author ruoyi
 * @date 2025-04-17
 */
public interface IAppUserService extends IService<AppUser> {

    /**
     * 查询用户列表
     *
     * @param appUser 用户
     * @return 用户集合
     */
    public List<userPageSelectPo> selectAppUserList(AppUser appUser);

    /**
     * 新增用户
     *
     * @param appUser 用户
     * @return 结果
     */
    public boolean insertAppUser(AppUser appUser);

    /**
     * 修改用户
     *
     * @param vio 用户
     * @return 结果
     */
    public boolean updateAppUser(UserUpdateVio vio);

    /**
     * 根据id获取数据
     *
     * @param id 用户主键
     * @return 用户
     */
    public AppUser getMesById(String id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的用户主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 修改状态
     *
     * @param vio 修改内容
     * @return 结果
     */
    boolean updateStatus(UpdateStatusStrVio vio);

//    /**
//     * 根据userId获取对象，不存在则新增
//     *
//     * @param po 登陆信息
//     * @return 对象
//     */
//    AppUser getOrCreateByUserId(LoginByUserIdPo po);

    /**
     * 校验名称是否可用
     *
     * @param name 名称
     * @return 名称是否可用
     */
    boolean checkNameAvailable(String name);

    UserEncryptionPo loginByLoginPo(AlipayLoginPo loginPo);

    /**
     * 修改用户余额
     *
     * @param userTbId     用户表id
     * @param changeAmount 变更的金额
     * @param addType      增加类型
     * @param taskId       任务id
     * @param isGameTask   是否为游戏任务
     * @return 修改后的余额
     */
    BigDecimal addBalanceWhenTask(String userTbId, BigDecimal changeAmount, String addType, String taskId, Boolean isGameTask);
    BigDecimal addBalanceWhenTask(String userTbId, BigDecimal changeAmount, String addType, String taskId);

    /**
     * 提现申请
     *
     * @param vio 提现表id
     * @return 结果
     */
    UserWithdrawalRequestReturnPo withdrawalRequest(UserWithdrawalRequestVio vio);

    /**
     * 财神小程序提现申请
     *
     * @param vio
     * @return
     */
    UserWithdrawalRequestReturnPo withdrawalRequest2(UserWithdrawalRequestVio vio);

    /**
     * 根据appId与userId获取数据
     *
     * @param appId  appId
     * @param userId userId
     * @return 用户数据
     */
    AppUser getByAppIdAndUserId(String appId, String userId);

    /**
     * 校验当前用户是否是vip，不是则抛出异常
     */
    void checkLoginIdVipStatus();

    /**
     * 修改用户头像
     *
     * @param vio 头像
     * @return 用户信息
     */
    UserEncryptionPo updateAvatar(UserUpdateAvatarVio vio);

    /**
     * 修改昵称
     *
     * @param vio 昵称
     * @return 用户信息
     */
    UserEncryptionPo updateName(UserUpdateNameVio vio);

    /**
     * 获取用户余额变更类型
     *
     * @return 信息
     */
    LabelValueMapListPo getUserAmountTypeMes();

    /**
     * 获取支付宝登录号信息
     *
     * @return 支付宝登录号信息
     */
    UserGetAlipayLoginIdMesPo getAlipayLoginIdMes();

    /**
     * 获取用户余额
     *
     * @return 用户余额
     */
    UserGetBalancePo getBalance();

    /**
     * 关联手机号
     *
     * @param vio 加密信息
     * @return 结果
     */
    Boolean relPhoneNumber(UserRelPhoneNumberVio vio);

    /**
     * 财神小程序更新用户信息
     *
     * @return 用户信息
     */
    App2InitUserMesPo app2InitUserMes();
}
