package com.ruoyi.app.mapper;

import java.util.List;
import com.ruoyi.app.domain.AppUserBlacklist;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 用户黑名单Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-04
 */
public interface AppUserBlacklistMapper extends BaseMapper<AppUserBlacklist>
{

    /**
     * 查询用户黑名单列表
     *
     * @param appUserBlacklist 用户黑名单
     * @return 用户黑名单集合
     */
    public List<AppUserBlacklist> selectAppUserBlacklistList(AppUserBlacklist appUserBlacklist);

}
