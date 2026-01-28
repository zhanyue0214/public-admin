package com.ruoyi.h5Jump.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.IdNamePo;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.h5Jump.domain.AppH5LaXin;
import com.ruoyi.h5Jump.po.h5LaXin.AppH5LaXinPo;
import com.ruoyi.h5Jump.po.openInterface.App3GetPageMesByRedisPo;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinAddVio;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinEditVio;

import java.util.List;

/**
 * H5落地页Service接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface IAppH5LaXinService extends IService<AppH5LaXin> {
    /**
     * 查询H5落地页
     *
     * @param id H5落地页主键
     * @return H5落地页
     */
    public AppH5LaXinPo selectAppH5LaXinById(Long id);

    /**
     * 查询H5落地页列表
     *
     * @param appH5LaXin H5落地页
     * @return H5落地页集合
     */
    public List<AppH5LaXin> selectAppH5LaXinList(AppH5LaXin appH5LaXin);

    /**
     * 新增H5落地页
     *
     * @param vio H5落地页
     * @return 结果
     */
    public boolean insertAppH5LaXin(AppH5LaXinAddVio vio);

    /**
     * 修改H5落地页
     *
     * @param vio H5落地页
     * @return 结果
     */
    public boolean updateAppH5LaXin(AppH5LaXinEditVio vio);

    /**
     * 根据id获取数据
     *
     * @param id H5落地页主键
     * @return H5落地页
     */
    public AppH5LaXin getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的H5落地页主键集合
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
     * 获取输入栏类型
     *
     * @return 输入栏类型
     */
    LabelValueMapListPo getInputType();

    /**
     * 获取下拉框列表
     *
     * @return 下拉框列表
     */
    List<LabelValuePo> getSelectList();

    /**
     * 获取缓存中的数据
     *
     * @param url 标识
     * @return 缓存数据
     */
    App3GetPageMesByRedisPo getRedisByUrl(String url);

    /**
     * 删除指定的缓存信息
     *
     * @param url 标识
     */
    void delRedis(String url);

    /**
     * 获取数据
     *
     * @param url 标识
     */
    AppH5LaXin getAndCheckStatusByUrl(String url);

    /**
     * 获取id和name列表
     *
     * @return id和name列表
     */
    List<IdNamePo> getIdNameList();

}
