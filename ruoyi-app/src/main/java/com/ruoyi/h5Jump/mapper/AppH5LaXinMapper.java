package com.ruoyi.h5Jump.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.h5Jump.domain.AppH5LaXin;

import java.util.List;

/**
 * H5落地页Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface AppH5LaXinMapper extends BaseMapper<AppH5LaXin> {

    /**
     * 查询H5落地页列表
     *
     * @param appH5LaXin H5落地页
     * @return H5落地页集合
     */
    public List<AppH5LaXin> selectAppH5LaXinList(AppH5LaXin appH5LaXin);

}
