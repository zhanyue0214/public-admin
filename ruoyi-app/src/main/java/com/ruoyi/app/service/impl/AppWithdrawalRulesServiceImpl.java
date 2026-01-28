package com.ruoyi.app.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppWithdrawalRules;
import com.ruoyi.app.mapper.AppWithdrawalRulesMapper;
import com.ruoyi.app.po.redis.withdrawalRules.RedisWithdrawalRulesPo;
import com.ruoyi.app.service.IAppWithdrawalRulesService;
import com.ruoyi.app.vio.UpdateStatusVio;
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
 * @date 2025-09-29
 */
@Service
public class AppWithdrawalRulesServiceImpl extends ServiceImpl<AppWithdrawalRulesMapper, AppWithdrawalRules> implements IAppWithdrawalRulesService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询提现规则
     *
     * @param id 提现规则主键
     * @return 提现规则
     */
    @Override
    public AppWithdrawalRules selectAppWithdrawalRulesById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询提现规则列表
     *
     * @param appWithdrawalRules 提现规则
     * @return 提现规则
     */
    @Override
    public List<AppWithdrawalRules> selectAppWithdrawalRulesList(AppWithdrawalRules appWithdrawalRules) {
        return this.getBaseMapper().selectAppWithdrawalRulesList(appWithdrawalRules);
    }

    /**
     * 新增提现规则
     *
     * @param appWithdrawalRules 提现规则
     * @return 结果
     */
    @Override
    public boolean insertAppWithdrawalRules(AppWithdrawalRules appWithdrawalRules) {
        this.updateCheckAmount(appWithdrawalRules.getAmount(), null);
        boolean save = this.save(appWithdrawalRules);
        this.delRedis();
        return save;
    }

    /**
     * 修改提现规则
     *
     * @param appWithdrawalRules 提现规则
     * @return 结果
     */
    @Override
    public boolean updateAppWithdrawalRules(AppWithdrawalRules appWithdrawalRules) {
        this.updateCheckAmount(appWithdrawalRules.getAmount(), appWithdrawalRules.getId());
        boolean b = this.updateById(appWithdrawalRules);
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
    public AppWithdrawalRules getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppWithdrawalRules byId = this.getById(id);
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
        LambdaUpdateWrapper<AppWithdrawalRules> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppWithdrawalRules::getId, vio.getId());
        lamU.set(AppWithdrawalRules::getStatus, vio.getStatus());
        boolean update = this.update(lamU);
        this.delRedis();
        return update;
    }

    @Override
    public void delRedis() {
        redisCache.deleteObject(AppConst.REDIS_LIST_WITHDRAWAL_RULES);
    }

    @Override
    public List<RedisWithdrawalRulesPo> listAllByRedis() {
        List<RedisWithdrawalRulesPo> pos = redisCache.getCacheObject(AppConst.REDIS_LIST_WITHDRAWAL_RULES);
        if (null != pos) {
            return pos;
        }
        LambdaQueryWrapper<AppWithdrawalRules> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppWithdrawalRules::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(AppWithdrawalRules::getStatus, AppConst.STATUS_TRUE_B);
        lamQ.orderByDesc(AppWithdrawalRules::getSort);
        lamQ.orderByAsc(AppWithdrawalRules::getAmount);
        lamQ.select(AppWithdrawalRules::getId, AppWithdrawalRules::getAmount, AppWithdrawalRules::getMyTaskCount);
        List<AppWithdrawalRules> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        pos = JSONArray.parseArray(JSONArray.toJSONString(list), RedisWithdrawalRulesPo.class);
        redisCache.setCacheObject(AppConst.REDIS_LIST_WITHDRAWAL_RULES, pos);
        return pos;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppWithdrawalRules> getLamQ() {
        LambdaQueryWrapper<AppWithdrawalRules> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppWithdrawalRules::getCreateTime);
        return lamQ;
    }

    /**
     * 编辑或新增的时候校验金额是否已存在
     *
     * @param amount   金额
     * @param filterId 过滤的id
     */
    private void updateCheckAmount(BigDecimal amount, Long filterId) {
        LambdaQueryWrapper<AppWithdrawalRules> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppWithdrawalRules::getAmount, amount);
        lamQ.eq(AppWithdrawalRules::getDelFlag, AppConst.IS_DEL_FALSE);
        if (!ObjectUtils.isEmpty(filterId)) {
            lamQ.ne(AppWithdrawalRules::getId, filterId);
        }
        List<AppWithdrawalRules> list = this.list(lamQ);
        if (CollectionUtils.isNotEmpty(list)) {
            throw new RuntimeException("该提现金额已存在");
        }
    }

}
