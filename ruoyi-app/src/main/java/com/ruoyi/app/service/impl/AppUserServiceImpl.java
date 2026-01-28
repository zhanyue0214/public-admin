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
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.domain.AppUser;
import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.domain.AppWithdrawalRules;
import com.ruoyi.app.mapper.AppUserMapper;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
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
import com.ruoyi.app.po.app.userBlacklist.AppUserBlacklistCheckPo;
import com.ruoyi.app.service.IAliPayService;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.service.IAppPaymentRecordService;
import com.ruoyi.app.service.IAppUserBalanceLogService;
import com.ruoyi.app.service.IAppUserBlacklistService;
import com.ruoyi.app.service.IAppUserIdService;
import com.ruoyi.app.service.IAppUserRealNameService;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.service.IAppWithdrawalRulesService;
import com.ruoyi.app.vio.UpdateStatusStrVio;
import com.ruoyi.app.vio.app.user.UserRelPhoneNumberVio;
import com.ruoyi.app.vio.user.UserUpdateVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.core.domain.model.LoginAppUser;
import com.ruoyi.common.core.domain.model.app.AppUserLoginPo;
import com.ruoyi.framework.web.service.AppTokenService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 用户Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-17
 */
@Service
public class AppUserServiceImpl extends ServiceImpl<AppUserMapper, AppUser> implements IAppUserService {

    @Value("${cjx.is-test}")
    private Boolean isTest;
    @Resource
    private AppTokenService appTokenService;
    @Autowired
    private IAppUserBalanceLogService appUserBalanceLogService;
    @Autowired
    private IAppWithdrawalRulesService appWithdrawalRulesService;
    @Autowired
    private IAppConfigService appConfigService;
    @Autowired
    private IAppPaymentRecordService appPaymentRecordService;
    @Autowired
    private IAppUserIdService appUserIdService;
    @Autowired
    private IAliPayService aliPayService;
    @Autowired
    private IAppUserRealNameService appUserRealNameService;
    @Autowired
    private IAppAppletService appAppletService;
    @Autowired
    private IAppUserBlacklistService appUserBlacklistService;

    /**
     * 查询用户列表
     *
     * @param appUser 用户
     * @return 用户
     */
    @Override
    public List<userPageSelectPo> selectAppUserList(AppUser appUser) {
        // 查询分页信息
        List<userPageSelectPo> list = this.getBaseMapper().selectAppUserList(appUser);
        if (CollectionUtils.isEmpty(list)) {
            return list;
        }
        List<String> userTbIdList = new ArrayList<>();
        for (userPageSelectPo userPageSelectPo : list) {
            userTbIdList.add(userPageSelectPo.getId());
        }
        // 获取累计提现金额
        Map<String, BigDecimal> accumulatedWithdrawalMapByUserTbId = this.appUserBalanceLogService.getAccumulatedWithdrawalMapByUserTbId(userTbIdList);
        for (userPageSelectPo userPageSelectPo : list) {
            BigDecimal bigDecimal = accumulatedWithdrawalMapByUserTbId.get(userPageSelectPo.getId());
            if (ObjectUtils.isEmpty(bigDecimal)) {
                bigDecimal = BigDecimal.ZERO;
            } else {
                bigDecimal = bigDecimal.negate();
            }
            userPageSelectPo.setAccumulatedWithdrawal(bigDecimal);
        }
        return list;
    }

    /**
     * 新增用户
     *
     * @param appUser 用户
     * @return 结果
     */
    @Override
    public boolean insertAppUser(AppUser appUser) {
        return this.save(appUser);
    }

    /**
     * 修改用户
     *
     * @param vio 用户
     * @return 结果
     */
    @Override
    public boolean updateAppUser(UserUpdateVio vio) {
        AppUser appUser = this.getMesById(vio.getId());
        BeanUtils.copyProperties(vio, appUser);
        return this.updateById(appUser);
    }

