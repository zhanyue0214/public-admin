package com.ruoyi.app4GameTrial.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.App4PublicUtils;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.po.app.user.UserGetBalancePo;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestReturnPo;
import com.ruoyi.app.po.app.user.UserWithdrawalRequestVio;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4User;
import com.ruoyi.app4GameTrial.domain.App4UserBalanceLog;
import com.ruoyi.app4GameTrial.domain.App4UserRealName;
import com.ruoyi.app4GameTrial.domain.App4WithdrawalRules;
import com.ruoyi.app4GameTrial.mapper.App4UserMapper;
import com.ruoyi.app4GameTrial.po.user.App4LoginPo;
import com.ruoyi.app4GameTrial.service.IApp4PaymentRecordService;
import com.ruoyi.app4GameTrial.service.IApp4UserBalanceLogService;
import com.ruoyi.app4GameTrial.service.IApp4UserRealNameService;
import com.ruoyi.app4GameTrial.service.IApp4UserService;
import com.ruoyi.app4GameTrial.service.IApp4WithdrawalRulesService;
import com.ruoyi.app4GameTrial.vio.login.App4LoginVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.core.domain.model.LoginAppUser;
import com.ruoyi.common.core.domain.model.app.AppUserLoginPo;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.sign.Md5Utils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.framework.web.service.AppTokenService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * 用户Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-16
 */
@Service
public class App4UserServiceImpl extends ServiceImpl<App4UserMapper, App4User> implements IApp4UserService {

    @Resource
    private AppTokenService appTokenService;
    @Resource
    private IApp4UserBalanceLogService app4UserBalanceLogService;
    @Resource
    private IApp4UserRealNameService app4UserRealNameService;
    @Resource
    private IApp4WithdrawalRulesService app4WithdrawalRulesService;
    @Resource
    private IAppAppletService appAppletService;
    @Resource
    private IApp4PaymentRecordService app4PaymentRecordService;

    /**
     * 查询用户
     *
     * @param id 用户主键
     * @return 用户
     */
    @Override
    public App4User selectApp4UserById(String id) {
        return this.getMesById(id);
    }

    /**
     * 查询用户列表
     *
     * @param app4User 用户
     * @return 用户
     */
    @Override
    public List<App4User> selectApp4UserList(App4User app4User) {
        return this.getBaseMapper().selectApp4UserList(app4User);
    }

    /**
     * 新增用户
     *
     * @param app4User 用户
     * @return 结果
     */
    @Override
    public boolean insertApp4User(App4User app4User) {
        return this.save(app4User);
    }

    /**
     * 修改用户
     *
     * @param app4User 用户
     * @return 结果
     */
    @Override
    public boolean updateApp4User(App4User app4User) {
        return this.updateById(app4User);
    }

