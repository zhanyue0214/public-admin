package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUser;
import com.ruoyi.app.po.app.user.userPageSelectPo;

import java.util.List;

/**
 * 用户Mapper接口
 *
 * @author ruoyi
 * @date 2025-04-17
 */
public interface AppUserMapper extends BaseMapper<AppUser> {

    /**
     * 查询用户列表
     *
     * @param appUser 用户
     * @return 用户集合
     */
    public List<userPageSelectPo> selectAppUserList(AppUser appUser);

}
