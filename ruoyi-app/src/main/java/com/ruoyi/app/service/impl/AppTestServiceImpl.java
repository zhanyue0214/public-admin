package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppTest;
import com.ruoyi.app.mapper.AppTestMapper;
import com.ruoyi.app.service.IAppTestService;
import org.springframework.stereotype.Service;

/**
 * 用户Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-17
 */
@Service
public class AppTestServiceImpl extends ServiceImpl<AppTestMapper, AppTest> implements IAppTestService {

    @Override
    public void saveMes(String mes) {
        AppTest appTest = new AppTest();
        appTest.setMyMes(mes);
        this.save(appTest);
    }

}
