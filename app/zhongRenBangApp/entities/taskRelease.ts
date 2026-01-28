
export type taskReleaseType = {

	id : string
	img : string
	type : string
	projectName : string
	projectTitle : string
	commission : string
	numberOfTask : number
	numberOfTasksCompleted : number
	currentNumberOfRegistrations :number
	numberOfPendingSubmissions: number
	numberPendingReview : number
	submissionReviewTime : string
	reasonForRejection ?: string
	status : string

}