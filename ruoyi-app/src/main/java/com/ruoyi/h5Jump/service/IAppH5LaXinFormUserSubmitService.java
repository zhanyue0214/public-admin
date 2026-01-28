package com.ruoyi.h5Jump.service;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.IdNamePo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormUserSubmit;

import java.util.List;

/**
 * 提交数据Service接口
 *
 * @author ruoyi
 * @date 2025-11-09
 */
public interface IAppH5LaXinFormUserSubmitService extends IService<AppH5LaXinFormUserSubmit> {
    /**
     * 查询提交数据
     *
     * @param id 提交数据主键
     * @return 提交数据
     */
    public AppH5LaXinFormUserSubmit selectAppH5LaXinFormUserSubmitById(Long id);

    /**
     * 查询提交数据列表
     *
     * @param appH5LaXinFormUserSubmit 提交数据
     * @return 提交数据集合
     */
    public IPage<AppH5LaXinFormUserSubmit> selectAppH5LaXinFormUserSubmitList(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit);

    /**
     * 新增提交数据
     *
     * @param appH5LaXinFormUserSubmit 提交数据
     * @return 结果
     */
    public boolean insertAppH5LaXinFormUserSubmit(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit);

    /**
     * 修改提交数据
     *
     * @param appH5LaXinFormUserSubmit 提交数据
     * @return 结果
     */
    public boolean updateAppH5LaXinFormUserSubmit(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit);

    /**
     * 根据id获取数据
     *
     * @param id 提交数据主键
     * @return 提交数据
     */
    public AppH5LaXinFormUserSubmit getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的提交数据主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 用户端提交表单
     *
     * @param jsonObject 表单内容
     * @return 结果
     */
    boolean saveByUserSubmit(JSONObject jsonObject);

    /**
     * 获取拉新id与名称列表
     *
     * @return 拉新id与名称列表
     */
    List<IdNamePo> getLaXinIdNameList();

    /**
     * 获取拉新id输入栏名称列表
     *
     * @param vio 拉新表id
     * @return 拉新id输入栏名称列表
     */
    List<IdNamePo> getLaXinFormIdNameList(GetByIdVio vio);

}
