package com.ruoyi.app4GameTrial.mapper;

import java.util.List;
import com.ruoyi.app4GameTrial.domain.App4GameTrialAdType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 广告类型Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-16
 */
public interface App4GameTrialAdTypeMapper extends BaseMapper<App4GameTrialAdType>
{

    /**
     * 查询广告类型列表
     *
     * @param app4GameTrialAdType 广告类型
     * @return 广告类型集合
     */
    public List<App4GameTrialAdType> selectApp4GameTrialAdTypeList(App4GameTrialAdType app4GameTrialAdType);

}
