package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app4GameTrial.domain.App4GameTrialAdType;

import java.util.List;

/**
 * 广告类型Service接口
 *
 * @author ruoyi
 * @date 2025-11-16
 */
public interface IApp4GameTrialAdTypeService extends IService<App4GameTrialAdType> {
    /**
     * 查询广告类型
     *
     * @param id 广告类型主键
     * @return 广告类型
     */
    public App4GameTrialAdType selectApp4GameTrialAdTypeById(Long id);

    /**
     * 查询广告类型列表
     *
     * @param app4GameTrialAdType 广告类型
     * @return 广告类型集合
     */
    public List<App4GameTrialAdType> selectApp4GameTrialAdTypeList(App4GameTrialAdType app4GameTrialAdType);

    /**
     * 新增广告类型
     *
     * @param app4GameTrialAdType 广告类型
     * @return 结果
     */
    public boolean insertApp4GameTrialAdType(App4GameTrialAdType app4GameTrialAdType);

    /**
     * 修改广告类型
     *
     * @param app4GameTrialAdType 广告类型
     * @return 结果
     */
    public boolean updateApp4GameTrialAdType(App4GameTrialAdType app4GameTrialAdType);

    /**
     * 根据id获取数据
     *
     * @param id 广告类型主键
     * @return 广告类型
     */
    public App4GameTrialAdType getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的广告类型主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 获取缓存信息
     */
    List<LabelValuePo> getByRedis();

    /**
     * 删除缓存信息
     */
    void delRedis();

}
