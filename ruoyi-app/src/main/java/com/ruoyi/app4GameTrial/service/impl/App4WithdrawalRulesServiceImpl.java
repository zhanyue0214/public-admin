package com.ruoyi.app4GameTrial.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4WithdrawalRules;
import com.ruoyi.app4GameTrial.mapper.App4WithdrawalRulesMapper;
import com.ruoyi.app4GameTrial.po.redis.withdrawalRules.App4RedisWithdrawalRulesPo;
import com.ruoyi.app4GameTrial.service.IApp4WithdrawalRulesService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 提现规则Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-23
 */
@Service
public class App4WithdrawalRulesServiceImpl extends ServiceImpl<App4WithdrawalRulesMapper, App4WithdrawalRules> implements IApp4WithdrawalRulesService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询提现规则
     *
     * @param id 提现规则主键
     * @return 提现规则
     */
    @Override
    public App4WithdrawalRules selectApp4WithdrawalRulesById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询提现规则列表
     *
     * @param app4WithdrawalRules 提现规则
     * @return 提现规则
     */
    @Override
    public List<App4WithdrawalRules> selectApp4WithdrawalRulesList(App4WithdrawalRules app4WithdrawalRules) {
        return this.getBaseMapper().selectApp4WithdrawalRulesList(app4WithdrawalRules);
    }

    /**
     * 新增提现规则
     *
     * @param app4WithdrawalRules 提现规则
     * @return 结果
     */
    @Override
    public boolean insertApp4WithdrawalRules(App4WithdrawalRules app4WithdrawalRules) {
        this.updateCheckAmount(app4WithdrawalRules.getAmount(), null);
        boolean save = this.save(app4WithdrawalRules);
        this.delRedis();
        return save;
    }

    /**
     * 修改提现规则
     *
     * @param app4WithdrawalRules 提现规则
     * @return 结果
     */
    @Override
    public boolean updateApp4WithdrawalRules(App4WithdrawalRules app4WithdrawalRules) {
        this.updateCheckAmount(app4WithdrawalRules.getAmount(), app4WithdrawalRules.getId());
        boolean b = this.updateById(app4WithdrawalRules);
        this.delRedis();
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id 提现规则主键
     * @return 提现规则
     */
    @Override
    public App4WithdrawalRules getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App4WithdrawalRules byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        boolean b = this.removeBatchByIds(Arrays.asList(ids));
        this.delRedis();
        return b;
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<App4WithdrawalRules> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(App4WithdrawalRules::getId, vio.getId());
        switch (vio.getType()) {
            case "1":
                lamU.set(App4WithdrawalRules::getStatus, vio.getStatus());
                break;
            case "2":
                lamU.set(App4WithdrawalRules::getReviewStatus, vio.getStatus());
                break;
            default:
                throw new RuntimeException("参数有误");
        }
        boolean update = this.update(lamU);
        this.delRedis();
        return update;
    }

    @Override
    public void delRedis() {
        redisCache.deleteObject(AppConst.REDIS_APP4_LIST_WITHDRAWAL_RULES);
    }

    @Override
    public List<App4RedisWithdrawalRulesPo> listAllByRedis() {
        List<App4RedisWithdrawalRulesPo> pos = redisCache.getCacheObject(AppConst.REDIS_APP4_LIST_WITHDRAWAL_RULES);
        if (null != pos) {
            return pos;
        }
        LambdaQueryWrapper<App4WithdrawalRules> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4WithdrawalRules::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(App4WithdrawalRules::getStatus, AppConst.STATUS_TRUE_B);
        lamQ.orderByDesc(App4WithdrawalRules::getSort);
        lamQ.orderByAsc(App4WithdrawalRules::getAmount);
        lamQ.select(App4WithdrawalRules::getId, App4WithdrawalRules::getAmount, App4WithdrawalRules::getTaskCount);
        List<App4WithdrawalRules> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        pos = JSONArray.parseArray(JSONArray.toJSONString(list), App4RedisWithdrawalRulesPo.class);
        redisCache.setCacheObject(AppConst.REDIS_APP4_LIST_WITHDRAWAL_RULES, pos);
        return pos;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<App4WithdrawalRules> getLamQ() {
        LambdaQueryWrapper<App4WithdrawalRules> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(App4WithdrawalRules::getCreateTime);
        return lamQ;
    }

    /**
     * 编辑或新增的时候校验金额是否已存在
     *
     * @param amount   金额
     * @param filterId 过滤的id
     */
    private void updateCheckAmount(BigDecimal amount, Long filterId) {
        LambdaQueryWrapper<App4WithdrawalRules> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4WithdrawalRules::getAmount, amount);
        lamQ.eq(App4WithdrawalRules::getDelFlag, AppConst.IS_DEL_FALSE);
        if (!ObjectUtils.isEmpty(filterId)) {
            lamQ.ne(App4WithdrawalRules::getId, filterId);
        }
        List<App4WithdrawalRules> list = this.list(lamQ);
        if (CollectionUtils.isNotEmpty(list)) {
            throw new RuntimeException("该提现金额已存在");
        }
    }

}