    /**
     * 根据id获取数据
     *
     * @param id 用户主键
     * @return 用户
     */
    @Override
    public AppUser getMesById(String id) {
        if (StringUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUser byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusStrVio vio) {
        String type = vio.getType();
        if (StringUtils.isEmpty(type)) {
            throw new RuntimeException("参数错误");
        }
        LambdaUpdateWrapper<AppUser> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppUser::getId, vio.getId());
        switch (type) {
            case "1":
                lamU.set(AppUser::getStatus, vio.getStatus());
                break;
            case "2":
                lamU.set(AppUser::getVipStatus, vio.getStatus());
                break;
            default:
                throw new RuntimeException("参数错误");
        }
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    private AppUser getOrCreateByUserId(AlipayLoginPo loginPo) {
        String openid = loginPo.getOpenid();
        String userId = loginPo.getUserId();
        String appId = loginPo.getAppId();
        LambdaQueryWrapper<AppUser> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUser::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(AppUser::getAppId, appId);
        switch (loginPo.getLoginType()) {
            case AppConst.APP_USER_LOGIN_TYPE_1:
                this.appUserBlacklistService.loginCheckByUserIdOrOpenId(new AppUserBlacklistCheckPo(appId, openid));
                lamQ.eq(AppUser::getOpenid, openid);
                break;
            case AppConst.APP_USER_LOGIN_TYPE_2:
                this.appUserBlacklistService.loginCheckByUserIdOrOpenId(new AppUserBlacklistCheckPo(userId));
                lamQ.eq(AppUser::getUserId, userId);
                break;
            default:
                throw new RuntimeException("登录类型有误:" + loginPo.getLoginType());
        }

        List<AppUser> list = this.list(lamQ);
        AppUser appUser;
        if (CollectionUtils.isEmpty(list)) {
            // 不存在
            appUser = new AppUser();
            String newId = this.appUserIdService.createUserId();
            appUser.setId(newId);
            appUser.setLoginType(loginPo.getLoginType());
            appUser.setOpenid(openid);
            appUser.setUserId(userId);
            appUser.setAppId(appId);
            appUser.setUserName("用户" + newId);
            appUser.setStatus(AppConst.STATUS_TRUE);
            appUser.setBalance(new BigDecimal(0));
//            appUser.setAccumulatedWithdrawal(new BigDecimal(0));
            if (!this.save(appUser)) {
                throw new RuntimeException("初始化用户信息失败");
            }
        } else {
            appUser = list.get(0);
//            this.updateById(appUser);
        }
        return appUser;
    }

    @Override
    public boolean checkNameAvailable(String name) {
        if (StringUtils.isEmpty(name)) {
            throw new RuntimeException("名称不能为空");
        }
        LambdaQueryWrapper<AppUser> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUser::getUserName, name);
        long count = this.count(lamQ);
        return count == 0;
    }

    @Override
    public UserEncryptionPo loginByLoginPo(AlipayLoginPo loginPo) {
        AppUser appUser = this.getOrCreateByUserId(loginPo);
        return this.userEncryption(appUser);
    }

    @Override
    public BigDecimal addBalanceWhenTask(String userTbId, BigDecimal changeAmount, String addType, String taskId, Boolean isGameTask) {
        AppUser mesById = this.getMesById(userTbId);
        BigDecimal balance = mesById.getBalance();
        if (ObjectUtils.isEmpty(balance)) {
            balance = BigDecimal.ZERO;
        }
        if (ObjectUtils.isEmpty(changeAmount)) {
            changeAmount = BigDecimal.ZERO;
        }
        BigDecimal add = balance.add(changeAmount);
        mesById.setBalance(add);
        if (AppConst.UPDATE_USER_AMOUNT_TYPE_9.equals(addType)) {
            // 高佣任务
            Long highCommissionTask = mesById.getHighCommissionTask();
            if (ObjectUtils.isEmpty(highCommissionTask)) {
                highCommissionTask = 0L;
            }
            mesById.setHighCommissionTask(highCommissionTask + 1);
        }
        if (this.updateById(mesById)) {
            // 修改成功
            // 记录余额变动日志
            AppUserBalanceLog log = new AppUserBalanceLog();
            log.setUserTbId(mesById.getId());
            log.setBalanceBefore(balance);
            log.setBalanceChange(changeAmount);
            log.setBalanceAfter(add);
            log.setType(addType);
            log.setTaskId(taskId);
            log.setStatus(AppConst.USER_BALANCE_LOG_STATUS_1); // 任务广告奖励，直接审核通过
            log.setNeedReviewStatus(AppConst.STATUS_FALSE);
            log.setIsGameTask(isGameTask ? AppConst.STATUS_TRUE : AppConst.STATUS_FALSE);
            this.appUserBalanceLogService.save(log);
            // 返回修改后的余额
            return add;
        } else {
            // 修改失败，返回原余额
            return balance;
        }
    }

