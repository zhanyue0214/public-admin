import { userMesType } from "@/entities/user"

/**
 * 接口返回结果
 */
export type ApiResult = {
	// 200	成功
	code : number
	// 文字提示
	msg : string
	// 返回的主要内容
	data : any
	rows ?: any
	total ?: number
}

export type RequestOptions = {
	url : string,
	method ?: 'OPTIONS' | 'GET' | 'HEAD' | 'POST' | 'PUT' | 'DELETE' | 'TRACE' | 'CONNECT';
	// 返回的主要内容
	data ?: any;
}

export type Options = Omit<UniApp.RequestOptions, 'url'>

/**
 * 接口返回结果处理完返回对象
 */
export type ApiResultSimplify = {
	// 200	成功
	success : boolean
	// 成功时的内容
	data ?: any
	msg ?: any
	// 失败时的提示
	err ?: string
}

/**
 * 文件上传入参type
 */
export type uploadFileType = {
	/**
	 * 开发者服务器 url
	 */
	url : string;
	/**
	 * 文件类型，image/video/audio，仅支付宝小程序，且必填。
	 * - image: 图像
	 * - video: 视频
	 * - audio: 音频
	 */
	fileType ?: 'image' | 'video' | 'audio';
	/**
	 * 要上传的文件对象
	 */
	file ?: File;
	/**
	 * 要上传文件资源的路径
	 */
	filePath ?: string;
	/**
	 * 文件对应的 key , 开发者在服务器端通过这个 key 可以获取到文件二进制内容
	 */
	name ?: string;
	data ?: any;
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