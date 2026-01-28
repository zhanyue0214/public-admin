package com.ruoyi.app4GameTrial.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app4GameTrial.domain.App4UserRealName;
import com.ruoyi.app4GameTrial.mapper.App4UserRealNameMapper;
import com.ruoyi.app4GameTrial.po.userRealName.App4UserRealNameGetPo;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialConfigService;
import com.ruoyi.app4GameTrial.service.IApp4UserRealNameService;
import com.ruoyi.app4GameTrial.vio.userRealName.App4UserRealNameUpdateVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 用户实名Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-25
 */
@Service
public class App4UserRealNameServiceImpl extends ServiceImpl<App4UserRealNameMapper, App4UserRealName> implements IApp4UserRealNameService {

    @Autowired
    private IApp4GameTrialConfigService app4GameTrialConfigService;

    /**
     * 查询用户实名
     *
     * @param id 用户实名主键
     * @return 用户实名
     */
    @Override
    public App4UserRealName selectApp4UserRealNameById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询用户实名列表
     *
     * @param app4UserRealName 用户实名
     * @return 用户实名
     */
    @Override
    public List<App4UserRealName> selectApp4UserRealNameList(App4UserRealName app4UserRealName) {
        return this.getBaseMapper().selectApp4UserRealNameList(app4UserRealName);
    }

    /**
     * 新增用户实名
     *
     * @param app4UserRealName 用户实名
     * @return 结果
     */
    @Override
    public boolean insertApp4UserRealName(App4UserRealName app4UserRealName) {
        return this.save(app4UserRealName);
    }

    /**
     * 修改用户实名
     *
     * @param app4UserRealName 用户实名
     * @return 结果
     */
    @Override
    public boolean updateApp4UserRealName(App4UserRealName app4UserRealName) {
        return this.updateById(app4UserRealName);
    }

    /**
     * 根据id获取数据
     *
     * @param id 用户实名主键
     * @return 用户实名
     */
    @Override
    public App4UserRealName getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App4UserRealName byId = this.getById(id);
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
    public String getRealNameStatusByUserTbId(String userTbId) {
        App4UserRealName app4UserRealName = this.getRealNameByUserTbId(userTbId);
        return app4UserRealName.getStatus();
    }

