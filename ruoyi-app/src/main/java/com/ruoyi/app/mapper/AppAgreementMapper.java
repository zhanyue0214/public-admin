package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppAgreement;

import java.util.List;

/**
 * 协议管理Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-03
 */
public interface AppAgreementMapper extends BaseMapper<AppAgreement> {

    /**
     * 查询协议管理列表
     *
     * @param appAgreement 协议管理
     * @return 协议管理集合
     */
    public List<AppAgreement> selectAppAgreementList(AppAgreement appAgreement);

}
