
// export interface pageMesType {
// 	configMes : pageMesConfigType,
// 	textScrollingList : textScrollingListType[],
// 	adMes : adMesType
// }

export interface pageMesConfigType {
	backImg ?: string
	buttonImg ?: string
	taskImg ?: string
	taskButtonImg ?: string
	showAdIndexList ?: number[]
	withdrawalInstructions ?: string[]
}

export interface textScrollingListType {
	id : string,
	img : string,
	mes : string
}

export type adMesType = {
	ad1SpaceCode ?: string
	ad2SpaceCode ?: string
	ad3SpaceCode ?: string
	ad4SpaceCode ?: string
	ad5SpaceCode ?: string
	ad5NotTaskCategoryList ?: string[]	// 展示的任务类型
	ad6SpaceCode ?: string
	doNotRepeatTasksStatus ?: string
}