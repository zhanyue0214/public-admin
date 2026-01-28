package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUserRealName;

import java.util.List;

/**
 * 用户实名Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-25
 */
public interface AppUserRealNameMapper extends BaseMapper<AppUserRealName> {

    /**
     * 查询用户实名列表
     *
     * @param appUserRealName 用户实名
     * @return 用户实名集合
     */
    public List<AppUserRealName> selectAppUserRealNameList(AppUserRealName appUserRealName);

}
