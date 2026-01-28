package com.ruoyi.app4GameTrial.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app4GameTrial.domain.App4UserRealName;

import java.util.List;

/**
 * 用户实名Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-25
 */
public interface App4UserRealNameMapper extends BaseMapper<App4UserRealName> {

    /**
     * 查询用户实名列表
     *
     * @param app4UserRealName 用户实名
     * @return 用户实名集合
     */
    public List<App4UserRealName> selectApp4UserRealNameList(App4UserRealName app4UserRealName);

}
