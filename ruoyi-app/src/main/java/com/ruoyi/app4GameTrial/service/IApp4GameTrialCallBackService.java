package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4GameTrialCallBack;
import com.ruoyi.app4GameTrial.po.callBack.XianWanCallBackMesPo;
import com.ruoyi.app4GameTrial.po.callBack.XianWanCallBackPo;

import java.util.List;
import java.util.Map;

/**
 * 闲玩回调Service接口
 *
 * @author ruoyi
 * @date 2025-12-12
 */
public interface IApp4GameTrialCallBackService extends IService<App4GameTrialCallBack> {
    /**
     * 查询闲玩回调
     *
     * @param id 闲玩回调主键
     * @return 闲玩回调
     */
    public App4GameTrialCallBack selectApp4GameTrialCallBackById(Long id);

    /**
     * 查询闲玩回调列表
     *
     * @param app4GameTrialCallBack 闲玩回调
     * @return 闲玩回调集合
     */
    public List<App4GameTrialCallBack> selectApp4GameTrialCallBackList(App4GameTrialCallBack app4GameTrialCallBack);

    /**
     * 新增闲玩回调
     *
     * @param app4GameTrialCallBack 闲玩回调
     * @return 结果
     */
    public boolean insertApp4GameTrialCallBack(App4GameTrialCallBack app4GameTrialCallBack);

    /**
     * 修改闲玩回调
     *
     * @param app4GameTrialCallBack 闲玩回调
     * @return 结果
     */
    public boolean updateApp4GameTrialCallBack(App4GameTrialCallBack app4GameTrialCallBack);

    /**
     * 根据id获取数据
     *
     * @param id 闲玩回调主键
     * @return 闲玩回调
     */
    public App4GameTrialCallBack getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的闲玩回调主键集合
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
     * 闲玩回调
     *
     * @param params
     * @return
     */
    XianWanCallBackPo callBack(Map<String, Object> params);

    /**
     * 回调校验，校验有误抛出异常
     *
     * @param mesPo 校验内容
     */
    void checkCallBack(XianWanCallBackMesPo mesPo);

    /**
     * 根据订单号查询，没有查单返回null
     *
     * @param orderNum 订单号
     * @return 订单信息
     */
    App4GameTrialCallBack getByOrderNumAndStatusIsSuccess(String orderNum);
}
