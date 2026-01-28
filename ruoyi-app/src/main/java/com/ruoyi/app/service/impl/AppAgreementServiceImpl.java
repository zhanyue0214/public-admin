package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppAgreement;
import com.ruoyi.app.mapper.AppAgreementMapper;
import com.ruoyi.app.po.app.agreement.GetAgreementByKeyPo;
import com.ruoyi.app.service.IAppAgreementService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

/**
 * 协议管理Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-03
 */
@Service
public class AppAgreementServiceImpl extends ServiceImpl<AppAgreementMapper, AppAgreement> implements IAppAgreementService {

    /**
     * 查询协议管理
     *
     * @param id 协议管理主键
     * @return 协议管理
     */
    @Override
    public AppAgreement selectAppAgreementById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询协议管理列表
     *
     * @param appAgreement 协议管理
     * @return 协议管理
     */
    @Override
    public List<AppAgreement> selectAppAgreementList(AppAgreement appAgreement) {
        return this.getBaseMapper().selectAppAgreementList(appAgreement);
    }

    /**
     * 新增协议管理
     *
     * @param appAgreement 协议管理
     * @return 结果
     */
    @Override
    public boolean insertAppAgreement(AppAgreement appAgreement) {
        this.checkKey(appAgreement.getMyKey(), null);
        return this.save(appAgreement);
    }

    /**
     * 修改协议管理
     *
     * @param appAgreement 协议管理
     * @return 结果
     */
    @Override
    public boolean updateAppAgreement(AppAgreement appAgreement) {
        this.checkKey(appAgreement.getMyKey(), appAgreement.getId());
        return this.updateById(appAgreement);
    }

    /**
     * 根据id获取数据
     *
     * @param id 协议管理主键
     * @return 协议管理
     */
    @Override
    public AppAgreement getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppAgreement byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppAgreement> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppAgreement::getId, vio.getId());
        lamU.set(AppAgreement::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    public GetAgreementByKeyPo getAgreementByKey(String key) {
        if (StringUtils.isEmpty(key)) {
            throw new RuntimeException("参数不完整");
        }
        LambdaQueryWrapper<AppAgreement> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppAgreement::getMyKey, key);
        lamQ.last("limit 1");
        List<AppAgreement> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("未找到对应内容");
        }
        AppAgreement appAgreement = list.get(0);
        if (!AppConst.STATUS_TRUE.equals(appAgreement.getStatus())) {
            throw new RuntimeException("协议状态有误");
        }
        GetAgreementByKeyPo po = new GetAgreementByKeyPo();
        BeanUtils.copyProperties(appAgreement, po);
        return po;
    }

    /**
     * 校验key是否存在
     *
     * @param key      key
     * @param filterId 过滤的id
     */
    private void checkKey(String key, Long filterId) {
        LambdaQueryWrapper<AppAgreement> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppAgreement::getMyKey, key);
        if (!ObjectUtils.isEmpty(filterId)) {
            lamQ.ne(AppAgreement::getId, filterId);
        }
        if (this.count(lamQ) > 0) {
            throw new RuntimeException("key已存在");
        }
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppAgreement> getLamQ() {
        LambdaQueryWrapper<AppAgreement> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppAgreement::getCreateTime);
        return lamQ;
    }

}
