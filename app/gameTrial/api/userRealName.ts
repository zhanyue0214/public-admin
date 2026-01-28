
// 接口请求地址
import { get, post } from "@/api/uni/request"
import { showToast } from "@/api/public";
import { ApiResultSimplify } from "@/entities/request";
import { realNameFormType } from "@/entities/userRealName";
import { setUserMesRealNameStatus } from "@/api/user";
const path = 'app4Client/userRealName/';


// 查看用户实名信息
export const getRealName = async () : Promise<realNameFormType> => {
	let res = await get(path + 'getRealName')
	let data = res.data
	setUserMesRealNameStatus(data.status)
	return data
}

// 修改用户实名信息
export const saveRealName = async (data : any) : Promise<ApiResultSimplify> => {
	let res = await post(path + 'saveRealName', data)
	if (!res.success) {
		showToast(res.err)
	}
	setUserMesRealNameStatus(res.msg)
	// 修改用户实名状态
	return res
}