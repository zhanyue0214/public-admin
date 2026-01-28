
export type pageMesType = {
	id : string
	title : string
	backImg : string
	buttonText : string
	jumpType : string
	jumpH5 : string
	formList : pageMesFormListType[]
}

export type pageMesFormListType = {
	id : string
	name : string
	valueType : string
	notNull : string
	selectList : string[]
}