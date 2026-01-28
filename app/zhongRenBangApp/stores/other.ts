import { defineStore } from 'pinia'
// import { userMesType } from "@/entities/store/other"

export const useOtherStore = defineStore('other', {
	state: () => {
		return {
			pageMes: {
				// 0未获取；1已获取；2获取中
				state: 0,
				mes: {},
			},
			appIdMes: null,
			// 首页显示次数
			indexShowAdMes: {
				show: true,
				count: 0
			},
			// 提现金额列表
			withdrawalRulesListMes: {
				state: 0,
				mes: []
			},
			// 任务类型
			taskTypeListMes: {
				state: 0,
				mes: []
			},
			// 任务状态
			userTaskStatusMes: {
				state: 0,
				mes: []
			},
			// 任务重复次数状态
			userTaskFrequencyMes: {
				state: 0,
				mes: []
			},
			// 任务完成次数
			countAdSuccess: 0,
			// userMes: {
			// 	// 0未获取；1已获取；2获取中
			// 	state: 0,
			// 	mes: {} as userMesType,
			// },
		}
	},
	//类似于computed 可以帮我们去修饰我们的值
	getters: {

	},
	//可以操作异步 和 同步提交state
	actions: {
		// 获取页面顶部安全距离
		// getSafeAreaInsetsTop() {
		// 	let pageMes = this.pageMes
		// 	if (pageMes.state == 0) {
		// 		return 0
		// 	}
		// 	return pageMes.mes.safeAreaInsets.top
		// },
		getAppId() {
			// #ifdef H5
			return "2021003189628260"
			// #endif
			// #ifndef H5
			const accountInfo = uni.getAccountInfoSync()
			return accountInfo.miniProgram.appId
			// #endif
		},
		indexShowAdMesHidden() {
			this.indexShowAdMes.count++;
			this.indexShowAdMes.show = false
		},
		indexShowAdCountAdd() {
			this.indexShowAdMes.show = true
		},
		getAdSuccessCount() {
			return this.countAdSuccess
		},
		addAdSuccessCount() {
			this.countAdSuccess = this.countAdSuccess + 1
		}
	}
})