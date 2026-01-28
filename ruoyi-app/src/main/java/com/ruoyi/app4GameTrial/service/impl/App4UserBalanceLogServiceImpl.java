package com.ruoyi.app4GameTrial.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.App4PublicUtils;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangePo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangeReturnPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogReviewPo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app.vio.userBalanceLog.UserBalanceLogListVio;
import com.ruoyi.app4GameTrial.domain.App4GameTrialCallBack;
import com.ruoyi.app4GameTrial.domain.App4User;
import com.ruoyi.app4GameTrial.domain.App4UserBalanceLog;
import com.ruoyi.app4GameTrial.mapper.App4UserBalanceLogMapper;
import com.ruoyi.app4GameTrial.po.userBalanceLog.App4UserBalanceLogPageSelectPo;
import com.ruoyi.app4GameTrial.service.IApp4PaymentRecordService;
import com.ruoyi.app4GameTrial.service.IApp4UserBalanceLogService;
import com.ruoyi.app4GameTrial.service.IApp4UserService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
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
 * @date 2025-11-24
 */
@Service
public class App4UserBalanceLogServiceImpl extends ServiceImpl<App4UserBalanceLogMapper, App4UserBalanceLog> implements IApp4UserBalanceLogService {

    @Lazy
    @Autowired
    private IApp4UserService app4UserService;
    @Autowired
    private IApp4PaymentRecordService app4PaymentRecordService;

    /**
     * 查询用户余额变更
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    @Override
    public App4UserBalanceLog selectApp4UserBalanceLogById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询用户余额变更列表
     *
     * @param app4UserBalanceLog 用户余额变更
     * @return 用户余额变更
     */
    @Override
    public List<App4UserBalanceLog> selectApp4UserBalanceLogList(App4UserBalanceLog app4UserBalanceLog) {
        return this.getBaseMapper().selectApp4UserBalanceLogList(app4UserBalanceLog);
    }

    /**
     * 新增用户余额变更
     *
     * @param app4UserBalanceLog 用户余额变更
     * @return 结果
     */
    @Override
    public boolean insertApp4UserBalanceLog(App4UserBalanceLog app4UserBalanceLog) {
        return this.save(app4UserBalanceLog);
    }

    /**
     * 修改用户余额变更
     *
     * @param app4UserBalanceLog 用户余额变更
     * @return 结果
     */
    @Override
    public boolean updateApp4UserBalanceLog(App4UserBalanceLog app4UserBalanceLog) {
        return this.updateById(app4UserBalanceLog);
    }

