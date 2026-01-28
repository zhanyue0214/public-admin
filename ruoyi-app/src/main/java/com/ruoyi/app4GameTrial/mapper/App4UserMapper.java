package com.ruoyi.app4GameTrial.mapper;

import java.util.List;
import com.ruoyi.app4GameTrial.domain.App4User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 用户Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-16
 */
public interface App4UserMapper extends BaseMapper<App4User>
{

    /**
     * 查询用户列表
     *
     * @param app4User 用户
     * @return 用户集合
     */
    public List<App4User> selectApp4UserList(App4User app4User);

}
