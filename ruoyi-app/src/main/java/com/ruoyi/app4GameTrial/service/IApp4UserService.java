package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.user.UserGetBalancePo;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestReturnPo;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4User;
import com.ruoyi.app4GameTrial.po.user.App4LoginPo;
import com.ruoyi.app4GameTrial.vio.login.App4LoginVio;

import java.util.List;

/**
 * 用户Service接口
 *
 * @author ruoyi
 * @date 2025-11-16
 */
public interface IApp4UserService extends IService<App4User> {
    /**
     * 查询用户
     *
     * @param id 用户主键
     * @return 用户
     */
    public App4User selectApp4UserById(String id);

    /**
     * 查询用户列表
     *
     * @param app4User 用户
     * @return 用户集合
     */
    public List<App4User> selectApp4UserList(App4User app4User);

    /**
     * 新增用户
     *
     * @param app4User 用户
     * @return 结果
     */
    public boolean insertApp4User(App4User app4User);

    /**
     * 修改用户
     *
     * @param app4User 用户
     * @return 结果
     */
    public boolean updateApp4User(App4User app4User);

    /**
     * 根据id获取数据
     *
     * @param id 用户主键
     * @return 用户
     */
    public App4User getMesById(String id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的用户主键集合
     * @return 结果
     */
    public boolean deleteByIds(String[] ids);

    /**
     * 修改状态
     *
     * @param vio 修改内容
     * @return 结果
     */
    boolean updateStatus(UpdateStatusVio vio);

    /**
     * 手机号密码登录
     *
     * @param phone 手机号
     * @param pwd   密码
     * @return 用户信息
     */
    App4LoginPo loginByPhoneAndPwd(String phone, String pwd);

    /**
     * 缓存登录
     *
     * @param id   用户表id
     * @param code 验证码
     * @return 用户信息
     */
    App4LoginPo loginByIdAndCode(Long id, String code);

    /**
     * 注册用户
     */
    boolean register(App4LoginVio vio);

    /**
     * 获取用户余额
     *
     * @return 用户余额
     */
    UserGetBalancePo getBalance();

    /**
     * 获取用户余额变更类型
     *
     * @return 信息
     */
    LabelValueMapListPo getUserAmountTypeMes();

    /**
     * 提现申请（需实名）
     *
     * @param vio 表单内容
     * @return 结果
     */
    UserWithdrawalRequestReturnPo withdrawalRequest(UserWithdrawalRequestVio vio);

    /**
     * 提现申请（无需实名）
     *
     * @param vio 表单内容
     * @return 结果
     */
    UserWithdrawalRequestReturnPo withdrawalRequest2(UserWithdrawalRequestVio vio);
}
