package com.ruoyi.app.mapper;

import java.util.List;
import com.ruoyi.app.domain.AppApplet;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 小程序管理Mapper接口
 *
 * @author i
 * @date 2025-09-24
 */
public interface AppAppletMapper extends BaseMapper<AppApplet>
{

    /**
     * 查询小程序管理列表
     *
     * @param appApp 小程序管理
     * @return 小程序管理集合
     */
    public List<AppApplet> selectAppAppList(AppApplet appApp);

}
