package com.ruoyi.h5Jump.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormSelectMes;

import java.util.List;

/**
 * 下拉选项内容Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface AppH5LaXinFormSelectMesMapper extends BaseMapper<AppH5LaXinFormSelectMes> {

    /**
     * 查询下拉选项内容列表
     *
     * @param appH5LaXinFormSelectMes 下拉选项内容
     * @return 下拉选项内容集合
     */
    public List<AppH5LaXinFormSelectMes> selectAppH5LaXinFormSelectMesList(AppH5LaXinFormSelectMes appH5LaXinFormSelectMes);

}
