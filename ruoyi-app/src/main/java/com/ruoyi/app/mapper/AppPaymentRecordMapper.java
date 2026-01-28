package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppPaymentRecord;

import java.util.List;

/**
 * 打款记录Mapper接口
 *
 * @author ruoyi
 * @date 2025-09-30
 */
public interface AppPaymentRecordMapper extends BaseMapper<AppPaymentRecord> {

    /**
     * 查询打款记录列表
     *
     * @param appPaymentRecord 打款记录
     * @return 打款记录集合
     */
    public List<AppPaymentRecord> selectAppPaymentRecordList(AppPaymentRecord appPaymentRecord);

}
