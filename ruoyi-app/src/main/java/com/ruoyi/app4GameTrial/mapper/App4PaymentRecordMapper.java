package com.ruoyi.app4GameTrial.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app4GameTrial.domain.App4PaymentRecord;

import java.util.List;

/**
 * 打款记录Mapper接口
 *
 * @author ruoyi
 * @date 2025-12-14
 */
public interface App4PaymentRecordMapper extends BaseMapper<App4PaymentRecord> {

    /**
     * 查询打款记录列表
     *
     * @param app4PaymentRecord 打款记录
     * @return 打款记录集合
     */
    public List<App4PaymentRecord> selectApp4PaymentRecordList(App4PaymentRecord app4PaymentRecord);

}