    /**
     * 根据id获取数据
     *
     * @param id 用户主键
     * @return 用户
     */
    @Override
    public App4User getMesById(String id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App4User byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(String[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<App4User> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(App4User::getId, vio.getId());
        lamU.set(App4User::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    public App4LoginPo loginByPhoneAndPwd(String phone, String pwd) {
        if (StringUtils.isEmpty(phone) || StringUtils.isEmpty(pwd)) {
            throw new RuntimeException("登录失败，参数不完整");
        }
        LambdaQueryWrapper<App4User> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4User::getPhone, phone);
        lamQ.eq(App4User::getPwd, Md5Utils.hash(pwd));
        List<App4User> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("登录失败：账号或密码有误");
        }
        return this.loginReturnPo(list.get(0));
    }

    @Override
    public App4LoginPo loginByIdAndCode(Long id, String code) {
        if (ObjectUtils.isEmpty(id) || StringUtils.isEmpty(code)) {
            throw new RuntimeException("登录失败，参数不完整");
        }
        LambdaQueryWrapper<App4User> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4User::getId, id);
        lamQ.eq(App4User::getPwdTemporary, code);
        List<App4User> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("登录已过期");
        }
        return this.loginReturnPo(list.get(0));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean register(App4LoginVio vio) {
        App4User mesByPhone = this.getMesByPhone(vio.getPhone());
        if (!ObjectUtils.isEmpty(mesByPhone)) {
            throw new RuntimeException("当前手机号已被注册");
        }
        App4User app4User = new App4User();
        app4User.setPhone(vio.getPhone());
        app4User.setPwd(Md5Utils.hash(vio.getPwd()));
        app4User.setUserName("新用户");
        app4User.setBalance(BigDecimal.ZERO);
        app4User.setStatus(AppConst.STATUS_TRUE);
        return this.save(app4User);
    }

    @Override
    public UserGetBalancePo getBalance() {
        String userTbId = UserUtil.appGetLoginId();
        App4User user = this.getMesById(userTbId);
        BigDecimal accumulatedWithdrawalByUserTbId = this.app4UserBalanceLogService.getAccumulatedWithdrawalByUserTbId(userTbId);
        // 打款金额为记录变更表的变更金额 * -1
        return new UserGetBalancePo(user.getBalance(), accumulatedWithdrawalByUserTbId.negate());
    }

    @Override
    public LabelValueMapListPo getUserAmountTypeMes() {
        return App4PublicUtils.getUpdateUserAmountTypeMes();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserWithdrawalRequestReturnPo withdrawalRequest(UserWithdrawalRequestVio vio) {
        // 判断当前用户实名认证是否通过
        String realNameStatus = this.app4UserRealNameService.getRealNameStatus();
        if (!AppConst.USER_BALANCE_LOG_STATUS_1.equals(realNameStatus)) {
            throw new RuntimeException("请先完成实名认证后再提现");
        }
        return this.withdrawalRequest2(vio);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserWithdrawalRequestReturnPo withdrawalRequest2(UserWithdrawalRequestVio vio) {
        // 获取提现规则
        App4WithdrawalRules withdrawalRules = this.app4WithdrawalRulesService.getMesById(vio.getId());
        // 获取当前登录用户
        String userTbId = UserUtil.appGetLoginId();
        App4User appUser = this.getMesById(userTbId);
        // 用户当前完成的总任务数
        Long taskCount = this.app4UserBalanceLogService.countTaskSuccessByUserId(userTbId);
        if (withdrawalRules.getTaskCount() > taskCount) {
            throw new RuntimeException("任务完成数未达标，还需要完成次数：" + (withdrawalRules.getTaskCount() - taskCount));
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
        if (!this.updateById(appUser)) {
            throw new RuntimeException("提现申请失败，请稍后再试");
        }
        // 检查今天是否已经有审核通过或待审核中的提现记录，有则报错
//        this.appUserBalanceLogService.checkUserWithdrawalToday(appUser.getId(), withdrawalRules.getId());
        // 记录余额变动日志
        // 判断是否开启提现审核
        boolean needsReview = AppConst.STATUS_TRUE.equals(withdrawalRules.getReviewStatus());
        // 无提现记录，允许提现
        App4UserBalanceLog log = new App4UserBalanceLog();
        log.setUserTbId(userTbId);
        log.setBalanceBefore(before);
        log.setBalanceAfter(after);
        log.setBalanceChange(deductedAmount);
        log.setNeedReviewStatus(needsReview ? AppConst.STATUS_TRUE : AppConst.STATUS_FALSE);
        log.setType(AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_2);
        // 状态默认为待审核
        log.setStatus(AppConst.USER_BALANCE_LOG_STATUS_0);
        log.setWithdrawalRulesId(withdrawalRules.getId());
        if (this.app4UserBalanceLogService.save(log) && !needsReview) {
            // 保存成功，且不需要审核，直接打款
            // 前往打款与记录打款记录
            AlipayFundTransUniTransferReturnPo returnPo = this.app4PaymentRecordService.transferFundsByUserBalanceLog(log, appUser);
            if (!returnPo.isSuccess()) {
                //手工回滚异常
                TransactionAspectSupport.currentTransactionStatus().rollbackToSavepoint(savePoint);
//                // 打款失败，修改余额变动日志状态为待打款
//                log.setStatus(AppConst.USER_BALANCE_LOG_STATUS_0);
//                this.appUserBalanceLogService.updateById(log);
                // 记录打款失败原因
                this.app4PaymentRecordService.saveErrLog(log, returnPo);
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

    private App4LoginPo loginReturnPo(App4User app4User) {
        if (ObjectUtils.isEmpty(app4User) || ObjectUtils.isEmpty(app4User.getId())) {
            throw new RuntimeException("参数不完整");
        }
        app4User.setPwdTemporary(IdUtils.simpleUUID());
        this.updateById(app4User);
        App4LoginPo po = new App4LoginPo();
        BeanUtils.copyProperties(app4User, po);
        po.setCode(app4User.getPwdTemporary());
        // 实名状态
        App4UserRealName app4UserRealName = this.app4UserRealNameService.getRealNameByUserTbId(String.valueOf(app4User.getId()));
        po.setRealNameStatus(app4UserRealName.getStatus());
        // token设置
        AppUserLoginPo loginPo = new AppUserLoginPo();
        String userId = String.valueOf(app4User.getId());
        loginPo.setUserId(userId);
        po.setToken(appTokenService.createAppToken(new LoginAppUser(userId, loginPo)));
        return po;
    }

    private App4User getMesByPhone(String phone) {
        if (StringUtils.isEmpty(phone)) {
            throw new RuntimeException("手机号不能为空");
        }
        LambdaQueryWrapper<App4User> lamQ = getLamQ();
        lamQ.eq(App4User::getPhone, phone);
        List<App4User> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        return list.get(0);
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<App4User> getLamQ() {
        LambdaQueryWrapper<App4User> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(App4User::getCreateTime);
        return lamQ;
    }

}
