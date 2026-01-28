export type taskType = {
	id : string
	img : string
	title : string
	subTitle ?: string
	money : string
	remainder ?: number
	buttonText ?: string
	/**
	 * 广告类型：
	 * 0或空：自定义任务
	 * 1：任务广告（https://opendocs.alipay.com/admedia/0f459c?pathHash=5f434032）
	 */
	type ?: number
	isGame ?: boolean // 是否是游戏类型
}

export type checkAdTaskReturnType = {
	isFinish : boolean	// 任务是否完成
	resMes ?: string	// 返回提示
	balanceAdd ?: string	// 任务奖励金额
	balanceNow ?: string	// 用户当前余额
}

export type taskLabelMes = {
	label : string
	type : number
	key : string
	maxlength ?: number
	placeholder ?: string
	bottomRemark ?: string
	showRight ?: number
	min ?: number
}