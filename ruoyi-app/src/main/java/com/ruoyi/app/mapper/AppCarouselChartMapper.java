package com.ruoyi.app.mapper;

import java.util.List;
import com.ruoyi.app.domain.AppCarouselChart;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 轮播图Mapper接口
 *
 * @author ruoyi
 * @date 2025-09-27
 */
public interface AppCarouselChartMapper extends BaseMapper<AppCarouselChart>
{

    /**
     * 查询轮播图列表
     *
     * @param appCarouselChart 轮播图
     * @return 轮播图集合
     */
    public List<AppCarouselChart> selectAppCarouselChartList(AppCarouselChart appCarouselChart);

}
