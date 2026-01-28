package com.ruoyi.h5Jump.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormSelectMes;

import java.util.List;

/**
 * 下拉选项内容Service接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface IAppH5LaXinFormSelectMesService extends IService<AppH5LaXinFormSelectMes> {
    /**
     * 查询下拉选项内容
     *
     * @param id 下拉选项内容主键
     * @return 下拉选项内容
     */
    public AppH5LaXinFormSelectMes selectAppH5LaXinFormSelectMesById(Long id);

    /**
     * 查询下拉选项内容列表
     *
     * @param appH5LaXinFormSelectMes 下拉选项内容
     * @return 下拉选项内容集合
     */
    public List<AppH5LaXinFormSelectMes> selectAppH5LaXinFormSelectMesList(AppH5LaXinFormSelectMes appH5LaXinFormSelectMes);

    /**
     * 新增下拉选项内容
     *
     * @param appH5LaXinFormSelectMes 下拉选项内容
     * @return 结果
     */
    public boolean insertAppH5LaXinFormSelectMes(AppH5LaXinFormSelectMes appH5LaXinFormSelectMes);

    /**
     * 修改下拉选项内容
     *
     * @param appH5LaXinFormSelectMes 下拉选项内容
     * @return 结果
     */
    public boolean updateAppH5LaXinFormSelectMes(AppH5LaXinFormSelectMes appH5LaXinFormSelectMes);

    /**
     * 根据id获取数据
     *
     * @param id 下拉选项内容主键
     * @return 下拉选项内容
     */
    public AppH5LaXinFormSelectMes getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的下拉选项内容主键集合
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
     * 更新下拉框选项值
     *
     * @param h5LaXinFormSelectId 下拉框id
     * @param list                选项值
     */
    void flushMes(Long h5LaXinFormSelectId, List<String> list);

    /**
     * 删除下拉框选项值
     *
     * @param h5LaXinFormSelectId 下拉框id
     */
    void deleteMesBySelectId(Long h5LaXinFormSelectId);

    /**
     * 获取选项值
     *
     * @param h5LaXinFormSelectId 下拉框id
     * @return 选项值
     */
    List<String> getListBySelectId(Long h5LaXinFormSelectId);

    /**
     * 获取下拉选项列表
     *
     * @param selectId 选项表id
     * @return 选项列表
     */
    List<String> getSelectListByRelId(Long selectId);
}
