import { taskType } from "./task"

// 任务广告对象：https://opendocs.alipay.com/admedia/0f459c?pathHash=5f434032
export type adTaskType = {
	adBizId : string	//	任务流水id
	taskTitle : string	//	任务名称
	taskSubTitle ?: string	//	任务副标题
	adMerchantLogo ?: string	//	商家logo
	adMerchantName ?: string	//	商家名称
	taskRewardName ?: string	//	任务奖励名称
	taskRewardAmount ?: string	//	最大收益值（单位：分）
	taskClickButtonDescription ?: string	//	任务点击按钮文案
	/**
	 * INIT: 未开始
	 * DOING： 进行中
	 * FINISHED：已完成
	 */
	taskStatus ?: string
	/**
	 * PageView：浏览任务
	 * Acquisition：资产拉新
	 * Revenue：转化营销
	 * Other：无任务类型
	 */
	taskCategory ?: string
	adSupplyType ?: string
}

export type adTaskUpdateMyTaskMesType = {
	idList : string[],
	taskList : taskType[]
}