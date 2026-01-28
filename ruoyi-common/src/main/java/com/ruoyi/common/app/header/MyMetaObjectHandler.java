package com.ruoyi.common.app.header;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.ruoyi.common.app.util.UserUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * mybatis-plus 自动填充字段
 *
 * @author i
 */
@Slf4j
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        // 插入时的填充策略(字段根据数据库的更新时间修改，驼峰式命名)
        // 创建人
        this.setFieldValByName("createBy", UserUtil.getLoginIdOrNullStr(), metaObject);
        // 创建时间
        this.setFieldValByName("createTime", new Date(), metaObject);
        this.setFieldValByName("updateTime", new Date(), metaObject);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        // 更新时的填充策略(字段根据数据库的更新时间修改，驼峰式命名)
        // 修改人
        this.setFieldValByName("updateBy", UserUtil.getLoginIdOrNullStr(), metaObject);
        // 修改时间
        this.setFieldValByName("updateTime", new Date(), metaObject);
    }
}
