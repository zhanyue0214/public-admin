
export type userTaskRegistrationListByStatusType = {
	status : string
	pageNum : number
}

export type userTaskRegistrationSingleType = {
	id : string
	taskId : string
	status : string
	statusText : string
	createTime : string
	commission : string
	img : string
	projectTitle : string
	projectName : string
	type : string
}

export type giveUpReturnType = {
	status : string
	statusText : string
}

export type userTaskRegistrationUploadType = {
	id ?: string, 
	registrationId : string, 
	taskStepId : string, 
	textMes ?: string, 
}

export type userTaskRegistrationUploadReturnType = {
	id ?: string, 
	registrationId : string, 
	taskStepId : string, 
	textMes ?: string, 
}