    @Override
    public App4UserRealName getRealNameByUserTbId(String userTbId) {
        LambdaQueryWrapper<App4UserRealName> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4UserRealName::getUserTbId, userTbId);
        lamQ.orderByDesc(App4UserRealName::getCreateTime);
        lamQ.last("limit 1");
        List<App4UserRealName> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return new App4UserRealName();
        }
        return list.get(0);
    }

    @Override
    public App4UserRealNameGetPo getRealName() {
        String userTbId = UserUtil.appGetLoginId();
        App4UserRealName appUserRealName = this.getRealNameByUserTbId(userTbId);
        App4UserRealNameGetPo po = new App4UserRealNameGetPo();
        BeanUtils.copyProperties(appUserRealName, po);
        if (ObjectUtils.isEmpty(appUserRealName.getId())) {
            return po;
        }
        // 数据脱敏
        if (po.getRealName().length() < 3) {
            po.setRealName(StringUtils.hide(po.getRealName(), 1, po.getRealName().length()));
        } else {
            po.setRealName(StringUtils.hide(po.getRealName(), 1, po.getRealName().length() - 1));
        }
        po.setIdCard(StringUtils.hide(po.getIdCard(), 3, po.getIdCard().length() - 4));
        po.setPhone(StringUtils.hide(po.getPhone(), 2, po.getPhone().length() - 3));
        if (po.getWeChat().length() < 3) {
            po.setWeChat(StringUtils.hide(po.getWeChat(), 1, po.getWeChat().length()));
        } else if (po.getWeChat().length() < 5) {
            po.setWeChat(StringUtils.hide(po.getWeChat(), 2, po.getWeChat().length()));
        } else {
            po.setWeChat(StringUtils.hide(po.getWeChat(), 2, po.getWeChat().length() - 2));
        }
        if (po.getQq().length() < 3) {
            po.setQq(StringUtils.hide(po.getQq(), 1, po.getQq().length()));
        } else if (po.getQq().length() < 5) {
            po.setQq(StringUtils.hide(po.getQq(), 2, po.getQq().length()));
        } else {
            po.setQq(StringUtils.hide(po.getQq(), 2, po.getQq().length() - 2));
        }
        if (po.getAlipayLogonId().length() < 5) {
            po.setAlipayLogonId(StringUtils.hide(po.getAlipayLogonId(), 1, po.getAlipayLogonId().length()));
        } else {
            po.setAlipayLogonId(StringUtils.hide(po.getAlipayLogonId(), 2, po.getAlipayLogonId().length() - 2));
        }
        if (po.getAlipayName().length() < 3) {
            po.setAlipayName(StringUtils.hide(po.getAlipayName(), 1, po.getAlipayName().length()));
        } else {
            po.setAlipayName(StringUtils.hide(po.getAlipayName(), 1, po.getAlipayName().length() - 1));
        }
        if (!StringUtils.isEmpty(appUserRealName.getStatus())) {
            LabelValueMapListPo userBalanceLogStatusMes = PublicUtils.getUserBalanceLogStatusMes();
            Map<String, String> map = userBalanceLogStatusMes.getMap();
            po.setStatusText(map.get(appUserRealName.getStatus()));
        }
        return po;
    }

    @Override
    public boolean reviewPass(GetByIdVio vio) {
        App4UserRealName appUserRealName = this.getMesById(vio.getId());
        if (!AppConst.USER_BALANCE_LOG_STATUS_0.equals(appUserRealName.getStatus())) {
            throw new RuntimeException("该数据非待审核状态");
        }
        appUserRealName.setStatus(AppConst.USER_BALANCE_LOG_STATUS_1);
        return this.updateById(appUserRealName);
    }

    @Override
    public boolean reviewReject(UserBalanceLogReviewPassVio vio) {
        App4UserRealName appUserRealName = this.getMesById(vio.getId());
        if (!AppConst.USER_BALANCE_LOG_STATUS_0.equals(appUserRealName.getStatus())) {
            throw new RuntimeException("该数据非待审核状态");
        }
        appUserRealName.setStatus(AppConst.USER_BALANCE_LOG_STATUS_2);
        appUserRealName.setReasonForRejection(vio.getReasonForRejection());
        return this.updateById(appUserRealName);
    }

    @Override
    public String getRealNameStatus() {
        String userTbId = UserUtil.appGetLoginId();
        return this.getRealNameStatusByUserTbId(userTbId);
    }

    @Override
    public String saveRealName(App4UserRealNameUpdateVio vio) {
        String userTbId = UserUtil.appGetLoginId();
        // 删除旧的数据
        App4UserRealName oldMes = this.getRealNameByUserTbId(userTbId);
        this.removeById(oldMes);
        // 入参为空的字段从旧数据获取
        this.saveRealNameInitVio(vio, oldMes);
        // 保存新的数据
        App4UserRealName appUserRealName = new App4UserRealName();
        BeanUtils.copyProperties(vio, appUserRealName);
        // 校验是否需要审核
        String status;
        if (app4GameTrialConfigService.getRealNameVerification()) {
            // 需要审核
            status = AppConst.USER_BALANCE_LOG_STATUS_0;
        } else {
            // 不用审核
            status = AppConst.USER_BALANCE_LOG_STATUS_1;
        }
        appUserRealName.setStatus(status);
        appUserRealName.setUserTbId(userTbId);
        try {
            this.save(appUserRealName);
        } catch (Exception e) {
            throw new RuntimeException("表单不完整");
        }
        return status;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<App4UserRealName> getLamQ() {
        LambdaQueryWrapper<App4UserRealName> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(App4UserRealName::getCreateTime);
        return lamQ;
    }

    /**
     * 入参为空的字段从旧数据获取
     *
     * @param vio    入参
     * @param oldMes 旧数据
     * @return 入参
     */
    private void saveRealNameInitVio(App4UserRealNameUpdateVio vio, App4UserRealName oldMes) {
        if (ObjectUtils.isEmpty(vio) || ObjectUtils.isEmpty(oldMes)) {
            return;
        }
        // 获取vio类的字段
        Field[] vioFields = vio.getClass().getDeclaredFields();
        Class<?> oldMesClass = oldMes.getClass();
        for (Field vioField : vioFields) {
            try {
                vioField.setAccessible(true);
                Object vioValue = vioField.get(vio);

                // 只有当vio中的字段为空时才尝试从oldMes中获取
                if (ObjectUtils.isEmpty(vioValue)) {
                    try {
                        // 尝试获取oldMes中同名的字段
                        Field oldMesField = oldMesClass.getDeclaredField(vioField.getName());
                        oldMesField.setAccessible(true);
                        Object oldMesValue = oldMesField.get(oldMes);

                        // 如果oldMes中的字段不为空，则填充到vio中
                        if (!ObjectUtils.isEmpty(oldMesValue)) {
                            vioField.set(vio, oldMesValue);
                        }
                    } catch (NoSuchFieldException e) {
                        // oldMes中没有这个字段，跳过
                        continue;
                    }
                }
            } catch (IllegalAccessException e) {
                // 记录日志或继续处理下一个字段
                continue;
            }
        }
    }

}