    @Override
    public BigDecimal addBalanceWhenTask(String userTbId, BigDecimal changeAmount, String addType, String taskId) {
        return this.addBalanceWhenTask(userTbId, changeAmount, addType, taskId, AppConst.STATUS_FALSE_B);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserWithdrawalRequestReturnPo withdrawalRequest(UserWithdrawalRequestVio vio) {
        // 获取提现规则
        AppWithdrawalRules withdrawalRules = this.appWithdrawalRulesService.getMesById(vio.getId());
        // 获取当前登录用户
        AppUser appUser = this.getMesById(UserUtil.appGetLoginId());
        // 获取当前小程序
        AppApplet appApplet = this.appAppletService.getLoginApplet();
        String modelType = appApplet.getModelType();
        if (StringUtils.isEmpty(modelType)) {
            modelType = AppConst.APPLET_MODEL_TYPE_1;
        }
        switch (modelType) {
            case AppConst.APPLET_MODEL_TYPE_1:
                // 有高佣任务
                // 判断用户高佣任务完成数是否达到条件
                if (withdrawalRules.getMyTaskCount() > appUser.getHighCommissionTask()) {
                    throw new RuntimeException("高佣任务完成数未达标，还需要完成次数：" + (withdrawalRules.getMyTaskCount() - appUser.getHighCommissionTask()));
                }
                break;
            case AppConst.APPLET_MODEL_TYPE_2:
                // 财神小程序
                // 今日完成游戏数
                Long todayCompleteGameTasks = this.appUserBalanceLogService.getTodayCompleteGameTasks(UserUtil.appGetLoginId());
                if (withdrawalRules.getMyTaskCount() > todayCompleteGameTasks) {
                    throw new RuntimeException("游戏任务完成数未达标，还需要完成次数：" + (withdrawalRules.getMyTaskCount() - todayCompleteGameTasks));
                }
                break;
            case AppConst.APPLET_MODEL_TYPE_3:
                // 分佣（无高佣任务版本）不做校验
                break;
            default:
                throw new RuntimeException("小程序类型有误:" + modelType);
        }
        // 判断余额是否足够
        if (appUser.getBalance().compareTo(withdrawalRules.getAmount()) < 0) {
            throw new RuntimeException("余额不足，当前余额：" + appUser.getBalance());
        }
        //设置回滚点
        Object savePoint = TransactionAspectSupport.currentTransactionStatus().createSavepoint();
        // 扣除用户余额
        BigDecimal before = appUser.getBalance();
        // 变更余额
        BigDecimal amount = withdrawalRules.getAmount();
        // 扣除金额为负数
        BigDecimal deductedAmount = amount.negate();
        BigDecimal after = before.add(deductedAmount);
        appUser.setBalance(after);
//        BigDecimal accumulatedWithdrawal = appUser.getAccumulatedWithdrawal();
//        if (ObjectUtils.isEmpty(accumulatedWithdrawal)) {
//            accumulatedWithdrawal = BigDecimal.ZERO;
//        }
//        appUser.setAccumulatedWithdrawal(accumulatedWithdrawal.add(amount));
        if (!StringUtils.isEmpty(vio.getAlipayLogonId())) {
            appUser.setAlipayLogonId(vio.getAlipayLogonId());
        }
        if (!StringUtils.isEmpty(vio.getRealName())) {
            appUser.setRealName(vio.getRealName());
        }
        if (!this.updateById(appUser)) {
            throw new RuntimeException("提现申请失败，请稍后再试");
        }
        // 检查今天是否已经有审核通过或待审核中的提现记录，有则报错
        this.appUserBalanceLogService.checkUserWithdrawalToday(appUser.getId(), withdrawalRules.getId());
        // 记录余额变动日志
        // 判断是否开启提现审核
        Boolean needsReview = this.appConfigService.checkWithdrawalReviewAmount(amount);
        // 无提现记录，允许提现
        AppUserBalanceLog log = new AppUserBalanceLog();
        log.setUserTbId(appUser.getId());
        log.setBalanceBefore(before);
        log.setBalanceAfter(after);
        log.setBalanceChange(deductedAmount);
        log.setNeedReviewStatus(needsReview ? AppConst.STATUS_TRUE : AppConst.STATUS_FALSE);
        log.setType(AppConst.UPDATE_USER_AMOUNT_TYPE_7);
        // 状态默认为待审核
        log.setStatus(AppConst.USER_BALANCE_LOG_STATUS_0);
        log.setWithdrawalRulesId(withdrawalRules.getId());
        if (this.appUserBalanceLogService.save(log) && !needsReview) {
            // 保存成功，且不需要审核，直接打款
            // 前往打款与记录打款记录
            AlipayFundTransUniTransferReturnPo returnPo = this.appPaymentRecordService.transferFundsByUserBalanceLog(log, appUser, appApplet);
            if (!returnPo.isSuccess()) {
                //手工回滚异常
                TransactionAspectSupport.currentTransactionStatus().rollbackToSavepoint(savePoint);
//                // 打款失败，修改余额变动日志状态为待打款
//                log.setStatus(AppConst.USER_BALANCE_LOG_STATUS_0);
//                this.appUserBalanceLogService.updateById(log);
                // 记录打款失败原因
                this.appPaymentRecordService.saveErrLog(log, returnPo);
                String errText;
                switch (returnPo.getResponseSubCode()) {
                    case "EXCEED_LIMIT_UNRN_DM_AMOUNT":
                    case "IDENTITY_FUND_RELATION_NOT_FOUND":
                    case "PAYEE_ACCOUNT_NOT_EXSIT":
                    case "PAYEE_ACCOUNT_STATUS_ERROR":
                    case "PAYEE_ACC_OCUPIED":
                    case "PAYEE_CERT_INFO_ERROR":
                    case "PAYEE_NOT_EXIST":
                    case "PAYEE_NOT_RELNAME_CERTIFY":
                    case "PAYEE_TRUSTEESHIP_ACC_OVER_LIMIT":
                    case "PAYEE_USERINFO_STATUS_ERROR":
                    case "PAYEE_USER_TYPE_ERROR":
                    case "PAYER_CERTIFY_CHECK_FAIL":
                    case "PAYER_NOT_EXIST":
                    case "PERMIT_CHECK_PERM_AML_CERT_EXPIRED":
                    case "PERMIT_LIMIT_PAYEE":
                    case "PERMIT_NON_BANK_LIMIT_PAYEE":
                    case "RELEASE_USER_FORBBIDEN_RECIEVE":
                        errText = returnPo.getResponseSubMes();
                        break;
                    default:
                        errText = "提现失败，请联系后台排查";
                }

                return new UserWithdrawalRequestReturnPo(AppConst.STATUS_FALSE_B, errText, before);
            }

        }
        String resMes;
        if (needsReview) {
            resMes = "申请成功，等待管理员审核";
        } else {
            resMes = "提现成功";
        }
        return new UserWithdrawalRequestReturnPo(AppConst.STATUS_TRUE_B, resMes, after);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserWithdrawalRequestReturnPo withdrawalRequest2(UserWithdrawalRequestVio vio) {
        // 判断当前用户实名认证是否通过
        String realNameStatus = this.appUserRealNameService.getRealNameStatus();
        if (!AppConst.USER_BALANCE_LOG_STATUS_1.equals(realNameStatus)) {
            throw new RuntimeException("请先完成实名认证后再提现");
        }
        return this.withdrawalRequest(vio);
    }

    @Override
    public AppUser getByAppIdAndUserId(String appId, String userId) {
        if (StringUtils.isEmpty(appId) || StringUtils.isEmpty(userId)) {
            throw new RuntimeException("获取用户失败,参数不完整");
        }
        LambdaQueryWrapper<AppUser> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUser::getAppId, appId);
        lamQ.eq(AppUser::getUserId, userId);
        lamQ.last("limit 1");
        List<AppUser> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("未找到对应用户");
        }
        return list.get(0);
    }

