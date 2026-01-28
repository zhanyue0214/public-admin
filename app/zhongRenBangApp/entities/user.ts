export type userMesType = {
	id ?: string
	img ?: string
	userName ?: string
	balance ?: string
	accumulatedWithdrawal ?: string
	loginType ?: string
	vipStatus ?: string
	relPhone ?: boolean
	realNameStatus ?: string
	token ?: string
}

/**
 * 登陆返回结果处理完返回对象
 */
export type userLoginType = {
	// 200	成功
	success : boolean;
	// 成功时的内容
	data ?: userMesType;
	// 失败时的提示
	err ?: string;
}

/**
 * 提现申请接口返回对象
 */
export type withdrawalRequestType = {
	// 是否成功
	isFinish : boolean
	// 提示内容
	resMes : string
	// 用户余额
	balanceNow ?: string
}

/**
 * 修改头像
 */
export type updateAvatarType = {
	// 是否成功
	isFinish : boolean
	// 提示内容
	resMes : string
	// 用户余额
	balanceNow ?: string
}

/**
 * 获取支付宝登录号信息
 */
export type getAlipayLoginIdMesType = {
	initStatus ?: boolean
	// 支付宝登录号
	alipayLogonId ?: string
	// 真实姓名
	realName ?: string
}