    /**
     * 根据id获取数据
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    @Override
    public App4UserBalanceLog getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App4UserBalanceLog byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<App4UserBalanceLog> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(App4UserBalanceLog::getId, vio.getId());
        lamU.set(App4UserBalanceLog::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserBalanceLogReviewPo reviewPass(GetByIdVio vio) {
        App4UserBalanceLog userBalanceLog = this.getByIdAndCheckStatus(vio.getId());
        //设置回滚点
        Object savePoint = TransactionAspectSupport.currentTransactionStatus().createSavepoint();
        userBalanceLog.setReviewBy(UserUtil.getLoginIdOrNullStr());
        userBalanceLog.setReviewTime(new Date());
        // 获取收款账户信息
        App4User appUser = this.app4UserService.getMesById(userBalanceLog.getUserTbId());
        // 打款
        AlipayFundTransUniTransferReturnPo returnPo = this.app4PaymentRecordService.transferFundsByUserBalanceLog(userBalanceLog, appUser);
        if (!returnPo.isSuccess()) {
            // 打款失败
            // 手工回滚异常
            TransactionAspectSupport.currentTransactionStatus().rollbackToSavepoint(savePoint);
            // 记录打款失败原因
            this.app4PaymentRecordService.saveErrLog(userBalanceLog, returnPo);
        }
        return new UserBalanceLogReviewPo(returnPo.isSuccess(), returnPo.getResponseSubMes());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean reviewReject(UserBalanceLogReviewPassVio vio) {
        // 修改状态为驳回，添加驳回理由
        App4UserBalanceLog userBalanceLog = this.getByIdAndCheckStatus(vio.getId());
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
        App4User appUser = this.app4UserService.getMesById(userBalanceLog.getUserTbId());
        BigDecimal balance = appUser.getBalance();
        if (ObjectUtils.isEmpty(balance)) {
            balance = BigDecimal.ZERO;
        }
        appUser.setBalance(balance.add(negate));
        return this.app4UserService.updateById(appUser);
    }

    @Override
    public LabelValueMapListPo getUserBalanceLogStatusMes() {
        return PublicUtils.getUserBalanceLogStatusMes();
    }

    @Override
    public boolean deleteAll(UserBalanceLogListVio vio) {
        this.initUserBalanceLogListVio(vio);
        LambdaQueryWrapper<App4UserBalanceLog> lamQ = Wrappers.lambdaQuery();
        if (!ObjectUtils.isEmpty(vio.getCreateTimeStart()) && !ObjectUtils.isEmpty(vio.getCreateTimeEnd())) {
            lamQ.ge(App4UserBalanceLog::getCreateTime, vio.getCreateTimeStart());
            lamQ.le(App4UserBalanceLog::getCreateTime, vio.getCreateTimeEnd());
        }
        return this.remove(lamQ);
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
    public IPage<App4UserBalanceLog> pageSelect(PageParamVio vio) {
        LambdaQueryWrapper<App4UserBalanceLog> lamQ = this.getLamQ();
        String userTbId = UserUtil.appGetLoginId();
        lamQ.eq(App4UserBalanceLog::getUserTbId, userTbId);
        switch (vio.getMes()) {
            case "1":
                // 增加
                lamQ.gt(App4UserBalanceLog::getBalanceChange, 0);
                break;
            case "2":
                // 减少
                lamQ.lt(App4UserBalanceLog::getBalanceChange, 0);
                break;
            default:
                // 全部
                break;
        }
        Page<App4UserBalanceLog> pageS = new Page<>();
        pageS.setSize(vio.getPageSize());
        pageS.setCurrent(vio.getPageNum());
        IPage<App4UserBalanceLog> page = this.page(pageS, lamQ);
        LabelValueMapListPo updateUserAmountTypeMes = App4PublicUtils.getUpdateUserAmountTypeMes();
        Map<String, String> updateUserAmountTypeMesMap = updateUserAmountTypeMes.getMap();
        LabelValueMapListPo userBalanceLogStatusMes = PublicUtils.getUserBalanceLogStatusMes();
        Map<String, String> userBalanceLogStatusMesMap = userBalanceLogStatusMes.getMap();
        page.convert(u -> {
            App4UserBalanceLogPageSelectPo v = new App4UserBalanceLogPageSelectPo();
            BeanUtils.copyProperties(u, v);
            v.setTypeText(updateUserAmountTypeMesMap.get(v.getType()));
            v.setStatusText(userBalanceLogStatusMesMap.get(v.getStatus()));
            return v;
        });
        return page;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addBalanceByApp4GameTrialCallBack(App4GameTrialCallBack callBack) {
        String ordernum = callBack.getOrdernum();
        LambdaQueryWrapper<App4UserBalanceLog> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4UserBalanceLog::getTaskId, ordernum);
        long count = this.count(lamQ);
        if (count > 0) {
            throw new RuntimeException("该任务奖励已发过");
        }
        // 修改用户余额
        App4User appUser = this.app4UserService.getMesById(callBack.getAppsign());
        BigDecimal oldBalance = appUser.getBalance();
        BigDecimal balanceChange = callBack.getCommission();
        BigDecimal newBalance = oldBalance.add(balanceChange);
        appUser.setBalance(newBalance);
        this.app4UserService.updateById(appUser);
        // 保存余额变更记录
        App4UserBalanceLog app4UserBalanceLog = new App4UserBalanceLog();
        app4UserBalanceLog.setTaskId(ordernum);
        app4UserBalanceLog.setUserTbId(callBack.getAppsign());
        app4UserBalanceLog.setType(AppConst.APP4_UPDATE_USER_AMOUNT_TYPE_1);
        app4UserBalanceLog.setBalanceBefore(oldBalance);
        app4UserBalanceLog.setBalanceChange(balanceChange);
        app4UserBalanceLog.setBalanceAfter(newBalance);
        app4UserBalanceLog.setStatus(AppConst.USER_BALANCE_LOG_STATUS_1);
        app4UserBalanceLog.setNeedReviewStatus(AppConst.STATUS_FALSE);
        this.save(app4UserBalanceLog);
    }

    @Override
    public Long countTaskSuccessByUserId(String userTbId) {
        LambdaQueryWrapper<App4UserBalanceLog> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4UserBalanceLog::getUserTbId, userTbId);
        lamQ.eq(App4UserBalanceLog::getStatus, AppConst.USER_BALANCE_LOG_STATUS_1);
        return this.count(lamQ);
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<App4UserBalanceLog> getLamQ() {
        LambdaQueryWrapper<App4UserBalanceLog> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(App4UserBalanceLog::getCreateTime);
        return lamQ;
    }

    /**
     * 根据id获取数据并检查状态是否为待审核
     *
     * @param id 记录表id
     * @return 用户余额变更
     */
    private App4UserBalanceLog getByIdAndCheckStatus(Long id) {
        App4UserBalanceLog userBalanceLog = this.getMesById(id);
        if (!AppConst.USER_BALANCE_LOG_STATUS_0.equals(userBalanceLog.getStatus())) {
            throw new RuntimeException("当前状态非待审核，无法进行操作");
        }
        return userBalanceLog;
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
