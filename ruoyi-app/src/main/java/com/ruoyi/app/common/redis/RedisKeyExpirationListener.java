package com.ruoyi.app.common.redis;

import com.ruoyi.app.service.IAppUserTaskRegistrationService;
import com.ruoyi.common.app.AppConst;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.listener.KeyExpirationEventMessageListener;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.stereotype.Component;

@Component
public class RedisKeyExpirationListener extends KeyExpirationEventMessageListener {

    @Autowired
    private IAppUserTaskRegistrationService appUserTaskRegistrationService;

    public RedisKeyExpirationListener(RedisMessageListenerContainer listenerContainer) {
        super(listenerContainer);
    }

    /**
     * 针对redis数据失效事件，进行数据处理
     * @param message
     * @param pattern
     */
    @Override
    public void onMessage(Message message, byte[] pattern) {
        // 用户做自己的业务处理即可,注意message.toString()可以获取失效的key
        String expiredKey = message.toString();
        if(expiredKey.contains(AppConst.REDIS_TIMING_USER_TASK_REGISTRATION)){
            // 报名有效期失效
            String id = expiredKey.replace(AppConst.REDIS_TIMING_USER_TASK_REGISTRATION, "");
            this.appUserTaskRegistrationService.expiredCheck(Long.valueOf(id));
        }else if (expiredKey.contains(AppConst.REDIS_TIMING_USER_TASK_REGISTRATION_REVIEW)){
            // 审核时间到期
            String id = expiredKey.replace(AppConst.REDIS_TIMING_USER_TASK_REGISTRATION_REVIEW, "");
            this.appUserTaskRegistrationService.expiredCheckReview(Long.valueOf(id));
        }
        System.out.println(expiredKey);
    }
}
