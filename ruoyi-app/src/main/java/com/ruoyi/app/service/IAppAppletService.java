package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.po.app.applet.AppAppletPo;
import com.ruoyi.app.po.redis.applet.RedisAppAppletPo;
import com.ruoyi.app.po.redis.applet.RedisListAllAppletPo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.openInterface.GetPageMesVio;
import com.ruoyi.app.vio.applet.AppLetAddVio;
import com.ruoyi.app.vio.applet.AppletUpdateVio;

import java.util.List;

/**
 * 小程序管理Service接口
 *
 * @author i
 * @date 2025-09-24
 */
public interface IAppAppletService extends IService<AppApplet> {
    /**
     * 查询小程序管理
     *
     * @param id 小程序管理主键
     * @return 小程序管理
     */
    public AppAppletPo selectAppAppById(Long id);

    /**
     * 查询小程序管理列表
     *
     * @param appApp 小程序管理
     * @return 小程序管理集合
     */
    public List<AppApplet> selectAppAppList(AppApplet appApp);

    /**
     * 新增小程序管理
     *
     * @param vio 小程序管理
     * @return 结果
     */
    public boolean insertAppApp(AppLetAddVio vio);

    /**
     * 修改小程序管理
     *
     * @param vio 小程序管理
     * @return 结果
     */
    public boolean updateAppApp(AppletUpdateVio vio);

    /**
     * 根据id获取数据
     *
     * @param id 小程序管理主键
     * @return 小程序管理
     */
    public AppApplet getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的小程序管理主键集合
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
     * 根据appId获取小程序信息
     *
     * @param appId appId
     * @return 小程序信息
     */
    AppApplet getByAppId(String appId);

    AppApplet getByAppIdNotNull(String appId);

    AppApplet getByAppIdAndCheckStatus(String appId);

    /**
     * 删除指定appId缓存信息
     *
     * @param appId appId
     */
    void delRedis(String appId);

    /**
     * 通过redis获取小程序配置
     *
     * @param vio 参数
     * @return 配置
     */
    RedisAppAppletPo getByRedis(GetPageMesVio vio);

    /**
     * 获取所有小程序列表
     *
     * @return 列表
     */
    List<RedisListAllAppletPo> listAllByRedis();

    /**
     * 获取所有未删除的证书类型小程序列表
     *
     * @return 所有未删除的证书类型小程序列表
     */
    List<LabelValuePo> listAllCertificate();

    /**
     * 获取当前用户登录的appId信息
     *
     * @return appId信息
     */
    AppApplet getLoginApplet();

    /**
     * 获取小程序模板类型
     *
     * @return 模板类型
     */
    LabelValueMapListPo getAppletModelMes();

    /**
     * 获取默认打款小程序信息
     *
     * @return 默认打款小程序
     */
    AppApplet getByConfigDefaultPayment();


}
