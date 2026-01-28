import { pageMesConfigType, textScrollingListType } from "@/entities/app2"

export interface pageMesType {
	modelType ?: string,
	// 悬赏小程序模块
	money ?: userMoneyType,
	config ?: configType
	serviceWeChat ?: string
	carouselChartList ?: carouselChartListType[]
	ad5Commission ?: string
	// 财神小程序
	configMes ?: pageMesConfigType,
	textScrollingList ?: textScrollingListType[],
	adMes ?: adMesType
}

export type userMoneyType = {
	balance : string
	cumulativeReturn ?: string
}

export type configType = {
	modelType : string,
	adMes : adMesType
}

export type adMesType = {
	ad1SpaceCode ?: string
	ad2SpaceCode ?: string
	ad3SpaceCode ?: string
	ad4SpaceCode ?: string
	ad5SpaceCode ?: string
	ad5NotTaskCategoryList ?: string[]
	ad6SpaceCode ?: string
	doNotRepeatTasksStatus ?: string
}

export type carouselChartListType = {
	id : string
	img : string
	jumpType : string
	jumpH5 ?: string
	jumpAppletAppid ?: string
	jumpAppletPath ?: string
	jumpTaskId ?: string
}


export type withdrawalRulesType = {
	id : string
	amount : string
	myTaskCount : number
}

export type idNameType = {
	id : string
	name : string
}

export type keyValueType = {
	key : string
	value : string
}

export type labelValueType = {
	label : string
	value : string
}

export type mapListType = {
	map : {},
	list : any[]
}

export type mapListLabelListType = {
	map : {},
	list : keyValueType[]
	labelList : string[]
}

export type mapListLabelList2Type = {
	map : {},
	list : labelValueType[]
	labelList : string[]
}

export type getAgreementByKeyType = {
	title : string
	mes : string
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

export type pageListMes2Type = {
	rows : any[]	// 列表
	total : number	// 总数
	success ?: boolean
	err ?: string
}

export type pageParamType = {
	pageNum : number
	pageSize ?: number
	mes ?: string
}