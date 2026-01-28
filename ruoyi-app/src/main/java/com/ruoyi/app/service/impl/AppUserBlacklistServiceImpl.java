package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppUserBlacklist;
import com.ruoyi.app.mapper.AppUserBlacklistMapper;
import com.ruoyi.app.po.app.userBlacklist.AppUserBlacklistCheckPo;
import com.ruoyi.app.service.IAppUserBlacklistService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBlacklist.AppUserBlacklistAddVio;
import com.ruoyi.common.app.AppConst;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

/**
 * 用户黑名单Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-04
 */
@Service
public class AppUserBlacklistServiceImpl extends ServiceImpl<AppUserBlacklistMapper, AppUserBlacklist> implements IAppUserBlacklistService {

    /**
     * 查询用户黑名单
     *
     * @param id 用户黑名单主键
     * @return 用户黑名单
     */
    @Override
    public AppUserBlacklist selectAppUserBlacklistById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询用户黑名单列表
     *
     * @param appUserBlacklist 用户黑名单
     * @return 用户黑名单
     */
    @Override
    public List<AppUserBlacklist> selectAppUserBlacklistList(AppUserBlacklist appUserBlacklist) {
        return this.getBaseMapper().selectAppUserBlacklistList(appUserBlacklist);
    }

    /**
     * 新增用户黑名单
     *
     * @param vio 用户黑名单
     * @return 结果
     */
    @Override
    public boolean insertAppUserBlacklist(AppUserBlacklistAddVio vio) {
        AppUserBlacklistCheckPo checkPo;
        AppUserBlacklist appUserBlacklist = new AppUserBlacklist();
        if (AppConst.APP_USER_LOGIN_TYPE_1.equals(vio.getType())) {
            appUserBlacklist.setOpenid(vio.getOpenid());
            appUserBlacklist.setAppId(vio.getAppId());
            checkPo = new AppUserBlacklistCheckPo(vio.getAppId(), vio.getOpenid());
        } else if (AppConst.APP_USER_LOGIN_TYPE_2.equals(vio.getType())) {
            appUserBlacklist.setUserId(vio.getUserId());
            checkPo = new AppUserBlacklistCheckPo(vio.getUserId());
        } else {
            throw new RuntimeException("用户登录类型有误:" + vio.getType());
        }
        if (this.checkByUserIdOrOpenId(checkPo)) {
            throw new RuntimeException("该用户已经存在黑名单中");
        }
        return this.save(appUserBlacklist);
    }

    /**
     * 修改用户黑名单
     *
     * @param appUserBlacklist 用户黑名单
     * @return 结果
     */
    @Override
    public boolean updateAppUserBlacklist(AppUserBlacklist appUserBlacklist) {
        return this.updateById(appUserBlacklist);
    }

    /**
     * 根据id获取数据
     *
     * @param id 用户黑名单主键
     * @return 用户黑名单
     */
    @Override
    public AppUserBlacklist getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUserBlacklist byId = this.getById(id);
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
        LambdaUpdateWrapper<AppUserBlacklist> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppUserBlacklist::getId, vio.getId());
        lamU.set(AppUserBlacklist::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    public boolean checkByUserIdOrOpenId(AppUserBlacklistCheckPo checkPo) {
        String appId = checkPo.getAppId();
        String userId = checkPo.getUserId();
        String openid = checkPo.getOpenid();
        LambdaQueryWrapper<AppUserBlacklist> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserBlacklist::getStatus, AppConst.STATUS_TRUE);
        if (!StringUtils.isEmpty(userId)) {
            lamQ.eq(AppUserBlacklist::getUserId, userId);
        } else if (!StringUtils.isEmpty(appId) && !StringUtils.isEmpty(openid)) {
            lamQ.eq(AppUserBlacklist::getAppId, appId);
            lamQ.eq(AppUserBlacklist::getOpenid, openid);
        } else {
            throw new RuntimeException("校验失败，参数不完整");
        }
        return this.count(lamQ) > 0;
    }

    @Override
    public void loginCheckByUserIdOrOpenId(AppUserBlacklistCheckPo checkPo) {
        if (this.checkByUserIdOrOpenId(checkPo)) {
            throw new RuntimeException(AppConst.LOGIN_ERR_CODE_BLACKLIST);
        }
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppUserBlacklist> getLamQ() {
        LambdaQueryWrapper<AppUserBlacklist> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppUserBlacklist::getCreateTime);
        return lamQ;
    }

}
