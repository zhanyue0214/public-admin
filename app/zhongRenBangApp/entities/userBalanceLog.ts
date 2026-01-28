
export type userBalanceLogPageSelectType = {
	id : string
	balanceBefore : string
	balanceChange : number
	type : string
	typeText : string
	status : string
	statusText : string
	reasonForRejection : string
	createTime : string
}


export type getTodayCompleteGameTasksType = {
	state: number,	// 状态
	count: number,	// 今日游戏完成数
	date: string	// 今日日期
}
