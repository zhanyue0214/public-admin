package com.ruoyi.h5Jump.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.IdNamePo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.h5Jump.domain.AppH5LaXinForm;
import com.ruoyi.h5Jump.po.h5LaXinForm.AppH5LaXinFormGetUseRelIdListPo;
import com.ruoyi.h5Jump.po.h5LaXinForm.AppH5LaXinFormRedisPo;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinAddFormInputVio;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * H5落地页单内容Service接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface IAppH5LaXinFormService extends IService<AppH5LaXinForm> {
    /**
     * 查询H5落地页单内容
     *
     * @param id H5落地页单内容主键
     * @return H5落地页单内容
     */
    public AppH5LaXinForm selectAppH5LaXinFormById(Long id);

    /**
     * 查询H5落地页单内容列表
     *
     * @param appH5LaXinForm H5落地页单内容
     * @return H5落地页单内容集合
     */
    public List<AppH5LaXinForm> selectAppH5LaXinFormList(AppH5LaXinForm appH5LaXinForm);

    /**
     * 新增H5落地页单内容
     *
     * @param appH5LaXinForm H5落地页单内容
     * @return 结果
     */
    public boolean insertAppH5LaXinForm(AppH5LaXinForm appH5LaXinForm);

    /**
     * 修改H5落地页单内容
     *
     * @param appH5LaXinForm H5落地页单内容
     * @return 结果
     */
    public boolean updateAppH5LaXinForm(AppH5LaXinForm appH5LaXinForm);

    /**
     * 根据id获取数据
     *
     * @param id H5落地页单内容主键
     * @return H5落地页单内容
     */
    public AppH5LaXinForm getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的H5落地页单内容主键集合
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
     * 刷新表单数据
     *
     * @param h5LaXinId     拉新表id
     * @param formInputList 表单数据
     */
    void flushMeshMes(Long h5LaXinId, List<AppH5LaXinAddFormInputVio> formInputList);

    void deleteMeshMesByLaXinId(Long h5LaXinId, List<Long> saveIdList);

    /**
     * 根据拉新表id获取表单数据
     *
     * @param id 拉新表id
     * @return 表单数据
     */
    List<AppH5LaXinAddFormInputVio> getFormInputListByLaXinId(Long id);

    /**
     * 获取缓存中的数据
     *
     * @param h5LaXinId 拉新表id
     * @return 缓存数据
     */
    List<AppH5LaXinFormRedisPo> getRedisByLaXinId(Long h5LaXinId);

    /**
     * 删除指定的缓存信息
     *
     * @param h5LaXinId 拉新表id
     */
    void delRedis(Long h5LaXinId);

    /**
     * 获取使用的关联id列表
     *
     * @param relIds 关联id列表
     */
    List<AppH5LaXinFormGetUseRelIdListPo> getUseByRelIdList(Long[] relIds);

    List<AppH5LaXinFormGetUseRelIdListPo> getUseByRelId(Long relIds);

    /**
     * 根据id集合获取名称集合
     *
     * @param ids id集合
     * @return 名称集合
     */
    Map<String, String> getNameMapByIdSet(Set<String> ids);

    /**
     * 根据拉新表id获取名称集合
     *
     * @param id 拉新表id
     * @return 名称集合
     */
    List<IdNamePo> getIdNameListByLaXinId(Long id);

}
