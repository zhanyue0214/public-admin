package com.ruoyi.app.service;

import com.ruoyi.app.po.app.task.TaskCheckReturnPo;
import com.ruoyi.app.vio.app.task.CheckAdTaskVio;

public interface ITaskService {

    /**
     * 任务广告完成状态查询接口
     * https://opendocs.alipay.com/mini/7275fba1_alipay.data.dataservice.xlight.task.query
     *
     * @param vio 任务流水号
     * @return 完成状态
     */
    TaskCheckReturnPo checkAdTask(CheckAdTaskVio vio);

}
