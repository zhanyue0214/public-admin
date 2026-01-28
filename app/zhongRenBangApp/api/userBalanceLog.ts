
// 接口请求地址
import { pageListMesType, pageParamType } from "@/entities/app"
import { get } from "@/api/uni/request"
import { getNowDate, showToast, showToastAndNavigateBack } from "./public"
import { useUserStore } from '@/stores/user'
const path = 'appClient/userBalanceLog/'


// 查询任务列表
export const pageSelect = async (data : pageParamType) : Promise<pageListMesType> => {
	let res = await get(path + 'pageSelect?', data)
	if (!res.success) {
		showToastAndNavigateBack(res.err)
	}
	return res.data
}

// 查询任务列表
export const getTodayCompleteGameTasks = async () : Promise<number> => {
	let nowDate = getNowDate()
	const store = useUserStore()
	let key = "todayCompleteGameTasksMes"
	let mes = store[key];
	if (mes.state == 0) {
		// 未获取
		store[key].state = 2;
		let result = await get(path + 'getTodayCompleteGameTasks')
		if (!result.success) {
			store[key].state = 0;
			showToast(result.err)
			return 0
		}
		store[key] = {
			count: parseInt(result.data),
			state: 1,
			date: nowDate
		};
	} else if (mes.state == 1) {
		// 已获取
	} else if (mes.state == 2) {
		// 获取中
		await new Promise((resolve, reject) => {
			let id = setInterval(function () {
				// 等待服务列表获取完毕
				if (store[key].state == 1) {
					// 等待完成
					clearInterval(id)
					resolve("");
				}
			}, 100);
		});
	}
	// 判断是否隔天
	if(store[key].date == nowDate){
		return store[key].count
	}else{
		store[key].state = 0
		return getTodayCompleteGameTasks()
	}
}