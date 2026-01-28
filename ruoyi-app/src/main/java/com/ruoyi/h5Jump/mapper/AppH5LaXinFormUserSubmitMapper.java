package com.ruoyi.h5Jump.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormUserSubmit;

import java.util.List;

/**
 * 提交数据Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface AppH5LaXinFormUserSubmitMapper extends BaseMapper<AppH5LaXinFormUserSubmit> {

    /**
     * 查询提交数据列表
     *
     * @param appH5LaXinFormUserSubmit 提交数据
     * @return 提交数据集合
     */
    public List<AppH5LaXinFormUserSubmit> selectAppH5LaXinFormUserSubmitList(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit);

}
