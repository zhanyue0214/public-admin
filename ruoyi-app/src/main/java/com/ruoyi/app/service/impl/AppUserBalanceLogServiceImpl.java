package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.domain.AppUser;
import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.mapper.AppUserBalanceLogMapper;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangePo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangeReturnPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogListPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogPageSelectPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogReviewPo;
import com.ruoyi.app.service.IAppPaymentRecordService;
import com.ruoyi.app.service.IAppUserBalanceLogService;
import com.ruoyi.app.service.IAppUserBlacklistService;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogBlockVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app.vio.app.userBlacklist.AppUserBlacklistAddVio;
import com.ruoyi.app.vio.userBalanceLog.UserBalanceLogListVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.core.domain.model.app.AppUserLoginPo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户余额变更Service业务层处理
 *
 * @author ruoyi
 * @date 2025-09-28
 */
@Service
public class AppUserBalanceLogServiceImpl extends ServiceImpl<AppUserBalanceLogMapper, AppUserBalanceLog> implements IAppUserBalanceLogService {

    @Lazy
    @Autowired
    private IAppUserService appUserService;
    @Lazy
    @Autowired
    private IAppPaymentRecordService appPaymentRecordService;
    @Autowired
    private IAppUserBlacklistService appUserBlacklistService;

    /**
     * 查询用户余额变更
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    @Override
    public AppUserBalanceLog selectAppUserBalanceLogById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询用户余额变更列表
     *
     * @param vio 用户余额变更
     * @return 用户余额变更
     */
    @Override
    public List<UserBalanceLogListPo> selectAppUserBalanceLogList(UserBalanceLogListVio vio) {
        this.initUserBalanceLogListVio(vio);
        return this.getBaseMapper().selectAppUserBalanceLogList(vio);
    }

    /**
     * 新增用户余额变更
     *
     * @param appUserBalanceLog 用户余额变更
     * @return 结果
     */
    @Override
    public boolean insertAppUserBalanceLog(AppUserBalanceLog appUserBalanceLog) {
        return this.save(appUserBalanceLog);
    }

    /**
     * 修改用户余额变更
     *
     * @param appUserBalanceLog 用户余额变更
     * @return 结果
     */
    @Override
    public boolean updateAppUserBalanceLog(AppUserBalanceLog appUserBalanceLog) {
        return this.updateById(appUserBalanceLog);
    }

