package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppAgreement;
import com.ruoyi.app.po.app.agreement.GetAgreementByKeyPo;
import com.ruoyi.app.vio.UpdateStatusVio;

import java.util.List;

/**
 * 协议管理Service接口
 *
 * @author ruoyi
 * @date 2025-10-03
 */
public interface IAppAgreementService extends IService<AppAgreement> {
    /**
     * 查询协议管理
     *
     * @param id 协议管理主键
     * @return 协议管理
     */
    public AppAgreement selectAppAgreementById(Long id);

    /**
     * 查询协议管理列表
     *
     * @param appAgreement 协议管理
     * @return 协议管理集合
     */
    public List<AppAgreement> selectAppAgreementList(AppAgreement appAgreement);

    /**
     * 新增协议管理
     *
     * @param appAgreement 协议管理
     * @return 结果
     */
    public boolean insertAppAgreement(AppAgreement appAgreement);

    /**
     * 修改协议管理
     *
     * @param appAgreement 协议管理
     * @return 结果
     */
    public boolean updateAppAgreement(AppAgreement appAgreement);

    /**
     * 根据id获取数据
     *
     * @param id 协议管理主键
     * @return 协议管理
     */
    public AppAgreement getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的协议管理主键集合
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
     * 获取协议信息
     *
     * @param key 协议key
     * @return 内容
     */
    GetAgreementByKeyPo getAgreementByKey(String key);
}
