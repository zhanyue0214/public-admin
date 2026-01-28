package com.ruoyi.app2.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app2.domain.App2TextScrolling;
import com.ruoyi.app2.po.textScrolling.App2TextScrollingListPo;
import com.ruoyi.app2.vio.textScrolling.App2TextScrollingAddVio;
import com.ruoyi.app2.vio.textScrolling.App2TextScrollingEditVio;

import java.util.List;

/**
 * 文字滚动Service接口
 *
 * @author ruoyi
 * @date 2025-10-22
 */
public interface IApp2TextScrollingService extends IService<App2TextScrolling> {

    /**
     * 根据id查询数据并补充突破地址前缀
     *
     * @param id 查询id
     * @return 结果
     */
    App2TextScrolling getMesByIdAndSetUrl(Long id);

    /**
     * 查询文字滚动列表
     *
     * @param app2TextScrolling 文字滚动
     * @return 文字滚动集合
     */
    public List<App2TextScrolling> selectApp2TextScrollingList(App2TextScrolling app2TextScrolling);

    /**
     * 新增文字滚动
     *
     * @param vio 文字滚动
     * @return 结果
     */
    public boolean insertApp2TextScrolling(App2TextScrollingAddVio vio);

    /**
     * 修改文字滚动
     *
     * @param vio 文字滚动
     * @return 结果
     */
    public boolean updateApp2TextScrolling(App2TextScrollingEditVio vio);

    /**
     * 根据id获取数据
     *
     * @param id 文字滚动主键
     * @return 文字滚动
     */
    public App2TextScrolling getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的文字滚动主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 修改状态
     *
     * @param vio 修改内容
     * @return 结果
     */
    boolean updateStatus(UpdateStatusVio vio);

    /**
     * 删除指定appId的redis缓存
     */
    void delRedis();

    /**
     * 查询缓存列表
     *
     * @return 缓存列表
     */
    List<App2TextScrollingListPo> listByRedis();
}