    @Override
    public void checkLoginIdVipStatus() {
        AppUser mesById = this.getMesById(UserUtil.appGetLoginId());
        if (!AppConst.STATUS_TRUE.equals(mesById.getVipStatus())) {
            throw new RuntimeException("您暂无该权限");
        }
    }

    @Override
    public UserEncryptionPo updateAvatar(UserUpdateAvatarVio vio) {
        AppUser user = this.getMesById(UserUtil.appGetLoginId());
        String oldImg = user.getImg();
        user.setImg(AppFileUtil.uploadFile(vio.getFile(), AppConst.FILE_SAVE_APP_USER));
        if (this.updateById(user) && !StringUtils.isEmpty(oldImg)) {
            AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
        }
        return this.userEncryption(user);
    }

    @Override
    public UserEncryptionPo updateName(UserUpdateNameVio vio) {
        AppUser user = this.getMesById(UserUtil.appGetLoginId());
        user.setUserName(vio.getName());
        this.updateById(user);
        return this.userEncryption(user);
    }

    @Override
    public LabelValueMapListPo getUserAmountTypeMes() {
        return PublicUtils.getUpdateUserAmountTypeMes();
    }

    @Override
    public UserGetAlipayLoginIdMesPo getAlipayLoginIdMes() {
        String userId = UserUtil.appGetLoginId();
        LambdaQueryWrapper<AppUser> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUser::getId, userId);
        lamQ.select(AppUser::getAlipayLogonId, AppUser::getRealName);
        List<AppUser> list = this.list(lamQ);
        UserGetAlipayLoginIdMesPo po = new UserGetAlipayLoginIdMesPo();
        try {
            AppUser appUser = list.get(0);
            // 加密真实姓名（保留姓氏，隐藏名字部分）
            String realName = appUser.getRealName();
            if (realName != null && realName.length() > 1) {
                if (realName.length() == 2) {
                    realName = realName.charAt(0) + "*";
                } else {
                    StringBuilder nameBuilder = new StringBuilder();
                    nameBuilder.append(realName.charAt(0));
                    for (int i = 1; i < realName.length() - 1; i++) {
                        nameBuilder.append("*");
                    }
                    nameBuilder.append(realName.charAt(realName.length() - 1));
                    realName = nameBuilder.toString();
                }
            }
            po.setRealName(realName);
            // 加密支付宝登录账号（手机号）- 隐藏中间5位
            String alipayLogonId = appUser.getAlipayLogonId();
            if (alipayLogonId != null && alipayLogonId.length() == 11) {
                alipayLogonId = alipayLogonId.substring(0, 3) + "*****" + alipayLogonId.substring(8);
            }
            po.setAlipayLogonId(alipayLogonId);
        } catch (Exception e) {
            return po;
        }
        return po;
    }

    @Override
    public UserGetBalancePo getBalance() {
        String userTbId = UserUtil.appGetLoginId();
        AppUser user = this.getMesById(userTbId);
        BigDecimal accumulatedWithdrawalByUserTbId = this.appUserBalanceLogService.getAccumulatedWithdrawalByUserTbId(userTbId);
        // 打款金额为记录变更表的变更金额 * -1
        return new UserGetBalancePo(user.getBalance(), accumulatedWithdrawalByUserTbId.negate());
    }

    @Override
    public Boolean relPhoneNumber(UserRelPhoneNumberVio vio) {
        String phoneNumber = this.aliPayService.getPhoneNumber(vio);
        if (!StringUtils.isEmpty(phoneNumber)) {
            AppUser mesById = this.getMesById(UserUtil.appGetLoginId());
            if (!phoneNumber.equals(mesById.getPhone())) {
                mesById.setPhone(phoneNumber);
                return this.updateById(mesById);
            }
        }
        return false;
    }

    @Override
    public App2InitUserMesPo app2InitUserMes() {
        App2InitUserMesPo po = new App2InitUserMesPo();
        po.setBalance(this.getBalance());
        po.setRealNameStatus(this.appUserRealNameService.getRealNameStatus());
        return po;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppUser> getLamQ() {
        LambdaQueryWrapper<AppUser> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppUser::getCreateTime);
        return lamQ;
    }

    /**
     * 用户登陆返回加密信息
     */
    private UserEncryptionPo userEncryption(AppUser appUser) {
        // 返回内容
        UserEncryptionPo po = new UserEncryptionPo();
        BeanUtils.copyProperties(appUser, po);
        AppUserLoginPo loginPo = new AppUserLoginPo();
        BeanUtils.copyProperties(appUser, loginPo);
        loginPo.setAppId(appUser.getAppId());
        loginPo.setUserId(appUser.getUserId());
        loginPo.setOpenid(appUser.getOpenid());
        loginPo.setLoginType(appUser.getLoginType());
        loginPo.setUserName(appUser.getUserName());
        po.setLoginType(appUser.getLoginType());
        po.setToken(appTokenService.createAppToken(new LoginAppUser(appUser.getId(), loginPo)));
        if (!StringUtils.isEmpty(po.getImg())) {
            po.setImg(this.appConfigService.getBackUrlByRedis() + po.getImg());
        }
        po.setRelPhone(!StringUtils.isEmpty(appUser.getPhone()));
        po.setRealNameStatus(this.appUserRealNameService.getRealNameStatusByUserTbId(appUser.getId()));
        return po;
    }

    /**
     * 手机号码加密
     *
     * @param phone
     * @return
     */
    private String phoneNumberEncryption(String phone) {
        return phone.substring(0, 3) + "*****" + phone.substring(8);
    }

}
