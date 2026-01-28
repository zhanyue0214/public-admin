package com.ruoyi.app.service.log.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.log.AppOperationLog;
import com.ruoyi.app.mapper.log.OperationLogMapper;
import com.ruoyi.app.service.log.IOperationLogService;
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
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, AppOperationLog> implements IOperationLogService {

}
