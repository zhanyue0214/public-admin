
export type userTaskType = {
	isAuthor ?: boolean
	countdownToEnd ?: number
	registrationId ?: string
	id : string
	img : string
	type : string
	equipment : string
	projectName : string
	projectTitle : string
	projectDescription : string
	limitedTime : string
	reviewTime : string
	frequencyType : string
	frequencyText ?: string
	numberOfRepetitions : string
	backendReviewTime : string
	commission ?: string
	numberOfTask ?: number
	numberOfTasksCompleted ?: number
	currentNumberOfRegistrations ?: number
	status : string
	typeString ?: string
	equipmentString ?: string
	limitedTimeString ?: string
	reviewTimeString ?: string
	numberOfRepetitionsString ?: string
	statusString ?: string
	registrationStatus ?: string
	registrationStatusText ?: string
	stepList : taskStepAddType[]
}

export type taskStepAddType = {
	id ?: string
	type : string
	taskId : string
	instructions : string
	text ?: string
	img ?: string
	imgFile ?: any
	imgUpdate ?: boolean
	// 用户上传的图片
	imgUserPath ?: string
	// 必填
	notNullText ?: boolean
	notNullImg ?: boolean
	// 是否有变更
	isUpdate ?: boolean
}

export type saveTaskStepType = {
	taskId : string
	stepId ?: string
	type : string
	instructions : string
	text : string
	imgFile : any
	imgUpdate ?: boolean
}

export type updateTaskStepSortType = {
	taskId : string
	stepId : string
	moveUp : boolean
}

export type taskStepUpdateTextType = {
	index : number
	value : string
}

export type taskStepUpdateType = {
	index : number
	form : taskStepAddType
}

export type delTaskStepSortType = {
	taskId : string
	stepId : string
}

export type listByStatusType = {
	status : string
	pageNum : number
}

export type userTaskReviewType = {
	registrationId : string
	userName : string
	userImg : string
	userId : string
	createTime : string
	submitTime : string
	reasonForRejection : string
	reasonForImg : string
	childrenList : userTaskReviewchildrenType[]
}

export type userTaskReviewchildrenType = {
	id : string
	instructions : string
	textMes : string
	imgPath : string
}

export type userTaskRegistrationReviewRejectionType = {
	registrationId : string
	text : string
	img : string
	isComplaint : string
	uploadImg ?: boolean
}