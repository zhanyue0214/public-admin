export type getTryApiListType = {
	androidosv : string
	alldevices : alldevicesType
}

export type alldevicesType = {
	imei ?: string
	imsi ?: string
	imsi2 ?: string
	uuid ?: string
	oaid ?: string
	oaid2 ?: string
}

export type xianWanFormMesType = {
	ptype : string,	// 1 iPhone 2 安卓
	alldevices : string,
	androidosv ?: string,	// IOS 忽略此参数 安卓操作系统版本号 如:安卓10对应的是参数：androidosv=29 （androidQ即安卓10对应androidosv=29）
	adtype ?: string,		// 广告类型 （不参与签名）0：全部，-99:推荐，-98：简单广告，-97:有福利活动，1：益智 2：应用（已弃用）3：手游 6：捕鱼 7：免安装
	adname ?: string,		// 按广告名称查询（不参与签名）
	page ?: string,			// 查询页，默认1（不参与签名）
	pagesize ?: string,		// 页大小，默认200（不参与签名）
}

// 闲玩-获取广告任务列表
export type tryApiListType = {
	status : number,	// 状态判断 0：正常 其他错误
	msg ?: string,	// 返回消息
	info ?: string,	// IOS 忽略此参数 安卓操作系统版本号 如:安卓10对应的是参数：androidosv=29 （androidQ即安卓10对应androidosv=29）
	current_timestamp ?: number,		// 广告类型 （不参与签名）0：全部，-99:推荐，-98：简单广告，-97:有福利活动，1：益智 2：应用（已弃用）3：手游 6：捕鱼 7：免安装
	ptype ?: number,		// 1 iPhone 2 安卓
	userId ?: number,			// 闲玩id
	items ?: tryApiListItemsType[],		// 返回广告列表数组
}

// 闲玩-获取广告任务详情
export type tryApiListItemsType = {

	adid ?: string,	// 状态判断 0：正常 其他错误
	adname ?: string,	// 返回消息
	adnamecut ?: string,	// 广告名称缩写（不带期数）
	issue ?: string,	// 广告期数
	hasDayRank ?: boolean,	// 
	hasDayTask ?: boolean,	// 
	tags ?: string,	// 
	adtype ?: number,	// 广告类型
	intro ?: string,	// 广告简介；如果乱码，需URL解码，（注意捕获解码异常）
	appsize ?: string,	// 广告应用APP大小 ；如果乱码，需URL解码，（注意捕获解码异常）
	imgurl ?: string,	// 广告icon图片地址 ；如果乱码，需URL解码，（注意捕获解码异常）
	showmoney ?: string,	// 显示金额 ；如果乱码，需URL解码，（注意捕获解码异常）
	starttime ?: string,	// 广告预计上线时间
	stoptime ?: string,	// 广告预计下线时间 如果时间为2099则为长期合作
	ustatus ?: string,	// 用户当前状态 0：未下载； 1：触发过下载 ；2-3：已注册账号
	unit ?: string,	// 货币单位 ；如果乱码，需URL解码，（注意捕获解码异常）
	adlink ?: string,	// 广告详情页地址 ；如果乱码，需URL解码，（注意捕获解码异常）
	first_des ?: string,	// 第一步奖励描述；如果乱码，需URL解码，（注意捕获解码异常）
	longMoney ?: number,	// 奖励金额
	magnitude ?: string,	// 货币单位填充字段（万）：有值时填充单位（unit）之前 与longMoney、unit配套使用如 longMoney :100 magnitude:”万” unit:”金币” 组合后:100万金币
	trialinfo ?: string,	// 参与人数描述
	pagename ?: string,	// 包名
	stoptimsec ?: number,	// 
	avgMoney ?: string,	// 人均赚取金额（宣传文案）
	adSdkDownLink ?: string,	// 
	isFollow ?: number,	// 
	newAd ?: boolean,	// 
}

// 闲玩-获取广告任务列表
export type tryApiAdClickType = {
	status : number,	// 状态判断 0：正常 其他错误
	msg ?: string,	// 返回消息
	appurl ?: string,	// 应用下载地址
	downType ?: string,		// 下载类型 0:直接下载 1：在客户端外部默认浏览器打开url（下载地址或h5链接 ） 2：H5游戏（可webview打开，需要渠道webview支持对接文档中的方法）
}

