package com.ruoyi.h5Jump.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormSelect;

import java.util.List;

/**
 * 下拉选项Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface AppH5LaXinFormSelectMapper extends BaseMapper<AppH5LaXinFormSelect> {

    /**
     * 查询下拉选项列表
     *
     * @param appH5LaXinFormSelect 下拉选项
     * @return 下拉选项集合
     */
    public List<AppH5LaXinFormSelect> selectAppH5LaXinFormSelectList(AppH5LaXinFormSelect appH5LaXinFormSelect);

}
