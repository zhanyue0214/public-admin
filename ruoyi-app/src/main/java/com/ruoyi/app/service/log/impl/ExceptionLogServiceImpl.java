package com.ruoyi.app.service.log.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.log.AppExceptionLog;
import com.ruoyi.app.mapper.log.ExceptionLogMapper;
import com.ruoyi.app.service.log.IExceptionLogService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author astupidcoder
 * @since 2021-12-22
 */
@Service
public class ExceptionLogServiceImpl extends ServiceImpl<ExceptionLogMapper, AppExceptionLog> implements IExceptionLogService {

}
