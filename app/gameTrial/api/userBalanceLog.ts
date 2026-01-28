
// 接口请求地址
import { pageListMesType, pageParamType } from "@/entities/app"
import { get } from "@/api/uni/request"
import { showToastAndNavigateBack } from "@/api/public"

const path = 'app4Client/userBalanceLog/'


// 查询任务列表
export const pageSelect = async (data : pageParamType) : Promise<pageListMesType> => {
	let res = await get(path + 'pageSelect?', data)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}