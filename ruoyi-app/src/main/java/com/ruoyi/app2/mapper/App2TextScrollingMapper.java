package com.ruoyi.app2.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app2.domain.App2TextScrolling;

import java.util.List;

/**
 * 文字滚动Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-22
 */
public interface App2TextScrollingMapper extends BaseMapper<App2TextScrolling> {

    /**
     * 查询文字滚动列表
     *
     * @param app2TextScrolling 文字滚动
     * @return 文字滚动集合
     */
    public List<App2TextScrolling> selectApp2TextScrollingList(App2TextScrolling app2TextScrolling);

}
