package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppTest;

/**
 * 用户Service接口
 *
 * @author ruoyi
 * @date 2025-04-17
 */
public interface IAppTestService extends IService<AppTest> {

    /**
     * 保存内容
     *
     * @param mes 字符串
     */
    void saveMes(String mes);

}
