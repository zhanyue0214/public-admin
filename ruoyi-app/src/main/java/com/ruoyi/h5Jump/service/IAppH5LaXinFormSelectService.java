package com.ruoyi.h5Jump.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormSelect;
import com.ruoyi.h5Jump.po.h5LaXinFormSelect.AppH5LaXinFormSelectPo;
import com.ruoyi.h5Jump.vio.h5LaXinFormSelect.AppH5LaXinFormSelectAddVio;
import com.ruoyi.h5Jump.vio.h5LaXinFormSelect.AppH5LaXinFormSelectEditVio;

import java.util.List;

/**
 * 下拉选项Service接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface IAppH5LaXinFormSelectService extends IService<AppH5LaXinFormSelect> {
    /**
     * 查询下拉选项
     *
     * @param id 下拉选项主键
     * @return 下拉选项
     */
    public AppH5LaXinFormSelectPo selectAppH5LaXinFormSelectById(Long id);

    /**
     * 查询下拉选项列表
     *
     * @param appH5LaXinFormSelect 下拉选项
     * @return 下拉选项集合
     */
    public List<AppH5LaXinFormSelect> selectAppH5LaXinFormSelectList(AppH5LaXinFormSelect appH5LaXinFormSelect);

    /**
     * 新增下拉选项
     *
     * @param vio 下拉选项
     * @return 结果
     */
    public boolean insertAppH5LaXinFormSelect(AppH5LaXinFormSelectAddVio vio);

    /**
     * 修改下拉选项
     *
     * @param vio 下拉选项
     * @return 结果
     */
    public boolean updateAppH5LaXinFormSelect(AppH5LaXinFormSelectEditVio vio);

    /**
     * 根据id获取数据
     *
     * @param id 下拉选项主键
     * @return 下拉选项
     */
    public AppH5LaXinFormSelect getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的下拉选项主键集合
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
     * 获取下拉选项列表
     *
     * @return 列表
     */
    List<LabelValuePo> getSelectList();

    /**
     * 获取下拉选项列表
     *
     * @param selectId 选项表id
     * @return 选项列表
     */
    List<String> getSelectListByRelId(Long selectId);
}
