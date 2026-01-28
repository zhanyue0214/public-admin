import { defineStore } from 'pinia'
import { userMesType } from "@/entities/user"
import { getTodayCompleteGameTasksType } from "@/entities/userBalanceLog"

export const useUserStore = defineStore('user', {
	state: () => {
		return {
			userMes: {
				// 0未获取；1已获取；2获取中
				state: 0,
				mes: {} as userMesType,
			},
			todayCompleteGameTasksMes: {
				state: 0,	// 状态
				count: 0,	// 今日游戏完成数
				date: null	// 今日日期
			} as getTodayCompleteGameTasksType
		}
	},
	//类似于computed 可以帮我们去修饰我们的值
	getters: {

	},
	//可以操作异步 和 同步提交state
	actions: {
		// // 获取用户信息，未登录则发起登录
		// async getUserMes() : Promise<userLoginType> {
		// 	if (this.userMes.state == 0) {
		// 		// 未获取
		// 		this.userMes.state = 2;
		// 		let result : any;
		// 		// #ifdef H5
		// 		// 测试环境
		// 		result = await loginTest()
		// 		// #endif
		// 		// #ifdef MP-ALIPAY
		// 		let provider = await uni.getProvider({
		// 			service: 'oauth'
		// 		});
		// 		let loginRes = await uni.login({
		// 			provider: provider.provider[0] as 'weixin' | 'qq' | 'sinaweibo' | 'xiaomi' | 'apple' | 'univerify',
		// 		});
		// 		result = await login(loginRes.code)
		// 		// #endif
		// 		if (!result.success) {
		// 			this.userMes.state = 0;
		// 			return {
		// 				success: false,
		// 				err: result.err
		// 			};
		// 		}
		// 		let data = result.data;
		// 		this.userMes = {
		// 			mes: data,
		// 			state: 1
		// 		};
		// 	} else if (this.userMes.state == 1) {
		// 		// 已获取
		// 	} else if (this.userMes.state == 2) {
		// 		// 获取中
		// 		await new Promise((resolve) => {
		// 			let id = setInterval(function () {
		// 				// 等待服务列表获取完毕
		// 				if (this.userMes.state == 1) {
		// 					// 等待完成
		// 					clearInterval(id)
		// 					resolve("");
		// 				}
		// 			}, 100);
		// 		});
		// 	}
		// 	return {
		// 		success: true,
		// 		data: this.userMes.mes
		// 	} as userLoginType;
		// },
		// 退出登陆
		// async loginOut() {
		// 	this.userMes.state = 0
		// 	this.userMes.mes = {}
		// 	showToast("退出成功", null, true)
		// 	setTimeout(function () {
		// 		uni.reLaunch({
		// 			url: "/pages/index/index"
		// 		})
		// 	}, 800)
		// },
	}
})