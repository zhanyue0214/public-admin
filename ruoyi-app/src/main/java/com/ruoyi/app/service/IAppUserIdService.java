package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserId;

/**
 * 用户id生成Service接口
 *
 * @author ruoyi
 * @date 2025-10-19
 */
public interface IAppUserIdService extends IService<AppUserId> {

    /**
     * 随机生成用户id
     *
     * @return 用户id
     */
    String createUserId();

}
