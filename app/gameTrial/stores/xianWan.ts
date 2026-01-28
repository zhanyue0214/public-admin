import { defineStore } from 'pinia'
import { xianWanFormMesType } from '@/entities/xianwan'

export const useXianWanStore = defineStore('xianWan', {
	state: () => {
		return {
			xianWanFormMes: {
				// 0未获取；1已获取；2获取中
				state: 0,
				mes: {} as xianWanFormMesType,
			},
		}
	},
	getters: {

	},
	actions: {
	}
})