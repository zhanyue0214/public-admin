package com.ruoyi.h5Jump.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.h5Jump.domain.AppH5LaXinForm;
import com.ruoyi.h5Jump.po.h5LaXinForm.AppH5LaXinFormGetUseRelIdListPo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * H5落地页单内容Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface AppH5LaXinFormMapper extends BaseMapper<AppH5LaXinForm> {

    /**
     * 查询H5落地页单内容列表
     *
     * @param appH5LaXinForm H5落地页单内容
     * @return H5落地页单内容集合
     */
    public List<AppH5LaXinForm> selectAppH5LaXinFormList(AppH5LaXinForm appH5LaXinForm);

    /**
     * 获取使用中的关联id
     *
     * @param relIdList 关联id
     * @return 有使用该选项的列表
     */
    List<AppH5LaXinFormGetUseRelIdListPo> getUseRelIdList(@Param("relIdList") List<Long> relIdList);
}
