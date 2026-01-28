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
			withdrawalRulesListMes: {
				// 0未获取；1已获取；2获取中
				state: 0,
				mes: {},
			},
		}
	},
	//类似于computed 可以帮我们去修饰我们的值
	getters: {

	},
	//可以操作异步 和 同步提交state
	actions: {
	}
})