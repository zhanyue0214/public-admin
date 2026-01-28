package com.ruoyi.app4GameTrial.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app4GameTrial.domain.App4GameTrialCallBack;

import java.util.List;

/**
 * 闲玩回调Mapper接口
 *
 * @author ruoyi
 * @date 2025-12-12
 */
public interface App4GameTrialCallBackMapper extends BaseMapper<App4GameTrialCallBack> {

    /**
     * 查询闲玩回调列表
     *
     * @param app4GameTrialCallBack 闲玩回调
     * @return 闲玩回调集合
     */
    public List<App4GameTrialCallBack> selectApp4GameTrialCallBackList(App4GameTrialCallBack app4GameTrialCallBack);

}