    /**
     * 根据id获取数据
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    @Override
    public AppUserBalanceLog getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUserBalanceLog byId = this.getById(id);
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
    public boolean deleteAll(UserBalanceLogListVio vio) {
        this.initUserBalanceLogListVio(vio);
        LambdaQueryWrapper<AppUserBalanceLog> lamQ = Wrappers.lambdaQuery();
        if (!ObjectUtils.isEmpty(vio.getCreateTimeStart()) && !ObjectUtils.isEmpty(vio.getCreateTimeEnd())) {
            lamQ.ge(AppUserBalanceLog::getCreateTime, vio.getCreateTimeStart());
            lamQ.le(AppUserBalanceLog::getCreateTime, vio.getCreateTimeEnd());
        }
        return this.remove(lamQ);
    }

    @Override
    public void checkUserWithdrawalToday(String userTbId, Long withdrawalRulesId) {
        if (StringUtils.isEmpty(userTbId) || ObjectUtils.isEmpty(withdrawalRulesId)) {
            throw new RuntimeException("校验用户提现记录失败,参数不完整");
        }
        // 查询当天是否有提现记录，状态为审核通过或待审核中的
        LambdaQueryWrapper<AppUserBalanceLog> lamQ = this.getLamQ();
        lamQ.eq(AppUserBalanceLog::getUserTbId, userTbId);
        lamQ.eq(AppUserBalanceLog::getWithdrawalRulesId, withdrawalRulesId);
        lamQ.eq(AppUserBalanceLog::getType, AppConst.UPDATE_USER_AMOUNT_TYPE_7);
        lamQ.apply("DATE_FORMAT(create_time, '%Y-%m-%d') = DATE_FORMAT(NOW(), '%Y-%m-%d')");
        lamQ.and(a -> a.eq(AppUserBalanceLog::getStatus, AppConst.USER_BALANCE_LOG_STATUS_1)
                .or().eq(AppUserBalanceLog::getStatus, AppConst.USER_BALANCE_LOG_STATUS_0));
        if (this.count(lamQ) > 0) {
            throw new RuntimeException("该金额今天已提现过1次，请更换金额提现。");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserBalanceLogReviewPo reviewPass(GetByIdVio vio) {
        AppUserBalanceLog userBalanceLog = this.getByIdAndCheckStatus(vio.getId());
        //设置回滚点
        Object savePoint = TransactionAspectSupport.currentTransactionStatus().createSavepoint();
        userBalanceLog.setReviewBy(UserUtil.getLoginIdOrNullStr());
        userBalanceLog.setReviewTime(new Date());
        // 获取收款账户信息
        AppUser appUser = this.appUserService.getMesById(userBalanceLog.getUserTbId());
        // 打款
        AlipayFundTransUniTransferReturnPo returnPo = this.appPaymentRecordService.transferFundsByUserBalanceLog(userBalanceLog, appUser);
        if (!returnPo.isSuccess()) {
            // 打款失败
            // 手工回滚异常
            TransactionAspectSupport.currentTransactionStatus().rollbackToSavepoint(savePoint);
            // 记录打款失败原因
            this.appPaymentRecordService.saveErrLog(userBalanceLog, returnPo);
        }
        return new UserBalanceLogReviewPo(returnPo.isSuccess(), returnPo.getResponseSubMes());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean reviewReject(UserBalanceLogReviewPassVio vio) {
        // 修改状态为驳回，添加驳回理由
        AppUserBalanceLog userBalanceLog = this.getByIdAndCheckStatus(vio.getId());
        userBalanceLog.setStatus(AppConst.USER_BALANCE_LOG_STATUS_2);
        userBalanceLog.setReasonForRejection(vio.getReasonForRejection());
        // 记录审核时间
        userBalanceLog.setReviewBy(UserUtil.getLoginIdOrNullStr());
        userBalanceLog.setReviewTime(new Date());
        boolean b = this.updateById(userBalanceLog);
        // 将金额退还给用户
        // 获取退款的金额
        BigDecimal balanceChange = userBalanceLog.getBalanceChange();
        BigDecimal negate = balanceChange.negate();
        // 获取用户
        AppUser appUser = this.appUserService.getMesById(userBalanceLog.getUserTbId());
        BigDecimal balance = appUser.getBalance();
        if (ObjectUtils.isEmpty(balance)) {
            balance = BigDecimal.ZERO;
        }
        appUser.setBalance(balance.add(negate));
        return this.appUserService.updateById(appUser);
    }

    @Override
    public IPage<AppUserBalanceLog> pageSelect(PageParamVio vio) {
        LambdaQueryWrapper<AppUserBalanceLog> lamQ = this.getLamQ();
        AppUserLoginPo appUser = UserUtil.appGetLoginUser().getAppUser();
        lamQ.eq(AppUserBalanceLog::getUserTbId, appUser.getId());
        switch (vio.getMes()) {
            case "1":
                // 增加
                lamQ.gt(AppUserBalanceLog::getBalanceChange, 0);
                break;
            case "2":
                // 减少
                lamQ.lt(AppUserBalanceLog::getBalanceChange, 0);
                break;
            default:
                // 全部
                break;
        }
        Page<AppUserBalanceLog> pageS = new Page<>();
        pageS.setSize(vio.getPageSize());
        pageS.setCurrent(vio.getPageNum());
        IPage<AppUserBalanceLog> page = this.page(pageS, lamQ);
        LabelValueMapListPo updateUserAmountTypeMes = PublicUtils.getUpdateUserAmountTypeMes();
        Map<String, String> updateUserAmountTypeMesMap = updateUserAmountTypeMes.getMap();
        LabelValueMapListPo userBalanceLogStatusMes = PublicUtils.getUserBalanceLogStatusMes();
        Map<String, String> userBalanceLogStatusMesMap = userBalanceLogStatusMes.getMap();
        page.convert(u -> {
            UserBalanceLogPageSelectPo v = new UserBalanceLogPageSelectPo();
            BeanUtils.copyProperties(u, v);
            v.setTypeText(updateUserAmountTypeMesMap.get(v.getType()));
            v.setStatusText(userBalanceLogStatusMesMap.get(v.getStatus()));
            return v;
        });
        return page;
    }

    @Override
    public LabelValueMapListPo getUserBalanceLogStatusMes() {
        return PublicUtils.getUserBalanceLogStatusMes();
    }

    @Override
    public BigDecimal getAccumulatedWithdrawalByUserTbId(String userTbId) {
        List<String> userTbIdList = new ArrayList<>();
        userTbIdList.add(userTbId);
        return this.getAccumulatedWithdrawalMapByUserTbId(userTbIdList).get(userTbId);
    }

    @Override
    public Map<String, BigDecimal> getAccumulatedWithdrawalMapByUserTbId(List<String> userTbIdList) {
        Map<String, BigDecimal> map = new HashMap<>();
        if (!CollectionUtils.isEmpty(userTbIdList)) {
            // 查询提现成功记录
            UserBalanceLogGetSumBalanceChangePo po = new UserBalanceLogGetSumBalanceChangePo();
            po.setType(AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_2);
            po.setStatus(AppConst.USER_BALANCE_LOG_STATUS_1);
            po.setUserTbIdList(userTbIdList);
            List<UserBalanceLogGetSumBalanceChangeReturnPo> sumBalanceChangeList = this.getBaseMapper().getSumBalanceChange(po);
            if (!CollectionUtils.isEmpty(sumBalanceChangeList)) {
                for (UserBalanceLogGetSumBalanceChangeReturnPo returnPo : sumBalanceChangeList) {
                    map.put(returnPo.getUserTbId(), returnPo.getSumBalanceChange());
                }
            }
            // 没有历史记录的填充0
            for (String l : userTbIdList) {
                if (ObjectUtils.isEmpty(map.get(l))) {
                    map.put(l, BigDecimal.ZERO);
                }
            }
        }
        return map;
    }

    @Override
    public AppUserBalanceLog checkByTaskIdAndUserId(String taskId, String userId) {
        LambdaQueryWrapper<AppUserBalanceLog> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserBalanceLog::getTaskId, taskId);
        lamQ.eq(AppUserBalanceLog::getUserTbId, userId);
        List<AppUserBalanceLog> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return null;
        } else {
            return list.get(0);
        }
    }

    @Override
    public Long getTodayCompleteGameTasks() {
        return this.getTodayCompleteGameTasks(UserUtil.appGetLoginId());
    }

    @Override
    public Long getTodayCompleteGameTasks(String userTbId) {
        return this.getBaseMapper().getTodayCompleteGameTasks(userTbId);
    }

    @Override
    public boolean updateSecondaryVerificationLabel(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppUserBalanceLog> lamU = Wrappers.lambdaUpdate();
        lamU.eq(AppUserBalanceLog::getId, vio.getId());
        lamU.set(AppUserBalanceLog::getSecondaryVerificationLabel, vio.getStatus());
        return this.update(lamU);
    }

    @Override
    public boolean block(UserBalanceLogBlockVio vio) {
        AppUser appUser = this.appUserService.getMesById(vio.getUserTbId());
        AppUserBlacklistAddVio appUserBlacklistAddVio = new AppUserBlacklistAddVio();
        appUserBlacklistAddVio.setType(appUser.getLoginType());
        appUserBlacklistAddVio.setUserId(appUser.getUserId());
        appUserBlacklistAddVio.setAppId(appUser.getAppId());
        appUserBlacklistAddVio.setOpenid(appUser.getOpenid());
        return this.appUserBlacklistService.insertAppUserBlacklist(appUserBlacklistAddVio);
    }

    /**
     * 根据id获取数据并检查状态是否为待审核
     *
     * @param id 记录表id
     * @return 用户余额变更
     */
    private AppUserBalanceLog getByIdAndCheckStatus(Long id) {
        AppUserBalanceLog userBalanceLog = this.getMesById(id);
        if (!AppConst.USER_BALANCE_LOG_STATUS_0.equals(userBalanceLog.getStatus())) {
            throw new RuntimeException("当前状态非待审核，无法进行操作");
        }
        return userBalanceLog;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppUserBalanceLog> getLamQ() {
        LambdaQueryWrapper<AppUserBalanceLog> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppUserBalanceLog::getCreateTime);
        return lamQ;
    }

    /**
     * 初始化查询日期
     *
     * @param vio 查询条件
     */
    private void initUserBalanceLogListVio(UserBalanceLogListVio vio) {
        List<Date> createTimeList = vio.getCreateTimeList();
        if (!CollectionUtils.isEmpty(createTimeList) && createTimeList.size() > 1) {
            Date date = createTimeList.get(0);
            Date date1 = createTimeList.get(1);
            if (date.getTime() > date1.getTime()) {
                Date date2 = date;
                date = date1;
                date1 = date2;
            }
            vio.setCreateTimeStart(date);
            vio.setCreateTimeEnd(date1);
        }
    }

}
