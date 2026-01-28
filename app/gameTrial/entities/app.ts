
export type pageMesType = {
	commission : string
	buttonText : string
	serviceWeChat : string
}

export type labelValueType = {
	label : string
	value : string
}

export type withdrawalRulesType = {
	id : string
	amount : string
	myTaskCount : number
}

export type pageParamType = {
	pageNum : number
	pageSize ?: number
	mes ?: string
}

export type pageListMesType = {
	pages : number	// 总页码
	records : any[]	// 列表
	total : number	// 总数
	current ?: number	// 当前页码
	size ?: number	// 每页长度
	optimizeCountSql ?: true
	countId ?: null
	maxLimit ?: null
	searchCount ?: true
}